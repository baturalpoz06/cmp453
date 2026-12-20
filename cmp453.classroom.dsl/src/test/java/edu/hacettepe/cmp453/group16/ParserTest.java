package edu.hacettepe.cmp453.group16;

import static edu.hacettepe.cmp453.group16.TestSupport.describe;
import static edu.hacettepe.cmp453.group16.TestSupport.errors;
import static edu.hacettepe.cmp453.group16.TestSupport.load;
import static edu.hacettepe.cmp453.group16.TestSupport.model;
import static edu.hacettepe.cmp453.group16.TestSupport.parse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.impl.DynamicEObjectImpl;
import org.junit.jupiter.api.Test;

import edu.hacettepe.cmp453.group16.dsl.metamodel.ClassroomMetamodel;
import edu.hacettepe.cmp453.group16.dsl.metamodel.Dyn;
import edu.hacettepe.cmp453.group16.twin.ModelLoader.Loaded;

/** Concrete syntax: parsing, value conversion and cross-reference linking. */
class ParserTest {

	@Test
	void eng101ParsesIntoAnInstanceOfTheOriginalMetamodel() throws Exception {
		Loaded l = load("eng-101.twin");
		assertFalse(l.hasErrors(), describe(l));
		EObject root = l.root();
		assertEquals("ClassroomModel", root.eClass().getName());
		assertEquals(ClassroomMetamodel.NS_URI, root.eClass().getEPackage().getNsURI());
		// the same EPackage instance that is registered from the Submission 1 .ecore, no generated model code
		assertSame(EPackage.Registry.INSTANCE.getEPackage(ClassroomMetamodel.NS_URI), root.eClass().getEPackage());
		assertInstanceOf(DynamicEObjectImpl.class, root);
	}

	@Test
	void eng101ContentMatchesTheSpecification() throws Exception {
		EObject root = load("eng-101.twin").root();
		EObject room = Dyn.list(root, "classrooms").get(0);
		assertEquals("ENG-101", Dyn.str(room, "identifier"));
		assertEquals(120, Dyn.integer(room, "capacity"));
		assertEquals(1, Dyn.integer(room, "floor"));
		assertEquals(List.of("Projector", "Light", "Hvac"),
				Dyn.list(room, "equipment").stream().map(e -> e.eClass().getName()).toList());
		assertEquals(List.of("P1", "L1", "AC1"),
				Dyn.list(room, "equipment").stream().map(e -> Dyn.str(e, "identifier")).toList());
		List<EObject> sensors = Dyn.list(room, "sensors");
		assertEquals(List.of("OCCUPANCY", "TEMPERATURE", "ILLUMINANCE"),
				sensors.stream().map(s -> Dyn.literal(s, "kind")).toList());
		sensors.forEach(s -> assertEquals(5, Dyn.integer(s, "measurementIntervalMinutes")));

		EObject entry = Dyn.list(room, "schedule").get(0);
		assertEquals("MONDAY", Dyn.literal(entry, "day"));
		assertEquals(9 * 60, Dyn.integer(entry, "startMinute"));
		assertEquals(11 * 60, Dyn.integer(entry, "endMinute"));
		EObject course = Dyn.ref(entry, "course");
		assertSame(Dyn.list(root, "courses").get(0), course, "schedule refers to the course object, not a copy");
		assertEquals("CENG301", Dyn.str(course, "code"));
		assertEquals("Software Engineering", Dyn.str(course, "name"));
		assertEquals(95, Dyn.integer(course, "registeredStudents"));

		List<EObject> rules = Dyn.list(root, "rules");
		assertEquals(3, rules.size());
		rules.forEach(r -> assertSame(room, Dyn.ref(r, "classroom")));

		EObject r01 = Dyn.list(rules.get(0), "conditions").get(0);
		assertEquals("TemporalCondition", r01.eClass().getName());
		assertEquals(10, Dyn.integer(r01, "durationMinutes"));
		EObject inner = Dyn.ref(r01, "condition");
		assertEquals("EQUAL", Dyn.literal(inner, "operator"));
		assertEquals(0.0, Dyn.decimal(Dyn.ref(inner, "threshold"), "value"));
		EObject turnOff = Dyn.list(rules.get(0), "actions").get(0);
		assertEquals("TurnOff", turnOff.eClass().getName());
		assertSame(Dyn.list(room, "equipment").get(1), Dyn.ref(turnOff, "target"));

		EObject r02 = Dyn.list(rules.get(1), "conditions").get(0);
		assertEquals("AndCondition", r02.eClass().getName());
		assertEquals(2, Dyn.list(r02, "operands").size());
		EObject setMode = Dyn.list(rules.get(1), "actions").get(0);
		assertSame(Dyn.list(room, "equipment").get(2), Dyn.ref(setMode, "target"));
		assertEquals("COOLING", Dyn.literal(setMode, "mode"));

		EObject r03 = Dyn.list(rules.get(2), "conditions").get(0);
		EObject fraction = Dyn.ref(r03, "threshold");
		assertEquals("CapacityFractionThreshold", fraction.eClass().getName());
		assertEquals(0.9, Dyn.decimal(fraction, "fraction"), 1e-12);
		EObject notify = Dyn.list(rules.get(2), "actions").get(0);
		assertSame(Dyn.ref(root, "notificationService"), Dyn.ref(notify, "target"));

		EObject sim = Dyn.list(root, "simulations").get(0);
		assertSame(room, Dyn.ref(sim, "classroom"));
		assertEquals("MONDAY", Dyn.literal(sim, "startDay"));
		assertEquals(540, Dyn.integer(sim, "startMinute"));
		assertEquals(120, Dyn.integer(sim, "durationMinutes"));
		assertEquals(5, Dyn.integer(sim, "intervalMinutes"));
	}

	@Test
	void valueConvertersForDurationsTimesDecimalsAndFractions() {
		Loaded l = parse(model("",
				"""
						rule "a" in R1 { when temperature < 18.5 for 1 hour then set AC1 mode heating }
						rule "b" in R1 { when occupancy > 0.75 of capacity then turn on L1 }
						rule "c" in R1 { when illuminance < -0.5 for 90 then turn on L1 }
						simulate R1 from Sunday 00:00 for 1440 minutes
						"""));
		assertFalse(l.hasErrors(), describe(l));
		List<EObject> rules = Dyn.list(l.root(), "rules");
		EObject a = Dyn.list(rules.get(0), "conditions").get(0);
		assertEquals(60, Dyn.integer(a, "durationMinutes"));
		assertEquals(18.5, Dyn.decimal(Dyn.ref(Dyn.ref(a, "condition"), "threshold"), "value"));
		EObject b = Dyn.list(rules.get(1), "conditions").get(0);
		assertEquals(0.75, Dyn.decimal(Dyn.ref(b, "threshold"), "fraction"));
		EObject c = Dyn.list(rules.get(2), "conditions").get(0);
		assertEquals(90, Dyn.integer(c, "durationMinutes"));
		assertEquals(-0.5, Dyn.decimal(Dyn.ref(Dyn.ref(c, "condition"), "threshold"), "value"));
		EObject second = Dyn.list(l.root(), "simulations").get(0); // 'rest' is inserted before the base simulation
		assertEquals("SUNDAY", Dyn.literal(second, "startDay"));
		assertEquals(0, Dyn.integer(second, "startMinute"));
		assertEquals(1440, Dyn.integer(second, "durationMinutes"));
		assertEquals(5, Dyn.integer(second, "intervalMinutes"), "metamodel default interval (assumption 2)");
		assertFalse(Dyn.isSet(second, "intervalMinutes"));
	}

	@Test
	void quotedIdentifiersAndQualifiedDeviceReferences() throws Exception {
		Loaded l = load("campus.twin");
		assertFalse(l.hasErrors(), describe(l));
		EObject lab = Dyn.list(l.root(), "classrooms").get(1);
		assertEquals("Lab 3/A", Dyn.str(lab, "identifier"));
		EObject labRule = Dyn.list(l.root(), "rules").get(5);
		assertSame(lab, Dyn.ref(labRule, "classroom"));
		EObject temporal = Dyn.list(labRule, "conditions").get(0);
		assertEquals("AndCondition", Dyn.ref(temporal, "condition").eClass().getName());

		Loaded q = parse(model("", """
				classroom R2 "Room Two" { capacity 10 floor 0 light LX }
				rule "q" in R1 { when occupancy > 0 then turn on R2.LX }
				"""));
		assertTrue(errors(q, "linking").isEmpty(), describe(q));
		EObject target = Dyn.ref(Dyn.list(Dyn.list(q.root(), "rules").get(0), "actions").get(0), "target");
		assertEquals("LX", Dyn.str(target, "identifier"));
		assertEquals("R2", Dyn.str(Dyn.ref(target, "classroom"), "identifier"));
	}

	@Test
	void sameDeviceNameInTwoRoomsResolvesWithinTheRuleRoom() {
		Loaded l = parse(model("", """
				classroom R2 "Room Two" { capacity 10 floor 0 light L1 }
				rule "one" in R1 { when occupancy = 0 then turn off L1 }
				rule "two" in R2 { when occupancy = 0 then turn off L1 }
				"""));
		assertFalse(l.hasErrors(), describe(l));
		List<EObject> rules = Dyn.list(l.root(), "rules");
		for (EObject rule : rules) {
			EObject target = Dyn.ref(Dyn.list(rule, "actions").get(0), "target");
			assertSame(Dyn.ref(rule, "classroom"), Dyn.ref(target, "classroom"));
		}
	}

	@Test
	void unknownTypesAreSyntaxErrors() throws Exception {
		assertEquals(1, errors(load("invalid/eng-101-syntax.twin"), "syntax").size());
		assertEquals(1, errors(load("invalid/eng-101-sensor-type.twin"), "syntax").size());
		assertFalse(errors(parse(model("schedule C1 on Monday from 09:60 to 10:00", "")), "syntax").isEmpty(),
				"minutes above 59 are rejected");
		assertFalse(errors(parse(model("", "rule \"x\" in R1 { when occupancy >= 1 then turn on L1 }")), "syntax")
				.isEmpty(), "only =, > and < exist");
	}

	@Test
	void unresolvedAndWronglyTypedReferencesAreLinkingErrors() throws Exception {
		Loaded l = load("invalid/eng-101-links.twin");
		List<String> messages = errors(l, "linking").stream().map(f -> f.message()).toList();
		assertEquals(4, messages.size(), describe(l));
		assertTrue(messages.stream().anyMatch(m -> m.contains("CENG999")));
		assertTrue(messages.stream().anyMatch(m -> m.contains("'L7'")));
		assertTrue(messages.stream().anyMatch(m -> m.startsWith("DC-14") && m.contains("'L1'")));
		assertTrue(messages.stream().anyMatch(m -> m.contains("ENG-404")));
		assertEquals(l.errors().size(), messages.size(),
				"constraints that depend on an unresolved reference produce no follow-up errors");
	}
}
