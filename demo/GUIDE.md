# Smart Classroom Twin | Live demo

CMP453 Software Development · Group 16 · Approximately six minutes

**Before class**, [download the project ZIP](https://github.com/baturalpoz06/cmp453/raw/refs/heads/main/cmp453-group16-submission2.zip) and extract the entire archive into a writable folder. On Windows, double-click **DEMO.cmd** in the project root. Maximize the terminal and rehearse on the presentation computer while you have internet access.

- Install JDK 21 or later. Check both `java -version` and `javac -version` in PowerShell.
- On a fresh extraction, the launcher builds the application and runs the tests. If Maven is missing from PATH, it downloads Apache Maven 3.9.11 from Maven Central, verifies its SHA-512 checksum and extracts it under `cmp453.classroom.dsl/out`. It leaves system settings unchanged.
- Keep the extracted folder on the presentation computer. Subsequent runs reuse the compiled application and its dependencies. Moving only the ZIP to another computer requires a fresh build.
- Press **Enter** at each transition. Type **Q** and press Enter at a transition to stop. At the final question, press Enter to use 28 °C or type **27** to test equality.
- For an unattended rehearsal, run `.\DEMO.cmd --auto` in PowerShell from the project root. Expect two **[PASS]** messages. After changing the Java code, Ecore model or grammar, run `.\DEMO.cmd --rebuild`.

## Six-minute walkthrough

The timings and spoken lines are suggestions. The launcher reads the model and runs the application live.

### 1 · Ecore and Xtext · 0:00–0:50

Point to the collections in `ClassroomModel` and the `conditions[]` and `actions[]` features of `AutomationRule`. Compare the Ecore namespace URI with the Xtext import. Highlight `Classroom returns cls::Classroom`.

> We defined the classroom concepts in Ecore. Our Xtext grammar imports that same metamodel. Each classroom we write becomes an instance of the Classroom class.

To show the diagram, open `cmp453.classroom/model/classroom.aird` in Eclipse before the demo. Expand **Design → Entities in a Class Diagram** and open **classroom**.

### 2 · The ENG-101 model · 0:50–1:40

Show the capacity of 120, three sensors, three rules and five-minute simulation steps in [eng-101.twin](../cmp453.classroom.dsl/examples/eng-101.twin). The [JSON scenario](../cmp453.classroom.dsl/examples/eng-101.json) supplies the initial state and events. The light starts on and the air conditioner starts off.

> The DSL defines the room and its rules. The JSON file supplies the events. We simulate two hours in five-minute steps.

### 3 · Model validation · 1:40–2:50

First, show how `check` validates the DSL model, `export` writes XMI and `validate-xmi` reads the exported model back. Point out `VALID` and `capacity="120"`.

Press **Enter** to check the deliberately invalid [Submission 1 XMI](../cmp453.classroom/examples/eng-101-invalid.xmi). Expect five violations. Highlight DC-08, where the class starts at 11:00 and ends at 10:50. The others cover duplicate equipment identifiers (DC-03), overlapping courses (DC-09), enrollment above capacity (DC-10) and invalid simulation parameters (DC-15). The first **[PASS]** confirms that the validator caught all five.

> The valid model also passes after export. Now the validator catches five violations. For example, this class ends before it starts.

The live check uses the project’s CLI validator. See the [independent Eclipse OCL results](../cmp453.classroom.dsl/evidence/eclipse-ocl-check.txt) for comparison. The invalid Submission 2 DSL example with 20 errors is a separate test.

### 4 · Live simulation · 2:50–4:30

| Time | Point to | What happened |
|---|---|---|
| 09:00 | `EVENT` | 95 people enter the room. |
| 09:30 | `SetMode ENG-101.AC1 COOLING` | The room is occupied and 27 °C exceeds the 26 °C threshold. |
| 10:00 | `NOTIFY` | Occupancy reaches 110, above the warning threshold of 108 (90% of 120) and still below capacity. |
| 10:30 | `TIMER` | Everyone leaves. The light stays on while the timer runs. |
| 10:40 | `TurnOff ENG-101.L1` | The room has been empty for ten consecutive minutes. |

> Cooling starts at nine thirty. At ten, we get one warning because occupancy exceeds ninety percent of capacity. The light turns off only after ten empty minutes.

**If asked about 11:00**, explain that the model has no rule to turn off cooling when the room empties. The simulator also has no physical model for how cooling changes the temperature.

### 5 · Change one rule · 4:30–6:00

Ask the audience, “What happens if we raise the threshold to 28 degrees?” Press **Enter** at the threshold prompt. The launcher changes only `temperature > 26` to `temperature > 28` in a copy of the model and reruns it with the same JSON input.

Compare the two runs. TS1 reads 27 °C in both. The original ends with `AC1 ACTIVE/COOLING` and the copy ends with `AC1 INACTIVE/OFF`. The warning and light switch-off times stay the same. The second **[PASS]** confirms the comparison.

> The sensor data stayed the same. We changed one rule, and only the cooling action disappeared.

For a boundary test, repeat the demo and enter **27** at the final prompt. The rule uses strict inequality, so equality does not trigger cooling. This comparison is an additional experiment by Group 16.

## If the instructor asks for another scenario

Open PowerShell in the project root. Show heating and lighting in room B-204 with the following commands.

```powershell
cd .\cmp453.classroom.dsl
.\twin.cmd check examples\campus.twin
.\twin.cmd simulate examples\campus.twin examples\campus-b204.json --log out\b204.log
Select-String -Path out\b204.log -Pattern 'ACTION |NOTIFY '
```

To demonstrate DC-11, stay in the same directory and show the rejected occupancy reading of 130 at 09:20.

```powershell
.\twin.cmd simulate examples\eng-101.twin examples\eng-101-dc11.json --log out\dc11.log
Select-String -Path out\dc11.log -Pattern 'VIOLATION DC-11' | Select-Object -First 1
```

For new sensor data, check the [JSON format](../cmp453.classroom.dsl/README.md#scenario-format) and room identifier. Save a compatible ENG-101 scenario as `out\new.json` and run `.\twin.cmd simulate examples\eng-101.twin out\new.json`. If the room or rules change, choose the corresponding `.twin` file and run `check` first.

## Outputs and troubleshooting

- Each run creates its own `cmp453.classroom.dsl/out/demo-…` folder with the exported XMI, modified DSL copy, both logs and JSON results.
- If you see **[STOP]**, read the preceding error. For build failures, inspect `cmp453.classroom.dsl/out/demo-build.txt`. Check the internet connection and keep both project folders side by side.
- Newer JDKs may print a Guice warning about `sun.misc.Unsafe`. Check the validation results and both **[PASS]** messages to confirm the run.
- If the live run fails, show the [saved ENG-101 log](../cmp453.classroom.dsl/evidence/eng-101.log) and explain that it comes from a previous run.

**References** — *Smart Classroom Twin – Project Requirements*, printed pp. 2–3, especially §7, Final Demonstration. *Domain Analysis Specification*, §9. See also the [Group 16 technical report](../submission2-docs/report.pdf).
