package edu.hacettepe.cmp453.group16.dsl.serializer;

import java.io.Writer;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.resource.SaveOptions;
import org.eclipse.xtext.serializer.ISerializer;
import org.eclipse.xtext.util.ReplaceRegion;

/**
 * Writing models back to DSL text is out of scope: Xtext's generated semantic sequencer needs
 * generated EMF Java classes, but this language works on the dynamic EPackage of the original
 * Ecore. Models are persisted as XMI instead (see {@code XmiExporter}). Any attempt to serialize
 * fails loudly instead of producing wrong text.
 */
public class NoTextSerializer implements ISerializer {

	private static UnsupportedOperationException unsupported() {
		return new UnsupportedOperationException(
				"Serialization to .twin text is not supported; export the model as XMI instead");
	}

	@Override
	public String serialize(EObject obj) {
		throw unsupported();
	}

	@Override
	public String serialize(EObject obj, SaveOptions options) {
		throw unsupported();
	}

	@Override
	public void serialize(EObject obj, Writer writer, SaveOptions options) {
		throw unsupported();
	}

	@Override
	public ReplaceRegion serializeReplacement(EObject obj, SaveOptions options) {
		throw unsupported();
	}
}
