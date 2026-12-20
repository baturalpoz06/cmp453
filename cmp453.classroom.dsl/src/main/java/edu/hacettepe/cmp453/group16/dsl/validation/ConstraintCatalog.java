package edu.hacettepe.cmp453.group16.dsl.validation;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Maps the 25 OCL invariant names of the Submission 1 Ecore to the domain constraints (DC-xx) or
 * other specification items they implement. Used for diagnostics output and the validation matrix.
 */
public final class ConstraintCatalog {

	public record Entry(String owner, String name, String tag, String meaning) {
	}

	private static final Map<String, Entry> ENTRIES = new LinkedHashMap<>();

	private static void add(String owner, String name, String tag, String meaning) {
		ENTRIES.put(name, new Entry(owner, name, tag, meaning));
	}

	static {
		add("ClassroomModel", "DC01_UniqueClassroomIdentifiers", "DC-01", "classroom identifiers are unique");
		add("ClassroomModel", "UniqueRuleNames", "Spec 3.8", "automation rule names are unique");
		add("Classroom", "DC01_NonemptyClassroomIdentifier", "DC-01", "classroom identifier is not empty");
		add("Classroom", "DC02_PositiveCapacity", "DC-02", "capacity > 0");
		add("Classroom", "DC03_UniqueEquipmentIdentifiers", "DC-03", "equipment identifiers unique within classroom");
		add("Classroom", "DC04_UniqueSensorIdentifiers", "DC-04", "sensor identifiers unique within classroom");
		add("Classroom", "DC09_NoConflictingCourses", "DC-09", "no two different courses overlap on the same day");
		add("Classroom", "DC10_EnrollmentWithinCapacity", "DC-10", "registered students <= capacity");
		add("Equipment", "NonemptyEquipmentIdentifier", "DC-03", "equipment identifier is not empty");
		add("Sensor", "NonemptySensorIdentifier", "DC-04", "sensor identifier is not empty");
		add("Sensor", "PositiveMeasurementInterval", "Spec 3.3 / OR-01", "measurement interval > 0");
		add("Course", "NonnegativeEnrollment", "Spec 3.4 / DC-10", "registered students >= 0");
		add("ScheduleEntry", "DC08_StartBeforeEnd", "DC-08", "start time < end time");
		add("ScheduleEntry", "MinutesWithinScheduleDay", "DC-08", "start in [0,1440), end in (0,1440]");
		add("ScheduleEntry", "CourseInSameModel", "Rel. 4", "scheduled course belongs to the same model");
		add("AutomationRule", "RuleClassroomInSameModel", "Rel. 6-8", "rule classroom belongs to the same model");
		add("ComparisonCondition", "CapacityFractionAppliesToOccupancy", "R-03",
				"capacity fraction thresholds only for OCCUPANCY");
		add("TemporalCondition", "PositiveConditionDuration", "OR-05", "temporal duration > 0");
		add("CapacityFractionThreshold", "CapacityFractionRange", "R-03", "fraction within [0,1]");
		add("DeviceAction", "DC13_EquipmentInRuleClassroom", "DC-13", "TurnOn/TurnOff target is in the rule's classroom");
		add("SetMode", "DC13_HvacInRuleClassroom", "DC-13/DC-14", "SetMode target (HVAC) is in the rule's classroom");
		add("Notify", "NotificationTargetInSameModel", "DC-13 / Rel. 8",
				"notification target is the model's notification service");
		add("Simulation", "DC15_PositiveSimulationParameters", "DC-15", "duration > 0 and interval > 0");
		add("Simulation", "SimulationStartWithinDay", "Spec 3.10", "start time within the day");
		add("Simulation", "SimulationClassroomInSameModel", "Rel. 9", "simulated classroom belongs to the same model");
	}

	private static final Pattern CONSTRAINT = Pattern.compile("The '([A-Za-z0-9_]+)' constraint");

	private ConstraintCatalog() {
	}

	public static Map<String, Entry> entries() {
		return ENTRIES;
	}

	/** Constraint name mentioned in an EMF diagnostic message, or null. */
	public static String constraintIn(String message) {
		Matcher m = CONSTRAINT.matcher(message == null ? "" : message);
		return m.find() ? m.group(1) : null;
	}

	/** DC tag for a diagnostic message (OCL constraint or multiplicity) or empty string. */
	public static String tagFor(String message) {
		String c = constraintIn(message);
		if (c != null && ENTRIES.containsKey(c)) {
			return ENTRIES.get(c).tag();
		}
		if (message != null && message.contains("feature 'conditions'")) {
			return "DC-12";
		}
		if (message != null && message.contains("feature 'actions'")) {
			return "DC-12";
		}
		if (message != null && message.contains("feature 'operands'")) {
			return "Spec 3.8 (AND)";
		}
		if (message != null && message.startsWith("DC-")) {
			return message.substring(0, 5);
		}
		return "";
	}
}
