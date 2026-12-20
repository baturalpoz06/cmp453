package edu.hacettepe.cmp453.group16.dsl.validation;

import org.eclipse.emf.ecore.EObject;

import edu.hacettepe.cmp453.group16.dsl.metamodel.Dyn;

/** Human readable, location independent labels for diagnostics (no file URIs). */
public final class ModelLabels {

	private ModelLabels() {
	}

	public static String time(int minute) {
		return String.format("%02d:%02d", minute / 60, minute % 60);
	}

	public static String label(EObject o) {
		if (o == null) {
			return "null";
		}
		String type = o.eClass().getName();
		switch (type) {
		case "ClassroomModel":
			return "ClassroomModel";
		case "Classroom":
			return "Classroom " + Dyn.str(o, "identifier");
		case "Course":
			return "Course " + Dyn.str(o, "code");
		case "Sensor":
			return "Sensor " + roomPrefix(o) + Dyn.str(o, "identifier");
		case "ScheduleEntry": {
			EObject course = Dyn.ref(o, "course");
			String code = course == null || course.eIsProxy() ? "?" : Dyn.str(course, "code");
			return "ScheduleEntry " + code + " " + Dyn.literal(o, "day") + " " + time(Dyn.integer(o, "startMinute"))
					+ "-" + time(Dyn.integer(o, "endMinute")) + " in " + roomPrefix(o).replace(".", "");
		}
		case "AutomationRule":
			return "AutomationRule '" + Dyn.str(o, "name") + "'";
		case "Simulation": {
			EObject room = Dyn.ref(o, "classroom");
			return "Simulation of " + (room == null || room.eIsProxy() ? "?" : Dyn.str(room, "identifier"));
		}
		case "NotificationService":
			return "NotificationService";
		default:
			break;
		}
		if (Dyn.is(o, "Equipment")) {
			return type + " " + roomPrefix(o) + Dyn.str(o, "identifier");
		}
		EObject rule = Dyn.owningRule(o);
		if (rule != null) {
			return type + " in rule '" + Dyn.str(rule, "name") + "'";
		}
		return type;
	}

	private static String roomPrefix(EObject o) {
		EObject room = Dyn.owningClassroom(o);
		return room == null ? "" : Dyn.str(room, "identifier") + ".";
	}
}
