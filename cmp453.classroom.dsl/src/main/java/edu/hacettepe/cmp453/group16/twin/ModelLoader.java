package edu.hacettepe.cmp453.group16.twin;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.BasicDiagnostic;
import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EValidator;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.Diagnostician;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.xtext.resource.XtextResource;
import org.eclipse.xtext.resource.XtextResourceSet;
import org.eclipse.xtext.util.CancelIndicator;
import org.eclipse.xtext.validation.CheckMode;
import org.eclipse.xtext.validation.IResourceValidator;
import org.eclipse.xtext.validation.Issue;

import com.google.inject.Injector;

import edu.hacettepe.cmp453.group16.dsl.ClassroomDslStandaloneSetup;
import edu.hacettepe.cmp453.group16.dsl.metamodel.ClassroomMetamodel;
import edu.hacettepe.cmp453.group16.dsl.validation.ConstraintCatalog;
import edu.hacettepe.cmp453.group16.dsl.validation.ModelLabels;

/** Parses DSL files with the generated Xtext parser and validates them; loads/validates XMI. */
public final class ModelLoader {

	/** One diagnostic. {@code kind}: syntax, linking, multiplicity, ocl, dsl-check, emf. */
	public record Finding(String severity, String kind, int line, int column, String tag, String message) {

		public boolean isError() {
			return severity.equals("ERROR");
		}

		public String format(String fileName) {
			String where = line > 0 ? fileName + ":" + line + ":" + column : fileName;
			return String.format("%-7s %s [%s%s] %s", severity, where, kind, tag.isEmpty() ? "" : " " + tag, message);
		}
	}

	/** Result of loading a model. */
	public record Loaded(Resource resource, EObject root, List<Finding> findings) {

		public boolean hasErrors() {
			return findings.stream().anyMatch(Finding::isError);
		}

		public List<Finding> errors() {
			return findings.stream().filter(Finding::isError).toList();
		}
	}

	private ModelLoader() {
	}

	public static Injector injector() {
		return ClassroomDslStandaloneSetup.injector();
	}

	/** Parse, link and validate a {@code .twin} file. */
	public static Loaded loadDsl(Path file) throws IOException {
		XtextResourceSet rs = injector().getInstance(XtextResourceSet.class);
		URI uri = URI.createFileURI(file.toAbsolutePath().normalize().toString());
		Resource resource = rs.createResource(uri);
		resource.load(Collections.emptyMap());
		return validate(resource);
	}

	/** Parse, link and validate DSL text (used by tests). */
	public static Loaded parseText(String text) {
		XtextResourceSet rs = injector().getInstance(XtextResourceSet.class);
		Resource resource = rs.createResource(URI.createURI("memory:/model.twin"));
		try {
			resource.load(new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8)), Collections.emptyMap());
		} catch (IOException e) {
			throw new IllegalStateException(e);
		}
		return validate(resource);
	}

	private static Loaded validate(Resource resource) {
		EcoreUtil.resolveAll(resource);
		IResourceValidator validator = ((XtextResource) resource).getResourceServiceProvider().getResourceValidator();
		List<Issue> issues = validator.validate(resource, CheckMode.ALL, CancelIndicator.NullImpl);
		List<Finding> findings = new ArrayList<>();
		for (Issue issue : issues) {
			String kind;
			String msg = issue.getMessage();
			if (issue.isSyntaxError()) {
				kind = "syntax";
			} else if (org.eclipse.xtext.diagnostics.Diagnostic.LINKING_DIAGNOSTIC.equals(issue.getCode())) {
				kind = "linking";
			} else {
				kind = classify(msg, issue.getCode());
			}
			int line = issue.getLineNumber() == null ? 0 : issue.getLineNumber();
			int col = issue.getColumn() == null ? 0 : issue.getColumn();
			findings.add(new Finding(issue.getSeverity().name(), kind, line, col, ConstraintCatalog.tagFor(msg), msg));
		}
		EObject root = resource.getContents().isEmpty() ? null : resource.getContents().get(0);
		return new Loaded(resource, root, findings);
	}

	private static String classify(String message, String code) {
		if (ConstraintCatalog.constraintIn(message) != null) {
			return "ocl";
		}
		if (message != null && (message.contains("must be set") || message.contains("must have at least")
				|| message.contains("may have at most") || message.contains("must have at most"))) {
			return "multiplicity";
		}
		if (code != null && code.startsWith("org.eclipse.emf")) {
			return "emf";
		}
		return "dsl-check";
	}

	// ------------------------------------------------------------------ XMI

	/** Load an XMI instance of the classroom metamodel and validate it with EMF (multiplicity + OCL). */
	public static Loaded loadXmi(Path file) throws IOException {
		injector(); // same registrations (EPackage, OCL delegate, DSL checks) as for DSL files
		ResourceSet rs = new ResourceSetImpl();
		rs.getPackageRegistry().put(ClassroomMetamodel.NS_URI, ClassroomMetamodel.ePackage());
		rs.getResourceFactoryRegistry().getExtensionToFactoryMap().put("*", new XMIResourceFactoryImpl());
		Resource resource = rs.createResource(URI.createFileURI(file.toAbsolutePath().normalize().toString()));
		try {
			resource.load(Collections.emptyMap());
		} catch (IOException e) {
			// EMF throws after loading if it recorded errors (e.g. a dangling reference); those are
			// reported below as findings. Anything else is a real I/O problem.
			if (resource.getErrors().isEmpty()) {
				throw e;
			}
		}
		List<Finding> findings = new ArrayList<>();
		for (Resource.Diagnostic d : resource.getErrors()) {
			findings.add(new Finding("ERROR", "xmi", d.getLine(), d.getColumn(), "", d.getMessage()));
		}
		EcoreUtil.resolveAll(resource);
		for (var entry : EcoreUtil.UnresolvedProxyCrossReferencer.find(resource).entrySet()) {
			for (var setting : entry.getValue()) {
				findings.add(new Finding("ERROR", "linking", 0, 0, "",
						"Unresolved reference '" + setting.getEStructuralFeature().getName() + "' of '"
								+ ModelLabels.label(setting.getEObject()) + "' -> "
								+ ((org.eclipse.emf.ecore.InternalEObject) entry.getKey()).eProxyURI()));
			}
		}
		EObject root = resource.getContents().isEmpty() ? null : resource.getContents().get(0);
		if (root != null) {
			Diagnostician diagnostician = new Diagnostician(EValidator.Registry.INSTANCE) {
				@Override
				public String getObjectLabel(EObject eObject) {
					return ModelLabels.label(eObject);
				}
			};
			BasicDiagnostic chain = diagnostician.createDefaultDiagnostic(root);
			diagnostician.validate(root, chain, diagnostician.createDefaultContext());
			collect(chain, findings);
		}
		return new Loaded(resource, root, findings);
	}

	private static void collect(Diagnostic d, List<Finding> out) {
		if (d.getChildren().isEmpty()) {
			if (d.getSeverity() == Diagnostic.ERROR || d.getSeverity() == Diagnostic.WARNING) {
				String sev = d.getSeverity() == Diagnostic.ERROR ? "ERROR" : "WARNING";
				out.add(new Finding(sev, classify(d.getMessage(), d.getSource()), 0, 0,
						ConstraintCatalog.tagFor(d.getMessage()), d.getMessage()));
			}
			return;
		}
		for (Diagnostic c : d.getChildren()) {
			collect(c, out);
		}
	}
}
