package edu.hacettepe.cmp453.group16.dsl.metamodel;

import java.net.URL;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EClassifier;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.EcoreResourceFactoryImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import edu.hacettepe.cmp453.group16.dsl.ocl.OclValidationDelegate;

/**
 * Registers the ORIGINAL Submission 1 metamodel ({@code cmp453.classroom/model/classroom.ecore}) as a
 * dynamic EPackage under its nsURI. The Maven build packages that file unchanged as
 * {@code model/classroom.ecore}; no Java model code and no second metamodel exist.
 */
public final class ClassroomMetamodel {

	public static final String NS_URI = "http://www.hacettepe.edu.tr/cmp453/group16/classroom";
	public static final String ECORE_RESOURCE = "model/classroom.ecore";

	private static EPackage ePackage;

	private ClassroomMetamodel() {
	}

	/** Loads (once) and registers the Ecore package; also registers the OCL validation delegate. */
	public static synchronized EPackage register() {
		if (ePackage == null) {
			EcorePackage.eINSTANCE.eClass();
			Resource.Factory.Registry.INSTANCE.getExtensionToFactoryMap().putIfAbsent("ecore",
					new EcoreResourceFactoryImpl());
			Resource.Factory.Registry.INSTANCE.getExtensionToFactoryMap().putIfAbsent("xmi",
					new XMIResourceFactoryImpl());
			Object registered = EPackage.Registry.INSTANCE.get(NS_URI);
			if (registered instanceof EPackage p) {
				ePackage = p;
			} else {
				URL url = ClassroomMetamodel.class.getClassLoader().getResource(ECORE_RESOURCE);
				if (url == null) {
					throw new IllegalStateException("Metamodel " + ECORE_RESOURCE + " is not on the classpath");
				}
				ResourceSet rs = new ResourceSetImpl();
				rs.getResourceFactoryRegistry().getExtensionToFactoryMap().put("ecore", new EcoreResourceFactoryImpl());
				Resource resource = rs.getResource(URI.createURI(url.toString()), true);
				EPackage loaded = (EPackage) resource.getContents().get(0);
				if (!NS_URI.equals(loaded.getNsURI())) {
					throw new IllegalStateException("Unexpected nsURI " + loaded.getNsURI());
				}
				EPackage.Registry.INSTANCE.put(NS_URI, loaded);
				ePackage = loaded;
			}
			OclValidationDelegate.registerIfAbsent();
		}
		return ePackage;
	}

	public static EPackage ePackage() {
		return register();
	}

	public static EClass eClass(String name) {
		EClassifier c = register().getEClassifier(name);
		if (!(c instanceof EClass ec)) {
			throw new IllegalArgumentException("No EClass " + name);
		}
		return ec;
	}

	public static EEnum eEnum(String name) {
		EClassifier c = register().getEClassifier(name);
		if (!(c instanceof EEnum ee)) {
			throw new IllegalArgumentException("No EEnum " + name);
		}
		return ee;
	}
}
