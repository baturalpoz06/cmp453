package edu.hacettepe.cmp453.group16.twin.sim;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.GsonBuilder;

/** Event log and final digital state of one simulation run. */
public final class SimulationResult {

	/** One log line. {@code minute} is absolute: day * 1440 + minute of day (Monday = day 0). */
	public record LogEntry(int minute, String type, String text, Map<String, Object> data) {

		public String clock() {
			return Simulator.clock(minute);
		}

		public String format() {
			return String.format("%s  %-9s %s", clock(), type, text);
		}
	}

	private final List<String> header = new ArrayList<>();
	private final List<LogEntry> entries = new ArrayList<>();
	private final Map<String, Object> summary = new LinkedHashMap<>();
	private final Map<String, Object> finalState = new LinkedHashMap<>();
	private final Map<String, Object> simulation = new LinkedHashMap<>();

	void header(String line) {
		header.add(line);
	}

	void add(int minute, String type, String text, Map<String, Object> data) {
		entries.add(new LogEntry(minute, type, text, data == null ? Map.of() : data));
	}

	Map<String, Object> summaryMap() {
		return summary;
	}

	Map<String, Object> finalStateMap() {
		return finalState;
	}

	Map<String, Object> simulationMap() {
		return simulation;
	}

	public List<LogEntry> entries() {
		return Collections.unmodifiableList(entries);
	}

	public List<LogEntry> entries(String type) {
		return entries.stream().filter(e -> e.type().equals(type)).toList();
	}

	public Map<String, Object> summary() {
		return Collections.unmodifiableMap(summary);
	}

	public Map<String, Object> finalState() {
		return Collections.unmodifiableMap(finalState);
	}

	public String textLog() {
		StringBuilder sb = new StringBuilder();
		for (String h : header) {
			sb.append(h).append('\n');
		}
		sb.append("-".repeat(78)).append('\n');
		for (LogEntry e : entries) {
			sb.append(e.format()).append('\n');
		}
		sb.append("-".repeat(78)).append('\n');
		sb.append("Summary: ");
		List<String> parts = new ArrayList<>();
		summary.forEach((k, v) -> parts.add(k + "=" + v));
		sb.append(String.join(", ", parts)).append('\n');
		sb.append("Final state: ").append(finalState.get("text")).append('\n');
		return sb.toString();
	}

	public String toJson(String modelName, String scenarioName) {
		Map<String, Object> root = new LinkedHashMap<>();
		root.put("model", modelName);
		root.put("scenario", scenarioName);
		root.put("simulation", simulation);
		List<Map<String, Object>> log = new ArrayList<>();
		for (LogEntry e : entries) {
			Map<String, Object> m = new LinkedHashMap<>();
			m.put("time", e.clock());
			m.put("minute", e.minute());
			m.put("type", e.type());
			m.put("text", e.text());
			if (!e.data().isEmpty()) {
				m.put("data", e.data());
			}
			log.add(m);
		}
		root.put("log", log);
		root.put("summary", summary);
		Map<String, Object> fs = new LinkedHashMap<>(finalState);
		fs.remove("text");
		root.put("finalState", fs);
		return new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().serializeNulls().create().toJson(root)
				+ "\n";
	}
}
