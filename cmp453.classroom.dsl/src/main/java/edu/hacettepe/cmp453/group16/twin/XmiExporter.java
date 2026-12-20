package edu.hacettepe.cmp453.group16.twin;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceImpl;

import edu.hacettepe.cmp453.group16.dsl.metamodel.ClassroomMetamodel;

/**
 * Serialises the model produced by the DSL parser as a standard XMI instance of the original
 * metamodel (same format as the Submission 1 example models).
 */
public final class XmiExporter {

	private XmiExporter() {
	}

	/** Relative path to the original Ecore if it can be found above {@code out}, else null. */
	public static String findSchemaLocation(Path out) {
		Path dir = out.toAbsolutePath().normalize().getParent();
		for (Path d = dir; d != null; d = d.getParent()) {
			Path ecore = d.resolve("cmp453.classroom").resolve("model").resolve("classroom.ecore");
			if (Files.isRegularFile(ecore)) {
				return dir.relativize(ecore).toString().replace('\\', '/');
			}
		}
		return null;
	}

	public static String toXmi(EObject root, String schemaLocation) throws IOException {
		XMIResourceImpl resource = new XMIResourceImpl(URI.createURI("model.xmi"));
		EObject copy = EcoreUtil.copy(root);
		resource.getContents().add(copy);
		Map<Object, Object> options = new HashMap<>();
		options.put(XMLResource.OPTION_ENCODING, "UTF-8");
		options.put(XMLResource.OPTION_LINE_WIDTH, 120);
		ByteArrayOutputStream bytes = new ByteArrayOutputStream();
		resource.save(bytes, options);
		String xml = bytes.toString(StandardCharsets.UTF_8);
		if (schemaLocation != null) {
			if (!xml.contains("xmlns:xsi=")) {
				xml = xml.replaceFirst(" xmi:version=\"2.0\"",
						" xmi:version=\"2.0\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"");
			}
			xml = xml.replaceFirst(" xmi:version=\"2.0\"", " xmi:version=\"2.0\" xsi:schemaLocation=\""
					+ ClassroomMetamodel.NS_URI + " " + schemaLocation + "\"");
		}
		return xml;
	}

	public static void export(EObject root, Path out, String schemaLocation) throws IOException {
		Path parent = out.toAbsolutePath().getParent();
		if (parent != null) {
			Files.createDirectories(parent);
		}
		Files.writeString(out, toXmi(root, schemaLocation), StandardCharsets.UTF_8);
	}
}
