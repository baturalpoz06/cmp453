package edu.hacettepe.cmp453.group16;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.eclipse.emf.common.util.BasicDiagnostic;
import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.ecore.EAnnotation;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EClassifier;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.EValidator;
import org.eclipse.emf.ecore.util.Diagnostician;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import edu.hacettepe.cmp453.group16.dsl.metamodel.ClassroomMetamodel;
import edu.hacettepe.cmp453.group16.dsl.ocl.OclEvaluator;
import edu.hacettepe.cmp453.group16.dsl.validation.ConstraintCatalog;
import edu.hacettepe.cmp453.group16.twin.ModelLoader;

/**
 * The original Submission 1 metamodel: all 25 OCL invariants are inside the supported subset and
 * catalogued, and the invariants that one DSL file cannot violate (cross-model references,
 * DC-05 sensor ownership) are checked on programmatically built dynamic EObjects.
 */
class MetamodelTest {

	private static final String PIVOT = "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot";

	@BeforeAll
	static void register() {
		ModelLoader.injector(); // registers the EPackage and the validation delegate
	}

	private static Map<String, String> invariants() {
		Map<String, String> out = new LinkedHashMap<>();
		for (EClassifier c : ClassroomMetamodel.ePackage().getEClassifiers()) {
			EAnnotation a = c.getEAnnotation(PIVOT);
			if (a != null) {
				a.getDetails().forEach(e -> out.put(e.getKey(), e.getValue()));
			}
		}
		return out;
	}

	@Test
	void all25InvariantsAreParsedByTheEvaluatorAndCatalogued() {
		Map<String, String> inv = invariants();
		assertEquals(25, inv.size());
		OclEvaluator evaluator = new OclEvaluator(ClassroomMetamodel.ePackage());
		inv.values().forEach(evaluator::parseOnly);
		assertEquals(new TreeSet<>(inv.keySet()), new TreeSet<>(ConstraintCatalog.entries().keySet()));
	}

	@Test
	void everyListedConstraintHasAnExpression() {
		for (EClassifier c : ClassroomMetamodel.ePackage().getEClassifiers()) {
			EAnnotation listed = c.getEAnnotation("http://www.eclipse.org/emf/2002/Ecore");
			if (listed == null || listed.getDetails().get("constraints") == null) {
				continue;
			}
			for (String name : listed.getDetails().get("constraints").split("\\s+")) {
				assertTrue(c.getEAnnotation(PIVOT).getDetails().containsKey(name), c.getName() + "." + name);
			}
		}
	}

	// ------------------------------------------------------------------ dynamic EObjects

	private static EObject create(String eClass, Object... values) {
		EObject o = EcoreUtil.create(ClassroomMetamodel.eClass(eClass));
		for (int i = 0; i < values.length; i += 2) {
			set(o, (String) values[i], values[i + 1]);
		}
		return o;
	}

	@SuppressWarnings("unchecked")
	private static void set(EObject o, String feature, Object value) {
		EStructuralFeature f = o.eClass().getEStructuralFeature(feature);
		if (f.getEType() instanceof EEnum e && value instanceof String s) {
			value = e.getEEnumLiteral(s);
		}
		if (f.isMany()) {
			((List<Object>) o.eGet(f)).add(value);
		} else {
			o.eSet(f, value);
		}
	}

	private static Set<String> violations(EObject root, List<String> messages) {
		Diagnostician d = new Diagnostician(EValidator.Registry.INSTANCE);
		BasicDiagnostic chain = d.createDefaultDiagnostic(root);
		d.validate(root, chain, d.createDefaultContext());
		Set<String> names = new TreeSet<>();
		collect(chain, names, messages);
		return names;
	}

	private static void collect(Diagnostic d, Set<String> names, List<String> messages) {
		if (d.getChildren().isEmpty() && d.getSeverity() == Diagnostic.ERROR) {
			messages.add(d.getMessage());
			String n = ConstraintCatalog.constraintIn(d.getMessage());
			if (n != null) {
				names.add(n);
			}
		}
		d.getChildren().forEach(c -> collect(c, names, messages));
	}

	private static EObject room(String id) {
		return create("Classroom", "identifier", id, "name", id, "capacity", 30, "floor", 0);
	}

	@Test
	void crossModelReferencesViolateTheSameModelInvariants() {
		EObject m1 = create("ClassroomModel");
		EObject m2 = create("ClassroomModel");
		EObject r1 = room("A");
		EObject r2 = room("B");
		set(m1, "classrooms", r1);
		set(m2, "classrooms", r2);
		EObject foreignCourse = create("Course", "code", "X", "name", "X", "registeredStudents", 5);
		set(m2, "courses", foreignCourse);
		set(r1, "schedule", create("ScheduleEntry", "day", "MONDAY", "startMinute", 60, "endMinute", 120,
				"course", foreignCourse));
		EObject service2 = create("NotificationService");
		set(m2, "notificationService", service2);
		EObject condition = create("ComparisonCondition", "measurement", "OCCUPANCY", "operator", "GREATER_THAN",
				"threshold", create("AbsoluteThreshold", "value", 0.0));
		EObject rule = create("AutomationRule", "name", "r", "classroom", r2, "conditions", condition, "actions",
				create("Notify", "message", "m", "target", service2));
		set(m1, "rules", rule);
		set(m1, "simulations", create("Simulation", "classroom", r2, "startDay", "MONDAY", "startMinute", 60,
				"durationMinutes", 60, "intervalMinutes", 5));

		List<String> messages = new ArrayList<>();
		assertEquals(Set.of("CourseInSameModel", "RuleClassroomInSameModel", "NotificationTargetInSameModel",
				"SimulationClassroomInSameModel"), violations(m1, messages), String.join("\n", messages));
	}

	@Test
	void sameModelReferencesAreValid() {
		EObject m = create("ClassroomModel");
		EObject r = room("A");
		set(m, "classrooms", r);
		EObject course = create("Course", "code", "X", "name", "X", "registeredStudents", 5);
		set(m, "courses", course);
		set(r, "schedule", create("ScheduleEntry", "day", "MONDAY", "startMinute", 60, "endMinute", 120,
				"course", course));
		List<String> messages = new ArrayList<>();
		assertEquals(Set.of(), violations(m, messages));
		assertTrue(messages.isEmpty(), String.join("\n", messages));
	}

	@Test
	void dc05SensorWithoutClassroomViolatesMultiplicity() {
		EObject sensor = create("Sensor", "identifier", "S", "kind", "OCCUPANCY", "measurementIntervalMinutes", 5);
		List<String> messages = new ArrayList<>();
		violations(sensor, messages);
		assertTrue(messages.stream().anyMatch(m -> m.contains("'classroom'") && m.contains("must be set")),
				String.join("\n", messages));
	}

	@Test
	void dc05ASensorIsContainedByExactlyOneClassroom() {
		EClass sensor = ClassroomMetamodel.eClass("Sensor");
		var classroom = (org.eclipse.emf.ecore.EReference) sensor.getEStructuralFeature("classroom");
		assertEquals(1, classroom.getLowerBound());
		assertEquals(1, classroom.getUpperBound());
		assertTrue(classroom.isContainer(), "Sensor.classroom is the opposite of the containment Classroom.sensors");
	}
}
