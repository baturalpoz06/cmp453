# Smart Classroom Twin metamodel

CMP453 � Group 16 � Submission 1

The Ecore package is `classroom`, with namespace `http://www.hacettepe.edu.tr/cmp453/group16/classroom`. The root of a model instance is `ClassroomModel`. Source references below use the page numbers and sections of *Smart Classroom Twin Domain Analysis Specification*, version 1.0.

## Domain traceability

| Domain source | Metamodel representation |
| --- | --- |
| Classroom, �3.1, p. 1 | `Classroom` stores `identifier`, `name`, `capacity` and `floor`. It owns its equipment, sensors and schedule entries. |
| Equipment, �3.2, pp. 1-2 | `Equipment` defines a room-scoped identifier and an optional initial state. Its concrete types are `Projector`, `Light` and `Hvac`. Only `Hvac` has an optional initial `HvacMode`. |
| Sensor, �3.3, p. 2 | `Sensor` stores an identifier, a `SensorType` and a positive measurement interval in minutes. The containing classroom owns the sensor. |
| Course and schedule, ��3.4-3.5, p. 2 | `Course` stores code, name and registered students. A `ScheduleEntry` stores weekday and time bounds and references one course. |
| Occupancy and environmental measurements, ��3.6-3.7, pp. 2-3 | The three measurement kinds are available through `SensorType` and `ComparisonCondition.measurement`. Current occupancy, temperature and illuminance are updated by the simulator from readings. |
| Automation rule, �3.8, p. 3 | `AutomationRule` names its classroom and owns ordered conditions and actions. `ComparisonCondition`, `AndCondition` and `TemporalCondition` represent comparisons, conjunction and continuous truth over elapsed minutes. |
| Action, �3.9, p. 3 | `TurnOn` and `TurnOff` target `Equipment`. `SetMode` targets `Hvac` and supplies a `HvacMode`. `Notify` references a `NotificationService` and carries a message. |
| Simulation, �3.10, p. 3 | `Simulation` references one classroom and stores start weekday, start minute, duration and time interval. The default interval is five minutes per �8. |
| ENG-101 configuration, �9, pp. 6-7 | `examples/eng-101-valid.xmi` describes the room, its courses and automation rules, and its simulation settings. |

## Relationships and design decisions

| Owner or source | Relationship | Target multiplicity |
| --- | --- | --- |
| `ClassroomModel` | Contains `classrooms`, `courses`, `rules`, `simulations`, `notificationService` | `1..*`, `0..*`, `0..*`, `0..*`, `0..1` respectively |
| `Classroom` | Contains `equipment`, `sensors`, `schedule` | `0..*` each |
| `ScheduleEntry` | References `course` | `1` |
| `AutomationRule` | References `classroom` and contains `conditions`, `actions` | `1`, `1..*`, `1..*` |
| `AndCondition` | Contains `operands` | `2..*` |
| `TemporalCondition` | Contains `condition` | `1` |
| `ComparisonCondition` | Contains `threshold` | `1` |
| `DeviceAction`, `SetMode`, `Notify` | Reference `target` of type `Equipment`, `Hvac`, `NotificationService` respectively | `1` each |
| `Simulation` | References `classroom` | `1` |

Every root-owned object has a required `model` back-reference. Equipment, sensors and schedule entries have a required `classroom` back-reference. Actions have a required `rule` back-reference. These are Ecore opposites of the corresponding containment references, so the containing object supplies the back-reference when the instance is loaded. Conditions and thresholds have a single owner through their containment features.

- **Courses are shared definitions.** Each room owns its schedule entries, and those entries reference the root's course definitions. Schedule conflict checks compare distinct courses on the same day. Times are integer minutes since midnight and intervals are half-open, so adjacent entries such as 09:00-10:00 and 10:00-11:00 can share an endpoint.
- **Equipment uses concrete types.** This makes `SetMode.target` statically refer to `Hvac` and gives HVAC its own `initialMode`. Optional initial fields can represent configured starting values. The required ENG-101 scenario supplies its initial runtime state through an input file as described in �9.
- **Conditions are composable.** The rule's top-level conditions are conjunctive. A temporal condition wraps one condition, which may itself be a conjunction. Absolute thresholds have a numeric value in the measurement's unit. A capacity fraction is dimensionless and compares occupancy against the assigned classroom's capacity at execution time.
- **References stay in scope.** Rules and simulations select a classroom in the same root. A schedule can only refer to a course defined in that root. Device targets belong to the selected classroom, and notification actions point to the root's notification service.
- **Execution state is separate from model configuration.** The simulator will own timestamped readings, current measurements, active device states, temporal timers and the event log. The specification's once-per-qualifying-period behavior belongs to rule execution in Submission 2.

### Ecore relationship overview

```mermaid
classDiagram
direction TB
ClassroomModel *-- "1..*" Classroom : classrooms
ClassroomModel *-- "0..*" Course : courses
ClassroomModel *-- "0..*" AutomationRule : rules
ClassroomModel *-- "0..*" Simulation : simulations
ClassroomModel *-- "0..1" NotificationService : notificationService
Classroom *-- "0..*" Equipment : equipment
Classroom *-- "0..*" Sensor : sensors
Classroom *-- "0..*" ScheduleEntry : schedule
ScheduleEntry --> "1" Course : course
AutomationRule --> "1" Classroom : classroom
Simulation --> "1" Classroom : classroom
```

```mermaid
classDiagram
direction TB
AutomationRule *-- "1..*" Condition : conditions
Condition <|-- ComparisonCondition
Condition <|-- AndCondition
Condition <|-- TemporalCondition
ComparisonCondition *-- "1" Threshold : threshold
AndCondition *-- "2..*" Condition : operands
TemporalCondition *-- "1" Condition : condition
Threshold <|-- AbsoluteThreshold
Threshold <|-- CapacityFractionThreshold
```

```mermaid
classDiagram
direction TB
AutomationRule *-- "1..*" Action : actions
Action <|-- DeviceAction
Action <|-- SetMode
Action <|-- Notify
DeviceAction <|-- TurnOn
DeviceAction <|-- TurnOff
DeviceAction --> "1" Equipment : target
Equipment <|-- Projector
Equipment <|-- Light
Equipment <|-- Hvac
SetMode --> "1" Hvac : target
Notify --> "1" NotificationService : target
```

## Constraint traceability

Domain constraints are from �5, p. 4. The named invariants are embedded in `model/classroom.ecore` with Eclipse OCL Pivot validation delegates.

| ID | Enforcement | Metamodel feature or OCL invariant |
| --- | --- | --- |
| DC-01 | Ecore and static OCL | Required `Classroom.identifier`, `DC01_UniqueClassroomIdentifiers` across `ClassroomModel.classrooms` and `DC01_NonemptyClassroomIdentifier`. |
| DC-02 | Ecore and static OCL | `EInt` capacity and `DC02_PositiveCapacity`. |
| DC-03 | Static OCL | `Classroom::DC03_UniqueEquipmentIdentifiers`. |
| DC-04 | Static OCL | `Classroom::DC04_UniqueSensorIdentifiers`. |
| DC-05 | Ecore | Required `Sensor.classroom`, opposite of `Classroom.sensors` containment. |
| DC-06 | Ecore | `Sensor.kind` uses the three literals of `SensorType`. |
| DC-07 | Ecore | Abstract `Equipment` has three concrete types in the package: `Projector`, `Light`, `Hvac`. |
| DC-08 | Static OCL | `ScheduleEntry::DC08_StartBeforeEnd`. |
| DC-09 | Static OCL | `Classroom::DC09_NoConflictingCourses`. |
| DC-10 | Static OCL | `Classroom::DC10_EnrollmentWithinCapacity`. |
| DC-11 | Simulation | Validate occupancy readings as integers in `0..Classroom.capacity` when ingesting simulated data in Submission 2. |
| DC-12 | Ecore | `AutomationRule.conditions` and `AutomationRule.actions` both have lower bound `1`. |
| DC-13 | Ecore and static OCL | Required and typed equipment targets. `DeviceAction::DC13_EquipmentInRuleClassroom` and `SetMode::DC13_HvacInRuleClassroom` enforce classroom ownership. |
| DC-14 | Ecore | `SetMode.target` is typed as `Hvac`. The selected mode comes from `HvacMode`. |
| DC-15 | Static OCL | `Simulation::DC15_PositiveSimulationParameters`. |

Additional configuration checks cover unique rule names, nonempty equipment and sensor identifiers, positive sensor intervals and temporal durations, day bounds, nonnegative enrollment, local model references, and occupancy-only capacity fractions in `0..1`.

## ENG-101 rule mapping

| Domain rule | Model instance in `eng-101-valid.xmi` |
| --- | --- |
| R-01, �7 p. 5 and �9 pp. 6-7 | Wrap occupancy `EQUAL 0` in `TemporalCondition(durationMinutes=10)` and target `L1` with `TurnOff`. |
| R-02, �7 p. 5 and �9 p. 6 | Combine occupancy `GREATER_THAN 0` and temperature `GREATER_THAN 26` with `AndCondition`. Target `AC1` with `SetMode(COOLING)`. |
| R-03, �7 p. 5 and �9 p. 7 | Compare occupancy with `CapacityFractionThreshold(fraction=0.9)` and target the notification service with `Notify`. |

The valid XMI uses a display name for ENG-101 and a notification message supplied by the project team. These textual values fill fields whose exact wording is open in the scenario.

## Example models and expected diagnostics

Open each `.xmi` in the **Sample Reflective Ecore Model Editor** and use **Validate** on its `ClassroomModel` root.

| Example | Expected outcome |
| --- | --- |
| `examples/eng-101-valid.xmi` | Successful validation. Includes ENG-101 with 120 seats, three devices, three sensors, the CENG301 Monday schedule, all three rules and a 120-minute simulation at five-minute intervals. |
| `examples/eng-101-invalid.xmi` | Five diagnostics. The model has duplicate equipment identifiers (`DC03`), an end before the start (`DC08`), overlapping Monday courses (`DC09`), 121 registered students in a 120-seat classroom (`DC10`), and zero simulation duration (`DC15`). |
