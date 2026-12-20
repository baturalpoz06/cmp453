import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;
import static java.nio.charset.StandardCharsets.UTF_8;
import org.eclipse.emf.ecore.EClass;
import edu.hacettepe.cmp453.group16.dsl.metamodel.ClassroomMetamodel;
import edu.hacettepe.cmp453.group16.twin.Main;

/** Run from cmp453.classroom.dsl. All results come from the application or its loaded EPackage. */
class LiveDemo {
    static final String MODEL = "examples/eng-101.twin", EVENTS = "examples/eng-101.json";
    static final String INVALID = "../cmp453.classroom/examples/eng-101-invalid.xmi";
    static final Path GRAMMAR = Path.of("src/main/java/edu/hacettepe/cmp453/group16/dsl/ClassroomDsl.xtext");
    static final BufferedReader INPUT = new BufferedReader(new InputStreamReader(System.in));
    static boolean auto;
    static Path out;

    public static void main(String[] args) throws Exception {
        auto = Arrays.asList(args).contains("--auto");
        out = Files.createTempDirectory(Files.createDirectories(Path.of("out")), "demo-");
        System.out.println("\nCMP453   /   GROUP 16   /   SMART CLASSROOM TWIN      " + out);
        step(1, "Ecore and Xtext");
        var pkg = ClassroomMetamodel.register();
        System.out.println("Loaded classroom.ecore    " + pkg.getNsURI());
        for (String name : List.of("ClassroomModel", "Classroom", "AutomationRule", "Simulation")) {
            var cls = (EClass) pkg.getEClassifier(name);
            System.out.printf("  %-16s %s%n", name, cls.getEStructuralFeatures().stream()
                    .map(f -> f.getName() + (f.isMany() ? "[]" : "")).collect(Collectors.joining(", ")));
        }
        System.out.println("\nClassroomDsl.xtext   /   selected rules");
        Files.readAllLines(GRAMMAR).stream().filter(l -> l.contains("as cls") ||
                l.matches("(ClassroomModel|Classroom|AutomationRule|Simulation) returns .*"))
                .forEach(l -> System.out.println("  " + l));

        step(2, "ENG-101   /   model and rules");
        String model = Files.readString(Path.of(MODEL));
        model.lines().map(String::strip).filter(l -> !l.isBlank() && !l.startsWith("//") && !l.equals("}"))
                .forEach(l -> System.out.println((l.startsWith("rule ") ? "\n" : "") +
                        (l.startsWith("when ") || l.startsWith("then ") ? "    " : "  ") + l));

        step(3, "Validation   /   DSL to XMI");
        String xmi = out.resolve("eng-101.xmi").toString();
        System.out.print(run(0, "check", MODEL));
        System.out.print(run(0, "export", MODEL, xmi));
        System.out.print(run(0, "validate-xmi", xmi));
        Files.readAllLines(Path.of(xmi)).stream().filter(l -> l.contains("<classrooms ") ||
                l.contains("<equipment ")).limit(4).forEach(System.out::println);
        waitFor("Negative test   /   expect five errors");
        System.out.println("\nNegative test   /   Submission 1 invalid XMI");
        String errors = run(1, "validate-xmi", INVALID);
        System.out.print(errors);
        require(errors.lines().filter(l -> l.startsWith("ERROR")).count() == 5, "Expected five errors");
        for (String dc : List.of("03","08","09","10","15"))
            require(errors.contains("[ocl DC-" + dc + "]"), "Missing DC-" + dc);
        System.out.println("[PASS] The validator rejected all five intended violations.");

        step(4, "Live simulation   /   ENG-101   /   Monday");
        String baseline = simulate(MODEL, "baseline");
        baseline.lines().filter(l -> l.startsWith("Window:") || l.startsWith("Final state:") ||
                l.matches("MON .*  (EVENT|RULE|ACTION|NOTIFY|TIMER) +.*")).forEach(System.out::println);
        require(baseline.contains("09:30  ACTION    SetMode ENG-101.AC1 COOLING")
                && baseline.contains("10:00  NOTIFY") && baseline.contains("notifications=1")
                && baseline.contains("10:30  TIMER") && baseline.contains("10:40  ACTION    TurnOff ENG-101.L1")
                && baseline.contains("AC1 ACTIVE/COOLING"), "Unexpected baseline. Check the model and input.");

        step(5, "What if the cooling threshold is higher?");
        int threshold = 28;
        if (!auto) {
            System.out.print("Type 27 to test equality, or press Enter for 28 C: ");
            if ("27".equals(INPUT.readLine())) threshold = 27;
        }
        String changed = model.replace("temperature > 26", "temperature > " + threshold);
        require(!changed.equals(model), "The original 26 degree rule was not found.");
        String label = "threshold-" + threshold;
        Path variant = Files.writeString(out.resolve(label + ".twin"), changed);
        System.out.println("Same ENG-101 JSON. Only the DSL copy changes.");
        System.out.println("- " + condition(model) + "\n+ " + condition(changed));
        String second = simulate(variant.toString(), label);
        compare("ORIGINAL   /   26 C", baseline);
        compare("COPY       /   " + threshold + " C", second);
        require(!second.contains("SetMode ENG-101.AC1 COOLING") && second.contains("AC1 INACTIVE/OFF")
                && second.contains("10:00  NOTIFY") && second.contains("notifications=1")
                && second.contains("10:40  ACTION    TurnOff ENG-101.L1"), "Unexpected variant results");
        System.out.printf("%n[PASS] 27 > 26 is true. 27 > %d is false. Only cooling changed.%n", threshold);
        System.out.println("XMI, variant, both logs and JSON results: " + out.toAbsolutePath());
    }

    static void compare(String title, String log) {
        System.out.println("\n" + title);
        log.lines().filter(l -> l.contains("09:30  READING   ENG-101.TS1") || l.contains("  ACTION ")
                || l.contains("  NOTIFY ") || l.startsWith("Final state:")).forEach(System.out::println);
    }

    static String condition(String model) {
        return model.lines().filter(l -> l.contains("temperature >")).findFirst().orElseThrow().strip();
    }

    static String simulate(String model, String name) throws IOException {
        return run(0, "simulate", model, EVENTS, "--log", out.resolve(name + ".log").toString(),
                "--json", out.resolve(name + ".json").toString());
    }

    static String run(int expected, String... args) {
        System.out.println("> twin " + String.join(" ", args));
        var bytes = new ByteArrayOutputStream();
        int code = Main.run(args, new PrintStream(bytes, true, UTF_8));
        String result = bytes.toString(UTF_8);
        require(code == expected, "Exit " + code + " (expected " + expected + ")\n" + result);
        return result;
    }

    static void require(boolean ok, String message) {
        if (!ok) throw new IllegalStateException(message);
    }

    static void waitFor(String title) throws IOException {
        if (!auto) {
            System.out.print("\n[Enter] Next   /   " + title + "   [Q] Quit  ");
            String line = INPUT.readLine();
            if (line == null || line.strip().equalsIgnoreCase("q")) System.exit(0);
        }
    }

    static void step(int n, String title) throws IOException {
        if (n > 1) waitFor(title);
        System.out.println("\n" + "=".repeat(72) + "\n  " + n + " / 5    " + title + "\n" + "=".repeat(72));
    }
}
