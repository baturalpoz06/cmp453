@echo off
rem Smart Classroom Twin launcher (Windows). Build first: mvn -B clean verify
rem Usage: twin check examples\eng-101.twin
rem        twin simulate examples\eng-101.twin examples\eng-101.json
if not exist "%~dp0target\classroom-twin.jar" (
  echo target\classroom-twin.jar not found. Build first with: mvn -B clean verify
  exit /b 2
)
java -jar "%~dp0target\classroom-twin.jar" %*
