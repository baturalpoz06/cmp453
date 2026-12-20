package edu.hacettepe.cmp453.group16;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import edu.hacettepe.cmp453.group16.twin.Main;

/** Command line behaviour and exit codes (0 ok, 1 invalid, 2 usage / I/O). */
class CliTest {

	@TempDir
	Path tmp;

	private final ByteArrayOutputStream bytes = new ByteArrayOutputStream();

	private int run(String... args) {
		bytes.reset();
		return Main.run(args, new PrintStream(bytes, true, StandardCharsets.UTF_8));
	}

	private String out() {
		return bytes.toString(StandardCharsets.UTF_8);
	}

	@Test
	void exitCodes() {
		assertEquals(0, run("check", "examples/eng-101.twin"));
		assertTrue(out().contains("eng-101.twin: VALID (0 error(s), 0 warning(s))"), out());
		assertEquals(1, run("check", "examples/invalid/eng-101-ocl.twin"));
		assertTrue(out().contains("INVALID (20 error(s)"), out());
		assertEquals(2, run());
		assertEquals(2, run("frobnicate"));
		assertEquals(2, run("check", "examples/does-not-exist.twin"));
		assertEquals(2, run("simulate", "examples/eng-101.twin"));
	}

	@Test
	void simulationIsRefusedForAnInvalidModel() {
		assertEquals(1, run("simulate", "examples/invalid/eng-101-ocl.twin", "examples/eng-101.json"));
		assertTrue(out().contains("Simulation refused"), out());
	}

	@Test
	void simulateWritesTextLogAndJson() throws Exception {
		Path log = tmp.resolve("run.log");
		Path json = tmp.resolve("run.json");
		assertEquals(0, run("simulate", "examples/eng-101.twin", "examples/eng-101.json", "--log", log.toString(),
				"--json", json.toString()));
		String text = Files.readString(log, StandardCharsets.UTF_8);
		assertTrue(text.contains("MON 10:40  ACTION    TurnOff ENG-101.L1 (rule 'Automatic Lighting Control')"), text);
		JsonObject root = JsonParser.parseString(Files.readString(json, StandardCharsets.UTF_8)).getAsJsonObject();
		assertEquals(3, root.getAsJsonObject("summary").get("rulesTriggered").getAsInt());
	}

	@Test
	void exportAndValidateXmi() {
		Path xmi = tmp.resolve("eng-101.xmi");
		assertEquals(0, run("export", "examples/eng-101.twin", xmi.toString()));
		assertEquals(0, run("validate-xmi", xmi.toString()));
		assertTrue(out().contains("eng-101.xmi: VALID"), out());
		assertEquals(1, run("export", "examples/invalid/eng-101-links.twin", tmp.resolve("x.xmi").toString()));
		assertTrue(out().contains("Not exported"), out());
	}

	@Test
	void unknownRoomOverride() {
		assertEquals(1, run("simulate", "examples/campus.twin", "examples/campus-lab.json", "--room", "NOPE"));
	}
}
