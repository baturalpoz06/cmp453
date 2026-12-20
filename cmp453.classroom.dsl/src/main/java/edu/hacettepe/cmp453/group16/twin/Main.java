package edu.hacettepe.cmp453.group16.twin;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import edu.hacettepe.cmp453.group16.twin.ModelLoader.Finding;
import edu.hacettepe.cmp453.group16.twin.ModelLoader.Loaded;
import edu.hacettepe.cmp453.group16.twin.sim.Scenario;
import edu.hacettepe.cmp453.group16.twin.sim.SimulationResult;
import edu.hacettepe.cmp453.group16.twin.sim.Simulator;

/**
 * Command line entry point of the Smart Classroom Twin.
 *
 * <pre>
 * check     &lt;model.twin&gt;                       parse + link + validate (syntax, linking, multiplicity, OCL)
 * export    &lt;model.twin&gt; &lt;out.xmi&gt;             validate, then write a conforming XMI model
 * validate-xmi &lt;model.xmi&gt;                     validate an XMI model with EMF + OCL invariants
 * simulate  &lt;model.twin&gt; &lt;scenario.json&gt; [--room ID] [--log out.log] [--json out.json]
 * </pre>
 *
 * Exit codes: 0 ok, 1 model/scenario invalid, 2 usage or I/O error.
 */
public final class Main {

	private Main() {
	}

	public static void main(String[] args) {
		PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
		int code = run(args, out);
		out.flush();
		System.exit(code);
	}

	public static int run(String[] args, PrintStream out) {
		if (args.length == 0) {
			usage(out);
			return 2;
		}
		try {
			switch (args[0]) {
			case "check":
				return args.length == 2 ? check(Path.of(args[1]), out) : usage(out);
			case "export":
				return args.length == 3 ? export(Path.of(args[1]), Path.of(args[2]), out) : usage(out);
			case "validate-xmi":
				return args.length == 2 ? validateXmi(Path.of(args[1]), out) : usage(out);
			case "simulate":
				return simulate(args, out);
			case "help":
			case "--help":
			case "-h":
				usage(out);
				return 0;
			default:
				out.println("Unknown command: " + args[0]);
				return usage(out);
			}
		} catch (IOException e) {
			out.println("I/O error: " + e.getMessage());
			return 2;
		}
	}

	private static int usage(PrintStream out) {
		out.println("Smart Classroom Twin (CMP453 Group 16)");
		out.println("usage:");
		out.println("  check        <model.twin>");
		out.println("  export       <model.twin> <out.xmi>");
		out.println("  validate-xmi <model.xmi>");
		out.println("  simulate     <model.twin> <scenario.json> [--room ID] [--log out.log] [--json out.json]");
		return 2;
	}

	private static Loaded loadAndReport(Path file, PrintStream out) throws IOException {
		if (!Files.isRegularFile(file)) {
			throw new IOException("file not found: " + file);
		}
		Loaded loaded = ModelLoader.loadDsl(file);
		report(file.getFileName().toString(), loaded, out);
		return loaded;
	}

	private static void report(String name, Loaded loaded, PrintStream out) {
		long errors = loaded.findings().stream().filter(Finding::isError).count();
		long warnings = loaded.findings().size() - errors;
		for (Finding f : loaded.findings()) {
			out.println(f.format(name));
		}
		out.println(name + ": " + (errors == 0 ? "VALID" : "INVALID") + " (" + errors + " error(s), " + warnings
				+ " warning(s))");
	}

	private static int check(Path file, PrintStream out) throws IOException {
		return loadAndReport(file, out).hasErrors() ? 1 : 0;
	}

	private static int export(Path file, Path xmi, PrintStream out) throws IOException {
		Loaded loaded = loadAndReport(file, out);
		boolean structural = loaded.findings().stream()
				.anyMatch(f -> f.isError() && (f.kind().equals("syntax") || f.kind().equals("linking")));
		if (structural || loaded.root() == null) {
			out.println("Not exported: syntax/linking errors.");
			return 1;
		}
		String schema = XmiExporter.findSchemaLocation(xmi);
		XmiExporter.export(loaded.root(), xmi, schema);
		out.println("Exported " + xmi.getFileName() + (schema == null ? "" : " (schemaLocation " + schema + ")")
				+ (loaded.hasErrors() ? " - NOTE: the model violates constraints listed above" : ""));
		return loaded.hasErrors() ? 1 : 0;
	}

	private static int validateXmi(Path file, PrintStream out) throws IOException {
		if (!Files.isRegularFile(file)) {
			throw new IOException("file not found: " + file);
		}
		Loaded loaded = ModelLoader.loadXmi(file);
		report(file.getFileName().toString(), loaded, out);
		return loaded.hasErrors() ? 1 : 0;
	}

	private static int simulate(String[] args, PrintStream out) throws IOException {
		List<String> positional = new ArrayList<>();
		String room = null;
		Path logFile = null;
		Path jsonFile = null;
		for (int i = 1; i < args.length; i++) {
			switch (args[i]) {
			case "--room" -> room = ++i < args.length ? args[i] : null;
			case "--log" -> logFile = ++i < args.length ? Path.of(args[i]) : null;
			case "--json" -> jsonFile = ++i < args.length ? Path.of(args[i]) : null;
			default -> positional.add(args[i]);
			}
		}
		if (positional.size() != 2) {
			return usage(out);
		}
		Path model = Path.of(positional.get(0));
		Path scenarioFile = Path.of(positional.get(1));
		Loaded loaded = loadAndReport(model, out);
		if (loaded.hasErrors()) {
			out.println("Simulation refused: the model is invalid.");
			return 1;
		}
		if (!Files.isRegularFile(scenarioFile)) {
			throw new IOException("file not found: " + scenarioFile);
		}
		Scenario scenario;
		try {
			scenario = Scenario.parse(Files.readString(scenarioFile, StandardCharsets.UTF_8));
		} catch (Scenario.ScenarioException e) {
			out.println("Invalid scenario " + scenarioFile.getFileName() + ": " + e.getMessage());
			return 1;
		}
		SimulationResult result;
		try {
			result = new Simulator(loaded.root(), scenario, room).run();
		} catch (Scenario.ScenarioException e) {
			out.println("Invalid scenario " + scenarioFile.getFileName() + ": " + e.getMessage());
			return 1;
		}
		String text = result.textLog();
		out.print(text);
		if (logFile != null) {
			writeFile(logFile, text);
			out.println("Event log written to " + logFile);
		}
		if (jsonFile != null) {
			writeFile(jsonFile, result.toJson(model.getFileName().toString(), scenarioFile.getFileName().toString()));
			out.println("JSON result written to " + jsonFile);
		}
		return 0;
	}

	private static void writeFile(Path file, String content) throws IOException {
		Path parent = file.toAbsolutePath().getParent();
		if (parent != null) {
			Files.createDirectories(parent);
		}
		Files.writeString(file, content, StandardCharsets.UTF_8);
	}
}
