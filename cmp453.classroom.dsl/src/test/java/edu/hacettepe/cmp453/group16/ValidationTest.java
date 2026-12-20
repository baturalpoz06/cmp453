package edu.hacettepe.cmp453.group16;

import static edu.hacettepe.cmp453.group16.TestSupport.describe;
import static edu.hacettepe.cmp453.group16.TestSupport.errors;
import static edu.hacettepe.cmp453.group16.TestSupport.load;
import static edu.hacettepe.cmp453.group16.TestSupport.model;
import static edu.hacettepe.cmp453.group16.TestSupport.parse;
import static edu.hacettepe.cmp453.group16.TestSupport.violated;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import edu.hacettepe.cmp453.group16.twin.ModelLoader.Finding;
import edu.hacettepe.cmp453.group16.twin.ModelLoader.Loaded;

/**
 * Static semantic validation: each case breaks exactly one constraint of a valid base model and
 * expects exactly that OCL invariant (from the original Ecore) or multiplicity to be reported.
 */
class ValidationTest {

	@Test
	void baseModelAndExamplesAreValid() throws Exception {
		Loaded base = parse(model("", ""));
		assertFalse(base.hasErrors(), describe(base));
		assertTrue(base.findings().isEmpty(), describe(base));
		for (String f : List.of("eng-101.twin", "campus.twin")) {
			Loaded l = load(f);
			assertTrue(l.findings().isEmpty(), f + "\n" + describe(l));
		}
	}

	static Stream<Arguments> oclViolations() {
		return Stream.of(
				Arguments.of("DC01_UniqueClassroomIdentifiers", "",
						"classroom X \"a\" { capacity 5 floor 0 }\nclassroom X \"b\" { capacity 5 floor 0 }"),
				Arguments.of("DC01_NonemptyClassroomIdentifier", "", "classroom \"\" \"empty\" { capacity 5 floor 0 }"),
				Arguments.of("DC02_PositiveCapacity", "", "classroom R2 \"zero\" { capacity 0 floor 0 }"),
				Arguments.of("DC02_PositiveCapacity", "", "classroom R2 \"negative\" { capacity -4 floor 0 }"),
				Arguments.of("DC03_UniqueEquipmentIdentifiers", "hvac L1", ""),
				Arguments.of("DC04_UniqueSensorIdentifiers", "occupancy sensor TS every 1 min", ""),
				Arguments.of("PositiveMeasurementInterval", "occupancy sensor OS2 every 0 min", ""),
				Arguments.of("DC08_StartBeforeEnd", "schedule C1 on Monday from 10:00 to 09:00", ""),
				Arguments.of("DC08_StartBeforeEnd", "schedule C1 on Monday from 10:00 to 10:00", ""),
				Arguments.of("MinutesWithinScheduleDay", "schedule C1 on Friday from 23:00 to 24:30", ""),
				Arguments.of("DC09_NoConflictingCourses",
						"schedule C1 on Monday from 09:00 to 11:00\nschedule C2 on Monday from 10:59 to 12:00",
						"course C2 \"Course Two\" students 10"),
				Arguments.of("DC10_EnrollmentWithinCapacity", "schedule BIG on Monday from 09:00 to 10:00",
						"course BIG \"Big\" students 51"),
				Arguments.of("NonnegativeEnrollment", "", "course NEG \"Negative\" students -1"),
				Arguments.of("UniqueRuleNames", "",
						"rule \"same\" in R1 { when occupancy > 0 then turn on L1 }\n"
								+ "rule \"same\" in R1 { when occupancy = 0 then turn off L1 }"),
				Arguments.of("PositiveConditionDuration", "",
						"rule \"t\" in R1 { when occupancy = 0 for 0 min then turn off L1 }"),
				Arguments.of("CapacityFractionAppliesToOccupancy", "",
						"rule \"f\" in R1 { when temperature > 50% of capacity then turn on L1 }"),
				Arguments.of("CapacityFractionRange", "",
						"rule \"f\" in R1 { when occupancy > 101% of capacity then turn on L1 }"),
				Arguments.of("CapacityFractionRange", "",
						"rule \"f\" in R1 { when occupancy > -1% of capacity then turn on L1 }"),
				Arguments.of("DC13_EquipmentInRuleClassroom", "",
						"classroom R2 \"Two\" { capacity 10 floor 0 light LX }\n"
								+ "rule \"x\" in R1 { when occupancy > 0 then turn on R2.LX }"),
				Arguments.of("DC13_HvacInRuleClassroom", "",
						"classroom R2 \"Two\" { capacity 10 floor 0 hvac HX }\n"
								+ "rule \"x\" in R1 { when occupancy > 0 then set R2.HX mode cooling }"),
				Arguments.of("DC15_PositiveSimulationParameters", "",
						"simulate R1 from Monday 08:00 for 0 min every 5 min"),
				Arguments.of("DC15_PositiveSimulationParameters", "",
						"simulate R1 from Monday 08:00 for 2 hours every 0 min"),
				Arguments.of("SimulationStartWithinDay", "", "simulate R1 from Monday 25:00 for 1 hour"));
	}

	@ParameterizedTest(name = "{0}: {1} {2}")
	@MethodSource("oclViolations")
	void eachOclInvariantIsReported(String constraint, String roomBody, String rest) {
		Loaded l = parse(model(roomBody, rest));
		assertTrue(errors(l, "syntax").isEmpty() && errors(l, "linking").isEmpty(), describe(l));
		assertEquals(Set.of(constraint), violated(l), describe(l));
		assertEquals(1, l.errors().size(), describe(l));
	}

	static Stream<Arguments> multiplicityViolations() {
		return Stream.of(
				Arguments.of("actions", "DC-12", "rule \"no action\" in R1 { when occupancy > 0 }"),
				Arguments.of("conditions", "DC-12", "rule \"no condition\" in R1 { then turn on L1 }"),
				Arguments.of("operands", "Spec 3.8 (AND)",
						"rule \"one operand\" in R1 { when all(occupancy > 0) then turn on L1 }"));
	}

	@ParameterizedTest(name = "{0}")
	@MethodSource("multiplicityViolations")
	void multiplicitiesOfTheMetamodelAreReported(String feature, String tag, String rest) {
		Loaded l = parse(model("", rest));
		List<Finding> found = errors(l, "multiplicity");
		assertEquals(1, l.errors().size(), describe(l));
		assertEquals(1, found.size(), describe(l));
		assertTrue(found.get(0).message().contains("feature '" + feature + "'"), describe(l));
		assertEquals(tag, found.get(0).tag());
	}

	@ParameterizedTest
	@ValueSource(strings = {
			// DC-02 / DC-10 boundaries: capacity 1 and enrollment equal to capacity
			"classroom R2 \"Tiny\" { capacity 1 floor -1 schedule ONE on Monday from 08:00 to 09:00 }\n"
					+ "course ONE \"One\" students 1",
			// DC-09 boundary: back-to-back courses do not overlap
			"classroom R2 \"Two\" { capacity 10 floor 0\n schedule A on Monday from 08:00 to 10:00\n"
					+ " schedule B on Monday from 10:00 to 12:00 }\n"
					+ "course A \"A\" students 0\ncourse B \"B\" students 10",
			// DC-09: the same course twice, and different days, are allowed
			"classroom R2 \"Two\" { capacity 10 floor 0\n schedule A on Monday from 08:00 to 10:00\n"
					+ " schedule A on Monday from 09:00 to 11:00\n schedule B on Tuesday from 08:00 to 10:00 }\n"
					+ "course A \"A\" students 3\ncourse B \"B\" students 3",
			// schedule day boundaries 00:00 - 24:00
			"classroom R2 \"Two\" { capacity 10 floor 0 schedule A on Sunday from 00:00 to 24:00 }\n"
					+ "course A \"A\" students 3",
			// fraction boundaries 0% and 100%, temporal duration 1 minute
			"rule \"lo\" in R1 { when occupancy > 0% of capacity for 1 min then turn on L1 }\n"
					+ "rule \"hi\" in R1 { when occupancy = 100% of capacity then notify service \"full\" }",
			// simulation boundaries: 1 minute, starting at 23:59
			"simulate R1 from Saturday 23:59 for 1 min every 1 min" })
	void boundaryValuesAreValid(String rest) {
		Loaded l = parse(model("", rest));
		assertFalse(l.hasErrors(), describe(l));
	}

	@Test
	void invalidEng101CopyReportsEveryInjectedViolation() throws Exception {
		Loaded l = load("invalid/eng-101-ocl.twin");
		assertEquals(Set.of("DC01_UniqueClassroomIdentifiers", "DC01_NonemptyClassroomIdentifier",
				"DC02_PositiveCapacity", "DC03_UniqueEquipmentIdentifiers", "DC04_UniqueSensorIdentifiers",
				"PositiveMeasurementInterval", "DC08_StartBeforeEnd", "MinutesWithinScheduleDay",
				"DC09_NoConflictingCourses", "DC10_EnrollmentWithinCapacity", "NonnegativeEnrollment",
				"UniqueRuleNames", "PositiveConditionDuration", "CapacityFractionAppliesToOccupancy",
				"CapacityFractionRange", "DC13_EquipmentInRuleClassroom", "DC15_PositiveSimulationParameters"),
				violated(l), describe(l));
		assertEquals(3, errors(l, "multiplicity").size(), describe(l));
		assertEquals(20, l.errors().size(), describe(l));
	}

	@Test
	void ruleOnUnsensedMeasurementIsAWarningNotAnError() {
		Loaded l = parse("""
				notification service
				classroom R1 "Room" { capacity 10 floor 0 light L1 occupancy sensor OS every 5 min }
				rule "dark" in R1 { when illuminance < 100 then turn on L1 }
				simulate R1 from Monday 08:00 for 1 hour
				""");
		assertFalse(l.hasErrors(), describe(l));
		assertEquals(1, l.findings().size(), describe(l));
		assertEquals("WARNING", l.findings().get(0).severity());
	}
}
