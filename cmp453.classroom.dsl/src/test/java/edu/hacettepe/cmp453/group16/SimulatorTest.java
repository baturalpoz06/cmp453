package edu.hacettepe.cmp453.group16;

import static edu.hacettepe.cmp453.group16.TestSupport.at;
import static edu.hacettepe.cmp453.group16.TestSupport.containing;
import static edu.hacettepe.cmp453.group16.TestSupport.load;
import static edu.hacettepe.cmp453.group16.TestSupport.parse;
import static edu.hacettepe.cmp453.group16.TestSupport.simulate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import edu.hacettepe.cmp453.group16.twin.ModelLoader.Loaded;
import edu.hacettepe.cmp453.group16.twin.sim.Scenario;
import edu.hacettepe.cmp453.group16.twin.sim.Scenario.ScenarioException;
import edu.hacettepe.cmp453.group16.twin.sim.SimulationResult;
import edu.hacettepe.cmp453.group16.twin.sim.SimulationResult.LogEntry;

/** Rule execution and simulation semantics (OR-01 .. OR-06, DC-11, simulation assumptions). */
class SimulatorTest {

	/** A one-room model with the three required rules, parameterised by identifier and capacity. */
	private static Loaded room(String id, int capacity, String extraRules) {
		return parse("""
				notification service
				classroom %1$s "Room" {
					capacity %2$d
					floor 0
					light L1
					hvac AC1
					occupancy sensor OS every 5 min
					temperature sensor TS every 5 min
				}
				rule "R-01" in %1$s { when occupancy = 0 for 10 min then turn off L1 }
				rule "R-02" in %1$s { when occupancy > 0 and temperature > 26 then set AC1 mode cooling }
				rule "R-03" in %1$s { when occupancy > 90%% of capacity then notify service "almost full" }
				%3$s
				simulate %1$s from Wednesday 14:00 for 1 hour every 5 min
				""".formatted(id, capacity, extraRules));
	}

	private static String events(String initial, String... events) {
		return "{ \"initialState\": { " + initial + " }, \"events\": [" + String.join(",", events) + "] }";
	}

	private static String ev(String time, String measurement, double value) {
		return "{ \"time\": \"" + time + "\", \"measurement\": \"" + measurement + "\", \"value\": " + value + " }";
	}

	private static SimulationResult eng101(String scenarioFile) throws Exception {
		return simulate(load("eng-101.twin"),
				Files.readString(TestSupport.EXAMPLES.resolve(scenarioFile), StandardCharsets.UTF_8));
	}

	@Test
	void eng101ProducesTheRequiredOutcomes() throws Exception {
		SimulationResult r = eng101("eng-101.json");
		// 09:00 class begins
		assertEquals(1, at(r, "STATE", "MON 09:00", "occupancy 0 -> 95").size());
		// 09:30 R-02 -> AC1 cooling
		assertEquals(1, at(r, "RULE", "MON 09:30", "'Temperature Control' triggered").size());
		assertEquals(1, at(r, "STATE", "MON 09:30", "AC1 state INACTIVE -> ACTIVE, mode OFF -> COOLING").size());
		// 10:00 R-03 -> one notification for the whole lecture
		assertEquals(1, at(r, "RULE", "MON 10:00", "'Classroom Capacity Warning' triggered").size());
		assertEquals(1, r.entries("NOTIFY").size());
		assertEquals("MON 10:00", r.entries("NOTIFY").get(0).clock());
		// 10:30 temporal condition starts, 10:40 L1 off
		assertEquals(1, at(r, "TIMER", "MON 10:30", "became true").size());
		List<LogEntry> turnOff = containing(r, "ACTION", "TurnOff ENG-101.L1");
		assertEquals(1, turnOff.size());
		assertEquals("MON 10:40", turnOff.get(0).clock());
		assertEquals(1, at(r, "STATE", "MON 10:40", "L1 state ACTIVE -> INACTIVE").size());
		// each rule fired exactly once, run until 11:00
		assertEquals(3, r.entries("RULE").size());
		assertEquals(3, r.summary().get("rulesTriggered"));
		assertEquals(0, r.summary().get("dc11Violations"));
		assertEquals("MON 11:00", r.finalState().get("time"));
		assertTrue(((String) r.finalState().get("text")).endsWith("P1 ACTIVE, L1 INACTIVE, AC1 ACTIVE/COOLING"),
				(String) r.finalState().get("text"));
		// OR-01: three sensors every 5 minutes from 09:00 to 11:00 inclusive
		assertEquals(3 * 25, r.entries("READING").size());
	}

	@Test
	void nothingIsHardCodedForEng101() {
		// another identifier, capacity, day and time; the same rules behave the same way
		Loaded l = room("Z-9", 50, "");
		SimulationResult r = simulate(l, events("\"occupancy\": 0, \"temperature\": 20",
				ev("14:05", "OCCUPANCY", 46), ev("14:10", "TEMPERATURE", 27), ev("14:20", "OCCUPANCY", 0)));
		assertEquals(1, at(r, "NOTIFY", "WED 14:05", "almost full").size(), "46 > 45 = 90% of 50");
		assertEquals(1, at(r, "STATE", "WED 14:10", "Z-9.AC1").size());
		assertEquals(1, at(r, "ACTION", "WED 14:30", "TurnOff Z-9.L1").size());
	}

	@ParameterizedTest(name = "capacity {0}: occupancy {1} -> notifications {2}")
	@CsvSource({ "120, 108, 0", "120, 109, 1", "50, 45, 0", "50, 46, 1", "10, 10, 1", "10, 9, 0" })
	void capacityWarningUsesAStrictGreaterThanOnTheComputedThreshold(int capacity, int occupancy, int expected) {
		SimulationResult r = simulate(room("R", capacity, ""),
				events("\"occupancy\": 0, \"temperature\": 20", ev("14:05", "OCCUPANCY", occupancy)));
		assertEquals(expected, r.entries("NOTIFY").size());
	}

	@ParameterizedTest(name = "temperature {0} -> cooling {1}")
	@CsvSource({ "26, false", "26.01, true", "27, true" })
	void temperatureRuleBoundary(double temperature, boolean cooling) {
		SimulationResult r = simulate(room("R", 100, ""),
				events("\"occupancy\": 10, \"temperature\": " + temperature));
		assertEquals(cooling ? 1 : 0, containing(r, "RULE", "'R-02'").size());
	}

	@Test
	void temporalConditionNeedsTheFullDurationAndResetsWhenInterrupted() {
		// empty from 14:00, someone enters at 14:05 (5 min), empty again from 14:10; the 10 minutes
		// are only complete at 14:20
		SimulationResult r = simulate(room("R", 100, ""), events("\"occupancy\": 0, \"temperature\": 20",
				ev("14:05", "OCCUPANCY", 3), ev("14:10", "OCCUPANCY", 0)));
		assertEquals(1, at(r, "TIMER", "WED 14:05", "timer reset").size());
		List<LogEntry> off = containing(r, "ACTION", "TurnOff R.L1");
		assertEquals(1, off.size());
		assertEquals("WED 14:20", off.get(0).clock());
	}

	@Test
	void temporalConditionNotSatisfiedAfterNineMinutes() {
		Loaded l = parse("""
				classroom R "Room" { capacity 10 floor 0 light L1 occupancy sensor OS every 1 min }
				rule "off" in R { when occupancy = 0 for 10 min then turn off L1 }
				simulate R from Monday 08:00 for 30 min every 1 min
				""");
		SimulationResult r = simulate(l, events("\"occupancy\": 5",
				ev("08:01", "OCCUPANCY", 0), ev("08:10", "OCCUPANCY", 1), ev("08:15", "OCCUPANCY", 0)));
		List<LogEntry> off = containing(r, "ACTION", "TurnOff");
		assertEquals(1, off.size(), "08:01-08:10 is only 9 minutes");
		assertEquals("MON 08:25", off.get(0).clock());
	}

	@Test
	void ruleFiresOncePerQualifyingPeriodAndReArms() {
		SimulationResult r = simulate(room("R", 100, ""), events("\"occupancy\": 0, \"temperature\": 20",
				ev("14:05", "OCCUPANCY", 95), ev("14:20", "OCCUPANCY", 50), ev("14:30", "OCCUPANCY", 99)));
		List<LogEntry> notes = r.entries("NOTIFY");
		assertEquals(2, notes.size());
		assertEquals(List.of("WED 14:05", "WED 14:30"), notes.stream().map(LogEntry::clock).toList());
		assertEquals(1, at(r, "REARM", "WED 14:20", "'R-03'").size());
	}

	@Test
	void sensorsObserveTheEnvironmentOnlyAtTheirOwnInterval() {
		Loaded l = parse("""
				notification service
				classroom R "Room" { capacity 10 floor 0 occupancy sensor OS every 10 min }
				rule "busy" in R { when occupancy > 0 then notify service "busy" }
				simulate R from Monday 08:00 for 30 min every 5 min
				""");
		SimulationResult r = simulate(l, events("\"occupancy\": 0", ev("08:03", "OCCUPANCY", 4)));
		assertEquals(List.of("MON 08:00", "MON 08:10", "MON 08:20", "MON 08:30"),
				r.entries("READING").stream().map(LogEntry::clock).toList());
		assertEquals("MON 08:10", r.entries("NOTIFY").get(0).clock(), "the change at 08:03 is seen at 08:10");
	}

	@Test
	void dc11InvalidOccupancyReadingsAreRejectedAtRuntime() throws Exception {
		SimulationResult r = eng101("eng-101-dc11.json");
		assertEquals(6, r.entries("VIOLATION").size());
		assertTrue(r.entries("VIOLATION").stream().allMatch(e -> e.text().startsWith("DC-11")));
		assertEquals(1, at(r, "VIOLATION", "MON 09:20", "occupancy 130").size());
		assertEquals(1, at(r, "VIOLATION", "MON 09:30", "occupancy -3").size());
		assertEquals(1, at(r, "VIOLATION", "MON 09:40", "occupancy 100.5").size());
		// the faulty 130 never reaches the digital state, so R-03 is not triggered by it
		assertEquals(List.of("MON 09:50"), r.entries("NOTIFY").stream().map(LogEntry::clock).toList());
		assertEquals(6, r.summary().get("dc11Violations"));
	}

	@Test
	void multipleSimulationsNeedASelection() throws Exception {
		Loaded campus = load("campus.twin");
		String json = "{ \"initialState\": { \"occupancy\": 0 } }";
		assertThrows(ScenarioException.class, () -> simulate(campus, json));
		SimulationResult lab = simulate(campus, json, "Lab 3/A");
		assertEquals("THU 10:30", lab.finalState().get("time"));
		assertEquals("Lab 3/A", lab.finalState().get("classroom"));
	}

	@Test
	void initialEquipmentStateComesFromScenarioThenModelThenDefault() throws Exception {
		SimulationResult r = simulate(load("campus.twin"),
				Files.readString(TestSupport.EXAMPLES.resolve("campus-lab.json"), StandardCharsets.UTF_8));
		assertEquals(1, containing(r, "INIT", "LAB-LIGHTS (Light) state ACTIVE [model]").size());
		assertEquals(1, containing(r, "INIT", "AC-NORTH (Hvac) state INACTIVE [scenario], mode OFF [scenario]").size());
		assertEquals(1, containing(r, "INIT", "AC-SOUTH (Hvac) state INACTIVE [default], mode OFF [default]").size());
		@SuppressWarnings("unchecked")
		Map<String, Object> equipment = (Map<String, Object>) r.finalState().get("equipment");
		assertEquals(Map.of("type", "Hvac", "state", "ACTIVE", "mode", "COOLING"), equipment.get("AC-NORTH"));
	}

	@ParameterizedTest(name = "{0}")
	@CsvSource(delimiter = '|', value = {
			"malformed JSON          | { \"events\": [ }",
			"not an object           | [1, 2]",
			"unknown key             | { \"event\": [] }",
			"unknown measurement     | { \"events\": [ { \"time\": \"09:00\", \"measurement\": \"HUMIDITY\", \"value\": 1 } ] }",
			"bad time                | { \"events\": [ { \"time\": \"9:75\", \"measurement\": \"OCCUPANCY\", \"value\": 1 } ] }",
			"missing value           | { \"events\": [ { \"time\": \"09:00\", \"measurement\": \"OCCUPANCY\" } ] }",
			"value is text           | { \"events\": [ { \"time\": \"09:00\", \"measurement\": \"OCCUPANCY\", \"value\": \"5\" } ] }",
			"bad equipment state     | { \"initialState\": { \"equipment\": { \"L1\": { \"state\": \"ON\" } } } }",
			"bad day                 | { \"events\": [ { \"time\": \"09:00\", \"day\": \"FUNDAY\", \"measurement\": \"OCCUPANCY\", \"value\": 1 } ] }" })
	void malformedScenariosAreRejected(String name, String json) {
		assertThrows(ScenarioException.class, () -> Scenario.parse(json), name);
	}

	@ParameterizedTest(name = "{0}")
	@CsvSource(delimiter = '|', value = {
			"event before start      | { \"events\": [ { \"time\": \"13:55\", \"measurement\": \"OCCUPANCY\", \"value\": 1 } ] }",
			"event after end         | { \"events\": [ { \"time\": \"15:01\", \"measurement\": \"OCCUPANCY\", \"value\": 1 } ] }",
			"unknown equipment       | { \"initialState\": { \"equipment\": { \"L9\": { \"state\": \"ACTIVE\" } } } }",
			"mode for a light        | { \"initialState\": { \"equipment\": { \"L1\": { \"mode\": \"COOLING\" } } } }",
			"initial occupancy > cap | { \"initialState\": { \"occupancy\": 101 } }",
			"wrong classroom         | { \"classroom\": \"ENG-101\" }" })
	void scenariosInconsistentWithTheModelAreRejected(String name, String json) {
		Loaded l = room("R", 100, "");
		assertThrows(ScenarioException.class, () -> simulate(l, json), name);
	}
}
