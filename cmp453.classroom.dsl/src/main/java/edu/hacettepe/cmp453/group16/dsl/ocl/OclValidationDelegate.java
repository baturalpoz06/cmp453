package edu.hacettepe.cmp453.group16.dsl.ocl;

import java.util.Map;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EValidator;

/**
 * EMF validation delegate for the delegate URI declared in the Submission 1 Ecore
 * ({@code validationDelegates = http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot}).
 *
 * <p>EMF's {@code EObjectValidator} looks up the constraint names listed in each EClass's
 * {@code constraints} annotation, fetches the OCL text from the Pivot annotation and calls this
 * delegate. Standalone (Maven/CLI) this class evaluates the text with {@link OclEvaluator}. It is
 * only registered if no other delegate (e.g. the real Eclipse OCL Pivot delegate inside an Eclipse
 * IDE with OCL installed) is already registered for that URI.
 */
public final class OclValidationDelegate implements EValidator.ValidationDelegate {

	public static final String PIVOT_DELEGATE_URI = "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot";

	private final Map<EClassKey, OclEvaluator> evaluators = new java.util.concurrent.ConcurrentHashMap<>();

	private record EClassKey(Object ePackage) {
	}

	public static synchronized void registerIfAbsent() {
		EValidator.ValidationDelegate.Registry registry = EValidator.ValidationDelegate.Registry.INSTANCE;
		if (registry.getValidationDelegate(PIVOT_DELEGATE_URI) == null) {
			registry.put(PIVOT_DELEGATE_URI, new OclValidationDelegate());
		}
	}

	private OclEvaluator evaluatorFor(EClass eClass) {
		return evaluators.computeIfAbsent(new EClassKey(eClass.getEPackage()),
				k -> new OclEvaluator(eClass.getEPackage()));
	}

	@Override
	public boolean validate(EClass eClass, EObject eObject, Map<Object, Object> context, EOperation invariant,
			String expression) {
		return holds(eClass, eObject, expression);
	}

	@Override
	public boolean validate(EClass eClass, EObject eObject, Map<Object, Object> context, String constraint,
			String expression) {
		return holds(eClass, eObject, expression);
	}

	/**
	 * A constraint that navigates through an unresolved cross-reference cannot be decided. It is
	 * not reported as a violation, because the unresolved reference itself is already an error:
	 * a linking error for DSL files, an "unresolved reference" finding for XMI files (see
	 * {@code ModelLoader}). This avoids misleading follow-up errors such as a DC-10 violation for
	 * a course name that does not exist.
	 */
	private boolean holds(EClass eClass, EObject eObject, String expression) {
		try {
			return evaluatorFor(eClass).holds(expression, eObject);
		} catch (OclEvaluator.UnresolvedReferenceException e) {
			return true;
		}
	}

	@Override
	public boolean validate(EDataType eDataType, Object value, Map<Object, Object> context, String constraint,
			String expression) {
		return true; // the metamodel declares no data-type constraints
	}
}
