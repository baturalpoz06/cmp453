package edu.hacettepe.cmp453.group16;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

import edu.hacettepe.cmp453.group16.dsl.validation.ConstraintCatalog;
import edu.hacettepe.cmp453.group16.twin.ModelLoader;
import edu.hacettepe.cmp453.group16.twin.ModelLoader.Finding;
import edu.hacettepe.cmp453.group16.twin.ModelLoader.Loaded;
import edu.hacettepe.cmp453.group16.twin.sim.Scenario;
import edu.hacettepe.cmp453.group16.twin.sim.SimulationResult;
import edu.hacettepe.cmp453.group16.twin.sim.SimulationResult.LogEntry;
import edu.hacettepe.cmp453.group16.twin.sim.Simulator;

/** Shared helpers. Tests run with the project directory as working directory (see pom.xml). */
public final class TestSupport {

	public static final Path EXAMPLES = Path.of("examples");
	public static final Path SUBMISSION1_EXAMPLES = Path.of("..", "cmp453.classroom", "examples");

	private TestSupport() {
	}

	public static Loaded load(String exampleFile) throws IOException {
		return ModelLoader.loadDsl(EXAMPLES.resolve(exampleFile));
	}

	public static Loaded parse(String text) {
		return ModelLoader.parseText(text);
	}

	/**
	 * A small valid model with one classroom R1 (capacity 50). {@code roomBody} is inserted into
	 * the classroom block and {@code rest} after it (before the simulation).
	 */
	public static String model(String roomBody, String rest) {
		return """
				notification service
				classroom R1 "Room One" {
					capacity 50
					floor 1
					light L1
					projector P1
					hvac AC1
					occupancy sensor OS every 5 min
					temperature sensor TS every 5 min
					illuminance sensor IS every 5 min
				%s
				}
				course C1 "Course One" students 40
				%s
				simulate R1 from Monday 08:00 for 2 hours every 5 min
				""".formatted(roomBody, rest);
	}

	/** Names of the OCL constraints reported as violated. */
	public static Set<String> violated(Loaded loaded) {
		return loaded.errors().stream().map(f -> ConstraintCatalog.constraintIn(f.message()))
				.filter(n -> n != null).collect(Collectors.toCollection(TreeSet::new));
	}

	public static List<Finding> errors(Loaded loaded, String kind) {
		return loaded.errors().stream().filter(f -> f.kind().equals(kind)).toList();
	}

	public static String describe(Loaded loaded) {
		return loaded.findings().stream().map(f -> f.format("model")).collect(Collectors.joining("\n"));
	}

	public static SimulationResult simulate(Loaded loaded, String scenarioJson) {
		return simulate(loaded, scenarioJson, null);
	}

	public static SimulationResult simulate(Loaded loaded, String scenarioJson, String room) {
		if (loaded.hasErrors()) {
			throw new AssertionError("model is invalid:\n" + describe(loaded));
		}
		return new Simulator(loaded.root(), Scenario.parse(scenarioJson), room).run();
	}

	/** Log entries of a type at a clock time such as "MON 09:30" whose text contains {@code text}. */
	public static List<LogEntry> at(SimulationResult r, String type, String clock, String text) {
		return r.entries(type).stream().filter(e -> e.clock().equals(clock) && e.text().contains(text)).toList();
	}

	public static List<LogEntry> containing(SimulationResult r, String type, String text) {
		return r.entries(type).stream().filter(e -> e.text().contains(text)).toList();
	}
}
