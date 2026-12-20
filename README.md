# CMP453 Smart Classroom Twin — Group 16

Course project for CMP453 Software Development.

- [Submission 1 project ZIP](cmp453-group16-submission1.zip)
- [Eclipse project](cmp453.classroom)
- [Submission 1 metamodel and traceability](cmp453.classroom/docs/metamodel.md)

## Submission 2: DSL implementation and digital twin prototype

- [Submission 2 project ZIP](https://github.com/baturalpoz06/cmp453/blob/main/cmp453-group16-submission2.zip)
- [Live demo guide (Turkish)](demo/REHBER.md) | Extract the ZIP and double-click [DEMO.cmd](DEMO.cmd) on Windows. Use JDK 21+ and an internet connection for the first build. Run `.\DEMO.cmd --auto` for a non-interactive rehearsal.
- [DSL and simulator project](cmp453.classroom.dsl) (Xtext grammar over the Submission 1 metamodel, validation, simulator)
- [How to build and run](cmp453.classroom.dsl/README.md)
- [Technical documentation](submission2-docs/technical.md) and [report (PDF)](submission2-docs/report.pdf)
- [ENG-101 model](cmp453.classroom.dsl/examples/eng-101.twin), [scenario](cmp453.classroom.dsl/examples/eng-101.json) and [event log](cmp453.classroom.dsl/evidence/eng-101.log)

Quick start (JDK 21+, Maven 3.9):

```
cd cmp453.classroom.dsl
mvn -B clean verify
java -jar target/classroom-twin.jar simulate examples/eng-101.twin examples/eng-101.json
```

The Submission 1 metamodel (`cmp453.classroom/model/classroom.ecore`) is unchanged. The Submission 1 ZIP
linked above is kept in the repository; it is not part of the Submission 2 package.
