package edu.hacettepe.cmp453.group16.dsl.linking;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.diagnostics.Diagnostic;
import org.eclipse.xtext.diagnostics.DiagnosticMessage;
import org.eclipse.xtext.diagnostics.Severity;
import org.eclipse.xtext.linking.impl.LinkingDiagnosticMessageProvider;

import edu.hacettepe.cmp453.group16.dsl.metamodel.Dyn;

/** Domain-specific messages for unresolved cross references (DC-13 / DC-14 / unknown names). */
public class ClassroomDslLinkingDiagnosticMessageProvider extends LinkingDiagnosticMessageProvider {

	@Override
	public DiagnosticMessage getUnresolvedProxyMessage(ILinkingDiagnosticContext context) {
		EObject ctx = context.getContext();
		String ref = context.getReference().getName();
		String text = context.getLinkText();
		String type = ctx.eClass().getName();
		String msg = null;
		if (ref.equals("target") && (type.equals("TurnOn") || type.equals("TurnOff") || type.equals("SetMode"))) {
			EObject rule = Dyn.owningRule(ctx);
			EObject room = rule == null ? null : Dyn.ref(rule, "classroom");
			String roomId = room == null || room.eIsProxy() ? "?" : Dyn.str(room, "identifier");
			EObject sameName = findDevice(room, text);
			if (type.equals("SetMode") && sameName != null) {
				msg = "DC-14: SetMode can only target HVAC equipment, but '" + text + "' in classroom " + roomId
						+ " is a " + sameName.eClass().getName();
			} else {
				msg = "DC-13: no equipment '" + text + "' exists in classroom " + roomId
						+ (type.equals("SetMode") ? " (an HVAC device is required)" : "")
						+ "; use <room>.<device> for devices of another room";
			}
		} else if (ref.equals("classroom")) {
			msg = "Unknown classroom identifier '" + text + "'";
		} else if (ref.equals("course")) {
			msg = "Unknown course code '" + text + "'";
		} else if (ref.equals("target") && type.equals("Notify")) {
			msg = "Notify requires the model's notification service; declare 'notification service' at the top of the file";
		}
		if (msg == null) {
			return super.getUnresolvedProxyMessage(context);
		}
		return new DiagnosticMessage(msg, Severity.ERROR, Diagnostic.LINKING_DIAGNOSTIC);
	}

	private static EObject findDevice(EObject room, String id) {
		if (room == null || room.eIsProxy()) {
			return null;
		}
		for (EObject d : Dyn.list(room, "equipment")) {
			if (id.equals(Dyn.str(d, "identifier"))) {
				return d;
			}
		}
		return null;
	}
}
