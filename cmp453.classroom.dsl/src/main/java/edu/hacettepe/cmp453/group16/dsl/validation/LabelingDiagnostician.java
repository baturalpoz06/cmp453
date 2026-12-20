package edu.hacettepe.cmp453.group16.dsl.validation;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EValidator;
import org.eclipse.xtext.validation.CancelableDiagnostician;

import com.google.inject.Inject;

/** Xtext diagnostician that labels objects with {@link ModelLabels} instead of file URIs. */
public class LabelingDiagnostician extends CancelableDiagnostician {

	@Inject
	public LabelingDiagnostician(EValidator.Registry registry) {
		super(registry);
	}

	@Override
	public String getObjectLabel(EObject eObject) {
		return ModelLabels.label(eObject);
	}
}
