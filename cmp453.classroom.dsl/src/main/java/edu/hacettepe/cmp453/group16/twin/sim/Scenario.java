package edu.hacettepe.cmp453.group16.twin.sim;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;

/**
 * Scenario input (JSON): initial digital state and timed environment events.
 *
 * <pre>
 * {
 *   "description": "...",                       optional
 *   "classroom": "ENG-101",                     optional: selects the Simulation of this room
 *   "initialState": {
 *     "occupancy": 0, "temperature": 24.0, "illuminance": 450,        optional each
 *     "equipment": { "L1": { "state": "ACTIVE" }, "AC1": { "state": "INACTIVE", "mode": "OFF" } }
 *   },
 *   "events": [
 *     { "time": "09:30", "measurement": "TEMPERATURE", "value": 27, "description": "..." },
 *     { "time": "10:00", "day": "MONDAY", "measurement": "OCCUPANCY", "value": 110 }
 *   ]
 * }
 * </pre>
 *
 * An event changes the simulated physical environment at the given time. Sensors observe the
 * environment at their own measurement intervals (OR-01); the readings update the digital state
 * (OR-02). Unknown keys and malformed values are rejected (no silent correction).
 */
public final class Scenario {

	public static final class ScenarioException extends RuntimeException {
		private static final long serialVersionUID = 1L;

		public ScenarioException(String message) {
			super(message);
		}
	}

	/** Environment change; {@code day} is null when the simulation start day is meant. */
	public record Event(int index, String day, int minuteOfDay, String measurement, double value,
			String description) {
	}

	/** Initial equipment state; null fields mean "use the model value / default". */
	public record EquipmentInit(String state, String mode) {
	}

	public static final List<String> MEASUREMENTS = List.of("OCCUPANCY", "TEMPERATURE", "ILLUMINANCE");
	public static final List<String> DAYS = List.of("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY",
			"SATURDAY", "SUNDAY");
	private static final Set<String> STATES = Set.of("ACTIVE", "INACTIVE");
	private static final Set<String> MODES = Set.of("OFF", "HEATING", "COOLING", "AUTOMATIC");
	private static final Pattern TIME = Pattern.compile("(\\d{1,2}):(\\d{2})");

	private String description = "";
	private String classroom;
	private final Map<String, Double> initialMeasurements = new LinkedHashMap<>();
	private final Map<String, EquipmentInit> initialEquipment = new LinkedHashMap<>();
	private final List<Event> events = new ArrayList<>();

	private Scenario() {
	}

	public String description() {
		return description;
	}

	public String classroom() {
		return classroom;
	}

	public Map<String, Double> initialMeasurements() {
		return Collections.unmodifiableMap(initialMeasurements);
	}

	public Map<String, EquipmentInit> initialEquipment() {
		return Collections.unmodifiableMap(initialEquipment);
	}

	public List<Event> events() {
		return Collections.unmodifiableList(events);
	}

	public static Scenario parse(String json) {
		JsonElement rootEl;
		try {
			rootEl = JsonParser.parseString(json);
		} catch (JsonParseException e) {
			throw new ScenarioException("malformed JSON: " + e.getMessage());
		}
		if (!rootEl.isJsonObject()) {
			throw new ScenarioException("the scenario must be a JSON object");
		}
		JsonObject root = rootEl.getAsJsonObject();
		allowOnly(root, "scenario", Set.of("description", "classroom", "initialState", "events"));
		Scenario s = new Scenario();
		if (root.has("description")) {
			s.description = string(root, "description", "scenario");
		}
		if (root.has("classroom")) {
			s.classroom = string(root, "classroom", "scenario");
		}
		if (root.has("initialState")) {
			JsonObject init = object(root.get("initialState"), "initialState");
			allowOnly(init, "initialState", Set.of("occupancy", "temperature", "illuminance", "equipment"));
			for (String m : MEASUREMENTS) {
				String key = m.toLowerCase(Locale.ROOT);
				if (init.has(key)) {
					s.initialMeasurements.put(m, number(init.get(key), "initialState." + key));
				}
			}
			if (init.has("equipment")) {
				JsonObject eq = object(init.get("equipment"), "initialState.equipment");
				for (Map.Entry<String, JsonElement> e : eq.entrySet()) {
					String where = "initialState.equipment." + e.getKey();
					JsonObject o = object(e.getValue(), where);
					allowOnly(o, where, Set.of("state", "mode"));
					String state = o.has("state") ? upper(string(o, "state", where)) : null;
					String mode = o.has("mode") ? upper(string(o, "mode", where)) : null;
					if (state != null && !STATES.contains(state)) {
						throw new ScenarioException(where + ".state must be ACTIVE or INACTIVE, found " + state);
					}
					if (mode != null && !MODES.contains(mode)) {
						throw new ScenarioException(where + ".mode must be one of " + MODES + ", found " + mode);
					}
					s.initialEquipment.put(e.getKey(), new EquipmentInit(state, mode));
				}
			}
		}
		if (root.has("events")) {
			JsonElement evs = root.get("events");
			if (!evs.isJsonArray()) {
				throw new ScenarioException("'events' must be an array");
			}
			int i = 0;
			for (JsonElement el : evs.getAsJsonArray()) {
				String where = "events[" + i + "]";
				JsonObject o = object(el, where);
				allowOnly(o, where, Set.of("time", "day", "measurement", "value", "description"));
				for (String required : List.of("time", "measurement", "value")) {
					if (!o.has(required)) {
						throw new ScenarioException(where + " misses '" + required + "'");
					}
				}
				String time = string(o, "time", where);
				Matcher m = TIME.matcher(time);
				if (!m.matches() || Integer.parseInt(m.group(2)) > 59 || Integer.parseInt(m.group(1)) > 23) {
					throw new ScenarioException(where + ".time must be HH:MM (00:00-23:59), found " + time);
				}
				int minute = Integer.parseInt(m.group(1)) * 60 + Integer.parseInt(m.group(2));
				String day = o.has("day") ? upper(string(o, "day", where)) : null;
				if (day != null && !DAYS.contains(day)) {
					throw new ScenarioException(where + ".day must be one of " + DAYS + ", found " + day);
				}
				String measurement = upper(string(o, "measurement", where));
				if (!MEASUREMENTS.contains(measurement)) {
					throw new ScenarioException(where + ".measurement must be one of " + MEASUREMENTS + ", found "
							+ measurement);
				}
				double value = number(o.get("value"), where + ".value");
				String desc = o.has("description") ? string(o, "description", where) : "";
				s.events.add(new Event(i, day, minute, measurement, value, desc));
				i++;
			}
		}
		return s;
	}

	private static String upper(String s) {
		return s.trim().toUpperCase(Locale.ROOT);
	}

	private static void allowOnly(JsonObject o, String where, Set<String> keys) {
		for (String k : o.keySet()) {
			if (!keys.contains(k)) {
				throw new ScenarioException("unknown key '" + k + "' in " + where + " (allowed: " + keys + ")");
			}
		}
	}

	private static JsonObject object(JsonElement e, String where) {
		if (e == null || !e.isJsonObject()) {
			throw new ScenarioException(where + " must be a JSON object");
		}
		return e.getAsJsonObject();
	}

	private static String string(JsonObject o, String key, String where) {
		JsonElement e = o.get(key);
		if (e == null || !e.isJsonPrimitive() || !((JsonPrimitive) e).isString()) {
			throw new ScenarioException(where + "." + key + " must be a string");
		}
		return e.getAsString();
	}

	private static double number(JsonElement e, String where) {
		if (e == null || !e.isJsonPrimitive() || !((JsonPrimitive) e).isNumber()) {
			throw new ScenarioException(where + " must be a number");
		}
		double d = e.getAsDouble();
		if (Double.isNaN(d) || Double.isInfinite(d)) {
			throw new ScenarioException(where + " must be a finite number");
		}
		return d;
	}
}
