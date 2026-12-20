package edu.hacettepe.cmp453.group16.dsl.naming;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.naming.IQualifiedNameProvider;
import org.eclipse.xtext.naming.QualifiedName;

import edu.hacettepe.cmp453.group16.dsl.metamodel.Dyn;

/**
 * Names used for cross references (identifiers, not display names):
 * <ul>
 * <li>Classroom: its {@code identifier} (e.g. {@code ENG-101})</li>
 * <li>Course: its {@code code} (e.g. {@code CENG301})</li>
 * <li>Equipment and Sensor: room-scoped {@code <room>.<identifier>} (e.g. {@code ENG-101.L1})</li>
 * <li>NotificationService: the keyword {@code service}</li>
 * </ul>
 */
public class ClassroomDslQualifiedNameProvider extends IQualifiedNameProvider.AbstractImpl {

	@Override
	public QualifiedName getFullyQualifiedName(EObject obj) {
		String type = obj.eClass().getName();
		if (type.equals("Classroom")) {
			return name(Dyn.str(obj, "identifier"));
		}
		if (type.equals("Course")) {
			return name(Dyn.str(obj, "code"));
		}
		if (type.equals("NotificationService")) {
			return QualifiedName.create("service");
		}
		if (Dyn.is(obj, "Equipment") || type.equals("Sensor")) {
			EObject room = obj.eContainer();
			String roomId = room == null ? null : Dyn.str(room, "identifier");
			String id = Dyn.str(obj, "identifier");
			if (roomId == null || roomId.isEmpty() || id == null || id.isEmpty()) {
				return null;
			}
			return QualifiedName.create(roomId, id);
		}
		return null;
	}

	private static QualifiedName name(String s) {
		return s == null || s.isEmpty() ? null : QualifiedName.create(s);
	}
}
