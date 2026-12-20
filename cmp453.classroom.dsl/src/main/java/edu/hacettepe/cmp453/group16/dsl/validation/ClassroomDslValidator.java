package edu.hacettepe.cmp453.group16.dsl.validation;

import java.util.List;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.xtext.validation.AbstractDeclarativeValidator;
import org.eclipse.xtext.validation.Check;

import edu.hacettepe.cmp453.group16.dsl.metamodel.ClassroomMetamodel;
import edu.hacettepe.cmp453.group16.dsl.metamodel.Dyn;

/**
 * DSL-level checks that complement the metamodel validation.
 *
 * <p>The 25 OCL invariants and all multiplicities of the Submission 1 metamodel are NOT
 * re-implemented here: Xtext's composite validator always runs EMF's {@code EObjectValidator}
 * (multiplicity, typing) which evaluates the OCL annotations of the original Ecore through the
 * registered validation delegate. This class only adds warnings for models that are valid but
 * cannot behave as intended in the simulator.
 */
public class ClassroomDslValidator extends AbstractDeclarativeValidator {

	public static final String NO_SENSOR_FOR_MEASUREMENT = "noSensorForMeasurement";

	@Override
	protected List<EPackage> getEPackages() {
		return List.of(ClassroomMetamodel.register());
	}

	/** A rule condition on a measurement that no sensor of the rule's classroom provides. */
	@Check
	public void checkMeasurementHasSensor(EObject condition) {
		if (!condition.eClass().getName().equals("ComparisonCondition")) {
			return;
		}
		String kind = Dyn.literal(condition, "measurement");
		EObject rule = Dyn.owningRule(condition);
		EObject room = rule == null ? null : Dyn.ref(rule, "classroom");
		if (kind == null || room == null || room.eIsProxy()) {
			return;
		}
		for (EObject sensor : Dyn.list(room, "sensors")) {
			if (kind.equals(Dyn.literal(sensor, "kind"))) {
				return;
			}
		}
		warning("Classroom " + Dyn.str(room, "identifier") + " has no " + kind
				+ " sensor; this condition can never be satisfied during simulation",
				Dyn.feature(condition, "measurement"), NO_SENSOR_FOR_MEASUREMENT);
	}

	/** A simulation whose classroom has no sensors produces no readings. */
	@Check
	public void checkSimulatedRoomHasSensors(EObject simulation) {
		if (!simulation.eClass().getName().equals("Simulation")) {
			return;
		}
		EObject room = Dyn.ref(simulation, "classroom");
		if (room != null && !room.eIsProxy() && Dyn.list(room, "sensors").isEmpty()) {
			warning("Classroom " + Dyn.str(room, "identifier") + " has no sensors; the simulation will not produce readings",
					Dyn.feature(simulation, "classroom"), "noSensors");
		}
	}
}
