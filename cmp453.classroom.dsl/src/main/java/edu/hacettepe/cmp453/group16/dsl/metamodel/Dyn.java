package edu.hacettepe.cmp453.group16.dsl.metamodel;

import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;

/** Small reflective accessors for dynamic EObjects of the classroom metamodel. */
public final class Dyn {

	private Dyn() {
	}

	public static EStructuralFeature feature(EObject o, String name) {
		EStructuralFeature f = o.eClass().getEStructuralFeature(name);
		if (f == null) {
			throw new IllegalArgumentException(o.eClass().getName() + " has no feature '" + name + "'");
		}
		return f;
	}

	public static Object get(EObject o, String name) {
		return o == null ? null : o.eGet(feature(o, name));
	}

	public static boolean isSet(EObject o, String name) {
		return o != null && o.eIsSet(feature(o, name));
	}

	public static EObject ref(EObject o, String name) {
		Object v = get(o, name);
		return v instanceof EObject e ? e : null;
	}

	@SuppressWarnings("unchecked")
	public static List<EObject> list(EObject o, String name) {
		Object v = get(o, name);
		return v instanceof List<?> l ? (List<EObject>) l : Collections.emptyList();
	}

	public static String str(EObject o, String name) {
		Object v = get(o, name);
		return v == null ? null : v.toString();
	}

	public static int integer(EObject o, String name) {
		Object v = get(o, name);
		return v instanceof Number n ? n.intValue() : 0;
	}

	public static double decimal(EObject o, String name) {
		Object v = get(o, name);
		return v instanceof Number n ? n.doubleValue() : 0.0;
	}

	/** Literal name of an enum-typed attribute, or null when the (unsettable) attribute is unset. */
	public static String literal(EObject o, String name) {
		if (o == null) {
			return null;
		}
		EStructuralFeature f = feature(o, name);
		if (f.isUnsettable() && !o.eIsSet(f)) {
			return null;
		}
		Object v = o.eGet(f);
		return v instanceof Enumerator e ? e.getName() : null;
	}

	public static boolean is(EObject o, String eClassName) {
		if (o == null) {
			return false;
		}
		EClass c = o.eClass();
		if (c.getName().equals(eClassName)) {
			return true;
		}
		for (EClass s : c.getEAllSuperTypes()) {
			if (s.getName().equals(eClassName)) {
				return true;
			}
		}
		return false;
	}

	/** The classroom an object is (transitively) contained in, or null. */
	public static EObject owningClassroom(EObject o) {
		EObject c = o;
		while (c != null && !is(c, "Classroom")) {
			c = c.eContainer();
		}
		return c;
	}

	/** The automation rule an object is (transitively) contained in, or null. */
	public static EObject owningRule(EObject o) {
		EObject c = o;
		while (c != null && !is(c, "AutomationRule")) {
			c = c.eContainer();
		}
		return c;
	}
}
