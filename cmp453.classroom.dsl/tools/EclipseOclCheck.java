import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

import org.eclipse.emf.common.util.BasicDiagnostic;
import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.EValidator;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.Diagnostician;
import org.eclipse.emf.ecore.xmi.impl.EcoreResourceFactoryImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.ocl.common.OCLConstants;
import org.eclipse.ocl.pivot.internal.delegate.OCLInvocationDelegateFactory;
import org.eclipse.ocl.pivot.internal.delegate.OCLSettingDelegateFactory;
import org.eclipse.ocl.pivot.internal.delegate.OCLValidationDelegateFactory;
import org.eclipse.ocl.pivot.model.OCLstdlib;
import org.eclipse.ocl.xtext.essentialocl.EssentialOCLStandaloneSetup;

/**
 * Validates XMI instances of the classroom metamodel with the real Eclipse OCL Pivot validation
 * delegate (the delegate URI declared in classroom.ecore), outside the Eclipse IDE.
 * Usage: java EclipseOclCheck <classroom.ecore> <model.xmi>...
 */
public class EclipseOclCheck {

	public static void main(String[] args) throws Exception {
		EssentialOCLStandaloneSetup.doSetup();
		OCLstdlib.install();
		String uri = OCLConstants.OCL_DELEGATE_URI_PIVOT;
		EOperation.Internal.InvocationDelegate.Factory.Registry.INSTANCE.put(uri, new OCLInvocationDelegateFactory.Global());
		EStructuralFeature.Internal.SettingDelegate.Factory.Registry.INSTANCE.put(uri, new OCLSettingDelegateFactory.Global());
		EValidator.ValidationDelegate.Registry.INSTANCE.put(uri, new OCLValidationDelegateFactory.Global());
		System.out.println("delegate " + uri + " -> " + EValidator.ValidationDelegate.Registry.INSTANCE.get(uri).getClass().getName());

		int exit = 0;
		for (int i = 1; i < args.length; i++) {
			ResourceSet rs = new ResourceSetImpl();
			rs.getResourceFactoryRegistry().getExtensionToFactoryMap().put("ecore", new EcoreResourceFactoryImpl());
			rs.getResourceFactoryRegistry().getExtensionToFactoryMap().put("*", new XMIResourceFactoryImpl());
			Resource ecore = rs.getResource(URI.createFileURI(new File(args[0]).getAbsolutePath()), true);
			EPackage pkg = (EPackage) ecore.getContents().get(0);
			rs.getPackageRegistry().put(pkg.getNsURI(), pkg);
			Resource model = rs.getResource(URI.createFileURI(new File(args[i]).getAbsolutePath()), true);
			EObject root = model.getContents().get(0);
			Diagnostician d = new Diagnostician();
			BasicDiagnostic chain = d.createDefaultDiagnostic(root);
			Map<Object, Object> ctx = d.createDefaultContext();
			d.validate(root, chain, ctx);
			List<String> lines = new ArrayList<>();
			collect(chain, lines);
			TreeSet<String> constraints = new TreeSet<>();
			for (String l : lines) {
				java.util.regex.Matcher m = java.util.regex.Pattern.compile("The '([A-Za-z0-9_]+)' constraint").matcher(l);
				if (m.find()) {
					constraints.add(m.group(1));
				}
			}
			System.out.println("== " + new File(args[i]).getName() + ": " + lines.size() + " error(s)");
			lines.forEach(l -> System.out.println("   " + l));
			System.out.println("   constraints: " + constraints);
			if (!lines.isEmpty()) {
				exit = 1;
			}
		}
		System.exit(exit);
	}

	private static void collect(Diagnostic d, List<String> out) {
		if (d.getChildren().isEmpty()) {
			if (d.getSeverity() >= Diagnostic.ERROR) {
				out.add(d.getMessage());
			}
			return;
		}
		for (Diagnostic c : d.getChildren()) {
			collect(c, out);
		}
	}
}
