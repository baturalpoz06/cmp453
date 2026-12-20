package edu.hacettepe.cmp453.group16;

import static edu.hacettepe.cmp453.group16.TestSupport.describe;
import static edu.hacettepe.cmp453.group16.TestSupport.load;
import static edu.hacettepe.cmp453.group16.TestSupport.violated;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import edu.hacettepe.cmp453.group16.dsl.metamodel.ClassroomMetamodel;
import edu.hacettepe.cmp453.group16.twin.ModelLoader;
import edu.hacettepe.cmp453.group16.twin.ModelLoader.Loaded;
import edu.hacettepe.cmp453.group16.twin.XmiExporter;

/** Metamodel-conforming model generation: DSL -> XMI, validated again as plain EMF. */
class XmiTest {

	@TempDir
	Path tmp;

	@Test
	void eng101ExportsToAValidXmiInstanceWithTheSameContent() throws Exception {
		Loaded dsl = load("eng-101.twin");
		Path xmi = tmp.resolve("eng-101.xmi");
		XmiExporter.export(dsl.root(), xmi, null);
		String text = Files.readString(xmi, StandardCharsets.UTF_8);
		assertTrue(text.contains("xmlns:classroom=\"" + ClassroomMetamodel.NS_URI + "\""));
		assertTrue(text.contains("identifier=\"ENG-101\""));

		Loaded back = ModelLoader.loadXmi(xmi);
		assertTrue(back.findings().isEmpty(), describe(back));
		EObject expected = dsl.root();
		assertTrue(EcoreUtil.equals(expected, back.root()), "XMI round trip keeps every attribute and reference");
	}

	@Test
	void invalidModelGivesTheSameViolationsAsDslAndAsXmi() throws Exception {
		Loaded dsl = load("invalid/eng-101-ocl.twin");
		Path xmi = tmp.resolve("broken.xmi");
		XmiExporter.export(dsl.root(), xmi, null);
		Loaded back = ModelLoader.loadXmi(xmi);
		assertEquals(violated(dsl), violated(back), describe(back));
		assertEquals(dsl.errors().size(), back.errors().size(), describe(back));
	}

	@Test
	void submission1ExampleModelsKeepTheirVerdict() throws Exception {
		Loaded valid = ModelLoader.loadXmi(TestSupport.SUBMISSION1_EXAMPLES.resolve("eng-101-valid.xmi"));
		assertFalse(valid.hasErrors(), describe(valid));
		Loaded invalid = ModelLoader.loadXmi(TestSupport.SUBMISSION1_EXAMPLES.resolve("eng-101-invalid.xmi"));
		assertTrue(invalid.hasErrors());
		assertFalse(violated(invalid).isEmpty(), describe(invalid));
	}

	@Test
	void danglingXmiReferenceIsReportedNotIgnored() throws Exception {
		Path xmi = tmp.resolve("dangling.xmi");
		XmiExporter.export(load("eng-101.twin").root(), xmi, null);
		String text = Files.readString(xmi, StandardCharsets.UTF_8);
		String broken = text.replaceFirst("course=\"[^\"]+\"", "course=\"//@courses.7\"");
		assertFalse(broken.equals(text), "fixture must contain a course reference");
		Files.writeString(xmi, broken, StandardCharsets.UTF_8);
		Loaded l = ModelLoader.loadXmi(xmi);
		assertTrue(l.hasErrors(), describe(l));
	}
}
