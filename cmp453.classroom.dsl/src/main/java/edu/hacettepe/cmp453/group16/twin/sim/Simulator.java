package edu.hacettepe.cmp453.group16.twin.sim;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.eclipse.emf.ecore.EObject;

import edu.hacettepe.cmp453.group16.dsl.metamodel.Dyn;
import edu.hacettepe.cmp453.group16.twin.sim.Scenario.EquipmentInit;
import edu.hacettepe.cmp453.group16.twin.sim.Scenario.Event;
import edu.hacettepe.cmp453.group16.twin.sim.Scenario.ScenarioException;

/**
 * Discrete-time digital-twin simulator driven only by the parsed model (dynamic EObjects of the
 * Submission 1 metamodel) and a JSON scenario. Nothing about ENG-101 is hard-coded.
 *
 * <h2>Execution semantics</h2>
 * <ol>
 * <li>Time points: simulation steps {@code start + k*interval}, every sensor's sampling times
 * {@code start + k*sensor.measurementIntervalMinutes}, and the end time (inclusive).</li>
 * <li>At each time point: (a) scenario events up to that time change the simulated environment;
 * (b) each sensor due at that time produces a timestamped reading of the environment (OR-01);
 * (c) a valid reading updates the digital state (OR-02); an occupancy reading that violates
 * DC-11 is rejected and logged; (d) every rule of the simulated classroom is evaluated (OR-03).</li>
 * <li>A rule fires when all its conditions hold and it is armed; it then executes its actions in
 * order (OR-04) and stays latched while its conditions remain true; it re-arms when they become
 * false (assumption 7).</li>
 * <li>A temporal condition holds once its inner condition has been continuously true for at least
 * its duration, measured in elapsed simulation time (OR-05, assumption 6).</li>
 * <li>All of this is recorded in the event log (OR-06).</li>
 * </ol>
 */
public final class Simulator {

	private static final String[] DAY_ABBREV = { "MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN" };

	private final EObject model;
	private final Scenario scenario;
	private final String roomOverride;
	private final SimulationResult result = new SimulationResult();

	private EObject room;
	private String roomId;
	private int capacity;
	private int start;
	private int end;
	private int step;
	private List<EObject> sensors;
	private List<EObject> rules;

	private final Map<String, Double> environment = new HashMap<>();
	private final Map<String, Double> twin = new LinkedHashMap<>();
	private final Map<EObject, String[]> devices = new LinkedHashMap<>();
	private final Map<EObject, Boolean> latched = new HashMap<>();
	private final Map<EObject, Integer> since = new HashMap<>();
	private final Set<EObject> reached = new HashSet<>();
	private final Set<EObject> noDataWarned = new HashSet<>();
	private final List<Event> pending = new ArrayList<>();
	private final List<String> notifications = new ArrayList<>();

	private int readings;
	private int stateChanges;
	private int triggers;
	private int actionsExecuted;
	private int rearms;
	private int violations;

	public Simulator(EObject model, Scenario scenario, String roomOverride) {
		this.model = model;
		this.scenario = scenario;
		this.roomOverride = roomOverride;
	}

	public static String clock(int minute) {
		int day = Math.floorDiv(minute, 1440);
		int m = Math.floorMod(minute, 1440);
		return String.format("%s %02d:%02d", DAY_ABBREV[Math.floorMod(day, 7)], m / 60, m % 60);
	}

	static String num(double v) {
		return BigDecimal.valueOf(v).stripTrailingZeros().toPlainString();
	}

	private static String lower(String s) {
		return s == null ? "?" : s.toLowerCase(Locale.ROOT);
	}

	private String dev(EObject device) {
		return roomId + "." + Dyn.str(device, "identifier");
	}

	private void log(int t, String type, String text, Map<String, Object> data) {
		result.add(t, type, text, data);
	}

	private static Map<String, Object> data(Object... kv) {
		Map<String, Object> m = new LinkedHashMap<>();
		for (int i = 0; i + 1 < kv.length; i += 2) {
			m.put((String) kv[i], kv[i + 1]);
		}
		return m;
	}

	// ------------------------------------------------------------------ run

	public SimulationResult run() {
		EObject sim = selectSimulation();
		room = Dyn.ref(sim, "classroom");
		roomId = Dyn.str(room, "identifier");
		capacity = Dyn.integer(room, "capacity");
		int day = Scenario.DAYS.indexOf(Dyn.literal(sim, "startDay"));
		start = day * 1440 + Dyn.integer(sim, "startMinute");
		end = start + Dyn.integer(sim, "durationMinutes");
		step = Dyn.integer(sim, "intervalMinutes");
		sensors = Dyn.list(room, "sensors");
		rules = new ArrayList<>();
		for (EObject r : Dyn.list(model, "rules")) {
			if (Dyn.ref(r, "classroom") == room) {
				rules.add(r);
			}
		}
		writeHeader();
		initialise();
		for (int t : timeline()) {
			applyEvents(t);
			for (EObject sensor : sensors) {
				int interval = Dyn.integer(sensor, "measurementIntervalMinutes");
				if (interval > 0 && (t - start) % interval == 0) {
					takeReading(sensor, t);
				}
			}
			evaluateRules(t);
		}
		finish();
		return result;
	}

	private EObject selectSimulation() {
		List<EObject> sims = Dyn.list(model, "simulations");
		String wanted = roomOverride != null ? roomOverride : scenario.classroom();
		List<EObject> candidates = new ArrayList<>();
		List<String> available = new ArrayList<>();
		for (EObject s : sims) {
			EObject r = Dyn.ref(s, "classroom");
			String id = r == null ? null : Dyn.str(r, "identifier");
			available.add(id);
			if (wanted == null || wanted.equals(id)) {
				candidates.add(s);
			}
		}
		if (candidates.isEmpty()) {
			throw new ScenarioException(wanted == null ? "the model defines no simulation"
					: "the model has no simulation for classroom '" + wanted + "' (available: " + available + ")");
		}
		if (candidates.size() > 1) {
			throw new ScenarioException("several simulations match; select a classroom with --room or the scenario's"
					+ " \"classroom\" key (available: " + available + ")");
		}
		return candidates.get(0);
	}

	private void writeHeader() {
		result.header("Smart Classroom Twin - simulation of classroom " + roomId + " \"" + Dyn.str(room, "name")
				+ "\" (capacity " + capacity + ", floor " + Dyn.integer(room, "floor") + ")");
		result.header("Window: " + clock(start) + " - " + clock(end) + " (" + (end - start) + " min), step " + step
				+ " min");
		List<String> s = new ArrayList<>();
		List<Map<String, Object>> sensorData = new ArrayList<>();
		for (EObject sensor : sensors) {
			s.add(Dyn.str(sensor, "identifier") + " " + Dyn.literal(sensor, "kind") + " every "
					+ Dyn.integer(sensor, "measurementIntervalMinutes") + " min");
			sensorData.add(data("id", Dyn.str(sensor, "identifier"), "kind", Dyn.literal(sensor, "kind"),
					"intervalMinutes", Dyn.integer(sensor, "measurementIntervalMinutes")));
		}
		result.header("Sensors: " + (s.isEmpty() ? "none" : String.join(", ", s)));
		List<String> r = new ArrayList<>();
		for (EObject rule : rules) {
			r.add("'" + Dyn.str(rule, "name") + "'");
		}
		result.header("Rules: " + (r.isEmpty() ? "none" : String.join(", ", r)));
		if (!scenario.description().isEmpty()) {
			result.header("Scenario: " + scenario.description());
		}
		Map<String, Object> sim = result.simulationMap();
		sim.put("classroom", roomId);
		sim.put("capacity", capacity);
		sim.put("start", clock(start));
		sim.put("end", clock(end));
		sim.put("durationMinutes", end - start);
		sim.put("stepMinutes", step);
		sim.put("sensors", sensorData);
		sim.put("rules", rules.stream().map(x -> Dyn.str(x, "name")).toList());
	}

	private void initialise() {
		if (roomOverride != null && scenario.classroom() != null && !roomOverride.equals(scenario.classroom())) {
			log(start, "WARNING", "--room " + roomOverride + " overrides scenario classroom " + scenario.classroom(),
					null);
		}
		Map<String, EObject> byId = new LinkedHashMap<>();
		for (EObject d : Dyn.list(room, "equipment")) {
			byId.put(Dyn.str(d, "identifier"), d);
		}
		for (Map.Entry<String, EquipmentInit> e : scenario.initialEquipment().entrySet()) {
			EObject d = byId.get(e.getKey());
			if (d == null) {
				throw new ScenarioException("initialState.equipment: classroom " + roomId + " has no equipment '"
						+ e.getKey() + "' (known: " + byId.keySet() + ")");
			}
			if (e.getValue().mode() != null && !Dyn.is(d, "Hvac")) {
				throw new ScenarioException("initialState.equipment." + e.getKey() + ": 'mode' is only valid for HVAC");
			}
		}
		for (EObject d : Dyn.list(room, "equipment")) {
			EquipmentInit init = scenario.initialEquipment().get(Dyn.str(d, "identifier"));
			String state;
			String stateSrc;
			if (init != null && init.state() != null) {
				state = init.state();
				stateSrc = "scenario";
			} else if (Dyn.isSet(d, "initialState")) {
				state = Dyn.literal(d, "initialState");
				stateSrc = "model";
			} else {
				state = "INACTIVE";
				stateSrc = "default";
			}
			String mode = null;
			String modeSrc = null;
			if (Dyn.is(d, "Hvac")) {
				if (init != null && init.mode() != null) {
					mode = init.mode();
					modeSrc = "scenario";
				} else if (Dyn.isSet(d, "initialMode")) {
					mode = Dyn.literal(d, "initialMode");
					modeSrc = "model";
				} else {
					mode = "OFF";
					modeSrc = "default";
				}
			}
			devices.put(d, new String[] { state, mode });
			log(start, "INIT", dev(d) + " (" + d.eClass().getName() + ") state " + state + " [" + stateSrc + "]"
					+ (mode == null ? "" : ", mode " + mode + " [" + modeSrc + "]"),
					data("device", dev(d), "state", state, "mode", mode));
		}
		for (Map.Entry<String, Double> m : scenario.initialMeasurements().entrySet()) {
			double v = m.getValue();
			if (m.getKey().equals("OCCUPANCY") && !validOccupancy(v)) {
				throw new ScenarioException("initialState.occupancy " + num(v)
						+ " violates DC-11 (must be an integer between 0 and capacity " + capacity + ")");
			}
			environment.put(m.getKey(), v);
			twin.put(m.getKey(), v);
			log(start, "INIT", lower(m.getKey()) + " = " + num(v), data("measurement", m.getKey(), "value", v));
		}
		Set<String> sensed = new HashSet<>();
		for (EObject s : sensors) {
			sensed.add(Dyn.literal(s, "kind"));
		}
		Set<String> warned = new HashSet<>();
		int startDay = Math.floorDiv(start, 1440);
		for (Event e : scenario.events()) {
			int day = e.day() == null ? startDay : Scenario.DAYS.indexOf(e.day());
			int abs = day * 1440 + e.minuteOfDay();
			if (abs < start || abs > end) {
				throw new ScenarioException("events[" + e.index() + "] at " + clock(abs) + " is outside the simulation window "
						+ clock(start) + " - " + clock(end));
			}
			pending.add(new Event(e.index(), String.valueOf(abs), abs, e.measurement(), e.value(), e.description()));
			if (!sensed.contains(e.measurement()) && warned.add(e.measurement())) {
				log(start, "WARNING", "classroom " + roomId + " has no " + e.measurement()
						+ " sensor; these environment changes are never observed", null);
			}
		}
		pending.sort(Comparator.comparingInt(Event::minuteOfDay).thenComparingInt(Event::index));
	}

	private TreeSet<Integer> timeline() {
		TreeSet<Integer> times = new TreeSet<>();
		if (step > 0) {
			for (int t = start; t <= end; t += step) {
				times.add(t);
			}
		}
		for (EObject s : sensors) {
			int interval = Dyn.integer(s, "measurementIntervalMinutes");
			if (interval > 0) {
				for (int t = start; t <= end; t += interval) {
					times.add(t);
				}
			}
		}
		times.add(start);
		times.add(end);
		return times;
	}

	private void applyEvents(int t) {
		while (!pending.isEmpty() && pending.get(0).minuteOfDay() <= t) {
			Event e = pending.remove(0);
			Double old = environment.get(e.measurement());
			environment.put(e.measurement(), e.value());
			log(e.minuteOfDay(), "EVENT", "environment " + lower(e.measurement()) + " "
					+ (old == null ? "?" : num(old)) + " -> " + num(e.value())
					+ (e.description().isEmpty() ? "" : " (" + e.description() + ")"),
					data("measurement", e.measurement(), "value", e.value()));
		}
	}

	private boolean validOccupancy(double v) {
		return v >= 0 && v == Math.floor(v) && v <= capacity;
	}

	private void takeReading(EObject sensor, int t) {
		String kind = Dyn.literal(sensor, "kind");
		String id = roomId + "." + Dyn.str(sensor, "identifier");
		Double v = environment.get(kind);
		if (v == null) {
			if (noDataWarned.add(sensor)) {
				log(t, "WARNING", id + ": no " + lower(kind)
						+ " value in the environment yet (give it in initialState or an event); no reading", null);
			}
			return;
		}
		readings++;
		log(t, "READING", id + " " + kind + " = " + num(v), data("sensor", id, "measurement", kind, "value", v));
		if (kind.equals("OCCUPANCY") && !validOccupancy(v)) {
			violations++;
			Double cur = twin.get(kind);
			log(t, "VIOLATION", "DC-11: occupancy " + num(v) + " from " + id
					+ " is not an integer between 0 and capacity " + capacity + "; reading rejected, digital occupancy stays "
					+ (cur == null ? "unknown" : num(cur)),
					data("constraint", "DC-11", "sensor", id, "value", v));
			return;
		}
		Double old = twin.put(kind, v);
		if (old == null || Double.compare(old, v) != 0) {
			stateChanges++;
			log(t, "STATE", roomId + " " + lower(kind) + " " + (old == null ? "?" : num(old)) + " -> " + num(v),
					data("measurement", kind, "old", old, "new", v));
		}
	}

	// ------------------------------------------------------------------ rules

	private void evaluateRules(int t) {
		for (EObject rule : rules) {
			List<EObject> conditions = Dyn.list(rule, "conditions");
			boolean holds = !conditions.isEmpty();
			for (EObject c : conditions) {
				holds &= eval(c, t, rule); // no short circuit: temporal timers must always be updated
			}
			boolean wasLatched = latched.getOrDefault(rule, false);
			String name = Dyn.str(rule, "name");
			if (holds && !wasLatched) {
				latched.put(rule, true);
				triggers++;
				log(t, "RULE", "'" + name + "' triggered: " + explainAll(conditions),
						data("rule", name, "event", "triggered"));
				for (EObject action : Dyn.list(rule, "actions")) {
					execute(action, rule, t);
				}
			} else if (!holds && wasLatched) {
				latched.put(rule, false);
				rearms++;
				log(t, "REARM", "'" + name + "' conditions no longer hold (" + explainAll(conditions)
						+ "); rule re-armed", data("rule", name, "event", "rearmed"));
			}
		}
	}

	private boolean eval(EObject c, int t, EObject rule) {
		switch (c.eClass().getName()) {
		case "ComparisonCondition": {
			Double v = twin.get(Dyn.literal(c, "measurement"));
			BigDecimal threshold = threshold(c);
			if (v == null || threshold == null) {
				return false;
			}
			int cmp = BigDecimal.valueOf(v).compareTo(threshold);
			return switch (Dyn.literal(c, "operator")) {
			case "EQUAL" -> cmp == 0;
			case "GREATER_THAN" -> cmp > 0;
			case "LESS_THAN" -> cmp < 0;
			default -> false;
			};
		}
		case "AndCondition": {
			List<EObject> ops = Dyn.list(c, "operands");
			boolean all = !ops.isEmpty();
			for (EObject op : ops) {
				all &= eval(op, t, rule);
			}
			return all;
		}
		case "TemporalCondition": {
			EObject inner = Dyn.ref(c, "condition");
			boolean innerHolds = inner != null && eval(inner, t, rule);
			int duration = Dyn.integer(c, "durationMinutes");
			String rn = "'" + Dyn.str(rule, "name") + "'";
			String what = inner == null ? "?" : describe(inner);
			if (innerHolds) {
				Integer s = since.get(c);
				if (s == null) {
					since.put(c, t);
					s = t;
					log(t, "TIMER", rn + ": [" + what + "] became true; must hold for " + duration + " min (until "
							+ clock(t + duration) + ")", data("rule", Dyn.str(rule, "name"), "elapsed", 0, "required", duration));
				}
				int elapsed = t - s;
				if (elapsed >= duration) {
					if (reached.add(c)) {
						log(t, "TIMER", rn + ": [" + what + "] has held for " + elapsed + " min since " + clock(s)
								+ " -> temporal condition satisfied", data("rule", Dyn.str(rule, "name"), "elapsed", elapsed,
										"required", duration));
					}
					return true;
				}
				if (elapsed > 0) {
					log(t, "TIMER", rn + ": [" + what + "] true for " + elapsed + "/" + duration + " min",
							data("rule", Dyn.str(rule, "name"), "elapsed", elapsed, "required", duration));
				}
				return false;
			}
			Integer s = since.remove(c);
			reached.remove(c);
			if (s != null) {
				log(t, "TIMER", rn + ": [" + what + "] no longer true after " + (t - s) + " min; timer reset",
						data("rule", Dyn.str(rule, "name"), "elapsed", t - s, "required", duration));
			}
			return false;
		}
		default:
			throw new IllegalStateException("Unsupported condition " + c.eClass().getName());
		}
	}

	private BigDecimal threshold(EObject comparison) {
		EObject th = Dyn.ref(comparison, "threshold");
		if (th == null) {
			return null;
		}
		if (th.eClass().getName().equals("CapacityFractionThreshold")) {
			return BigDecimal.valueOf(Dyn.decimal(th, "fraction")).multiply(BigDecimal.valueOf(capacity));
		}
		return BigDecimal.valueOf(Dyn.decimal(th, "value"));
	}

	private static String opSymbol(String op) {
		return switch (op == null ? "" : op) {
		case "EQUAL" -> "=";
		case "GREATER_THAN" -> ">";
		case "LESS_THAN" -> "<";
		default -> "?";
		};
	}

	/** Static description of a condition, e.g. "occupancy > 90% of capacity". */
	private String describe(EObject c) {
		switch (c.eClass().getName()) {
		case "ComparisonCondition": {
			EObject th = Dyn.ref(c, "threshold");
			String t = th == null ? "?" : th.eClass().getName().equals("CapacityFractionThreshold")
					? num(Dyn.decimal(th, "fraction") * 100) + "% of capacity"
					: num(Dyn.decimal(th, "value"));
			return lower(Dyn.literal(c, "measurement")) + " " + opSymbol(Dyn.literal(c, "operator")) + " " + t;
		}
		case "AndCondition": {
			List<String> parts = new ArrayList<>();
			for (EObject op : Dyn.list(c, "operands")) {
				parts.add(describe(op));
			}
			return String.join(" AND ", parts);
		}
		case "TemporalCondition": {
			EObject inner = Dyn.ref(c, "condition");
			return "(" + (inner == null ? "?" : describe(inner)) + ") for " + Dyn.integer(c, "durationMinutes") + " min";
		}
		default:
			return c.eClass().getName();
		}
	}

	/** Description with current values, e.g. "occupancy 110 > 90% of capacity (108)". */
	private String explain(EObject c) {
		switch (c.eClass().getName()) {
		case "ComparisonCondition": {
			String kind = Dyn.literal(c, "measurement");
			Double v = twin.get(kind);
			EObject th = Dyn.ref(c, "threshold");
			String t;
			if (th != null && th.eClass().getName().equals("CapacityFractionThreshold")) {
				t = num(Dyn.decimal(th, "fraction") * 100) + "% of capacity (" + threshold(c).stripTrailingZeros().toPlainString() + ")";
			} else {
				t = th == null ? "?" : num(Dyn.decimal(th, "value"));
			}
			return lower(kind) + " " + (v == null ? "?" : num(v)) + " " + opSymbol(Dyn.literal(c, "operator")) + " " + t;
		}
		case "AndCondition": {
			List<String> parts = new ArrayList<>();
			for (EObject op : Dyn.list(c, "operands")) {
				parts.add(explain(op));
			}
			return String.join(" AND ", parts);
		}
		case "TemporalCondition": {
			EObject inner = Dyn.ref(c, "condition");
			Integer s = since.get(c);
			return "(" + (inner == null ? "?" : explain(inner)) + ") for " + Dyn.integer(c, "durationMinutes") + " min"
					+ (s == null ? "" : " [since " + clock(s) + "]");
		}
		default:
			return c.eClass().getName();
		}
	}

	private String explainAll(List<EObject> conditions) {
		List<String> parts = new ArrayList<>();
		for (EObject c : conditions) {
			parts.add(explain(c));
		}
		return String.join("; ", parts);
	}

	// ------------------------------------------------------------------ actions

	private void execute(EObject action, EObject rule, int t) {
		actionsExecuted++;
		String type = action.eClass().getName();
		String ruleName = Dyn.str(rule, "name");
		switch (type) {
		case "TurnOn":
		case "TurnOff": {
			EObject d = Dyn.ref(action, "target");
			String[] st = deviceState(d);
			String newState = type.equals("TurnOn") ? "ACTIVE" : "INACTIVE";
			log(t, "ACTION", type + " " + dev(d) + " (rule '" + ruleName + "')",
					data("action", type, "target", dev(d), "rule", ruleName));
			changeState(t, d, st, newState, st[1]);
			break;
		}
		case "SetMode": {
			EObject d = Dyn.ref(action, "target");
			String[] st = deviceState(d);
			String mode = Dyn.literal(action, "mode");
			log(t, "ACTION", "SetMode " + dev(d) + " " + mode + " (rule '" + ruleName + "')",
					data("action", type, "target", dev(d), "mode", mode, "rule", ruleName));
			changeState(t, d, st, "OFF".equals(mode) ? "INACTIVE" : "ACTIVE", mode);
			break;
		}
		case "Notify": {
			String msg = Dyn.str(action, "message");
			notifications.add(msg);
			log(t, "NOTIFY", "[" + roomId + "] " + msg + " (rule '" + ruleName + "')",
					data("action", type, "message", msg, "rule", ruleName, "classroom", roomId));
			break;
		}
		default:
			throw new IllegalStateException("Unsupported action " + type);
		}
	}

	private String[] deviceState(EObject d) {
		String[] st = devices.get(d);
		if (st == null) {
			throw new IllegalStateException("Device " + Dyn.str(d, "identifier") + " is not in classroom " + roomId);
		}
		return st;
	}

	private void changeState(int t, EObject d, String[] st, String newState, String newMode) {
		List<String> changes = new ArrayList<>();
		if (!newState.equals(st[0])) {
			changes.add("state " + st[0] + " -> " + newState);
		}
		if (newMode != null && !newMode.equals(st[1])) {
			changes.add("mode " + st[1] + " -> " + newMode);
		}
		if (changes.isEmpty()) {
			log(t, "STATE", dev(d) + " unchanged (already " + st[0] + (st[1] == null ? "" : "/" + st[1]) + ")",
					data("device", dev(d), "changed", false));
			return;
		}
		stateChanges++;
		log(t, "STATE", dev(d) + " " + String.join(", ", changes),
				data("device", dev(d), "oldState", st[0], "newState", newState, "oldMode", st[1], "newMode", newMode));
		st[0] = newState;
		st[1] = newMode;
	}

	// ------------------------------------------------------------------ end

	private void finish() {
		Map<String, Object> s = result.summaryMap();
		s.put("readings", readings);
		s.put("stateChanges", stateChanges);
		s.put("rulesTriggered", triggers);
		s.put("actionsExecuted", actionsExecuted);
		s.put("notifications", notifications.size());
		s.put("rulesRearmed", rearms);
		s.put("dc11Violations", violations);
		Map<String, Object> f = result.finalStateMap();
		Map<String, Object> measurements = new LinkedHashMap<>();
		List<String> text = new ArrayList<>();
		for (String m : Scenario.MEASUREMENTS) {
			Double v = twin.get(m);
			measurements.put(lower(m), v);
			text.add(lower(m) + " " + (v == null ? "?" : num(v)));
		}
		Map<String, Object> equipment = new LinkedHashMap<>();
		for (Map.Entry<EObject, String[]> e : devices.entrySet()) {
			String id = Dyn.str(e.getKey(), "identifier");
			String[] st = e.getValue();
			equipment.put(id, st[1] == null ? data("type", e.getKey().eClass().getName(), "state", st[0])
					: data("type", e.getKey().eClass().getName(), "state", st[0], "mode", st[1]));
			text.add(id + " " + st[0] + (st[1] == null ? "" : "/" + st[1]));
		}
		f.put("time", clock(end));
		f.put("classroom", roomId);
		f.put("measurements", measurements);
		f.put("equipment", equipment);
		f.put("notifications", new ArrayList<>(notifications));
		f.put("text", clock(end) + ": " + String.join(", ", text));
	}
}
