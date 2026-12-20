@echo off
setlocal EnableExtensions DisableDelayedExpansion
pushd "%~dp0cmp453.classroom.dsl" || exit /b 2
set "rc=1"
set "mode="
if /i "%~1"=="--auto" set "mode=--auto"
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\javac.exe" set "PATH=%JAVA_HOME%\bin;%PATH%"
where javac.exe >nul 2>&1 || goto :needjdk
java --source 21 -version >nul 2>&1 || goto :needjdk
if /i "%~1"=="--rebuild" goto :build
if exist "target\classroom-twin.jar" if exist "target\lib\*.jar" goto :run

:build
echo [SETUP] Building the project and running the tests. First run needs internet.
if not exist out mkdir out
for %%I in (mvn.cmd) do set "mvn=%%~$PATH:I"
if defined mvn goto :verify
set "mvn=out\apache-maven-3.9.11\bin\mvn.cmd"
if exist "%mvn%" goto :verify
echo [SETUP] Downloading Apache Maven 3.9.11 from Maven Central into out ...
powershell.exe -NoProfile -NonInteractive -Command "$ErrorActionPreference='Stop'; $zip='out\apache-maven-3.9.11-bin.zip'; Invoke-WebRequest -UseBasicParsing -Uri 'https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.11/apache-maven-3.9.11-bin.zip' -OutFile $zip -TimeoutSec 120; $hash=[BitConverter]::ToString([System.Security.Cryptography.SHA512]::Create().ComputeHash([IO.File]::ReadAllBytes($zip))).Replace('-',''); if ($hash -ne '03E2D65D4483A3396980629F260E25CAC0D8B6F7F2791E4DC20BC83F9514DB8D0F05B0479E699A5F34679250C49C8E52E961262DED468A20DE0BE254D8207076') {throw 'Maven checksum mismatch'}"
if errorlevel 1 goto :failed

pushd out || goto :failed
jar xf apache-maven-3.9.11-bin.zip
if errorlevel 1 (
  popd
  goto :failed
)
popd

:verify
echo [SETUP] Full build log in cmp453.classroom.dsl\out\demo-build.txt
call "%mvn%" -B -ntp clean verify > "out\demo-build.txt" 2>&1
if errorlevel 1 (
  powershell.exe -NoProfile -Command "Get-Content -LiteralPath 'out\demo-build.txt' -Tail 20"
  goto :failed
)
findstr /C:"BUILD SUCCESS" "out\demo-build.txt"

:run
java -cp "target\classroom-twin.jar;target\lib\*" "..\demo\LiveDemo.java" %mode%
if errorlevel 1 goto :failed
set "rc=0"
goto :end

:needjdk
echo [STOP] Install JDK 21 or newer. Check JAVA_HOME, java -version and javac -version.
goto :end
:failed
echo [STOP] See the error above and demo\GUIDE.md. To rebuild run DEMO.cmd --rebuild.
:end
popd
if not defined mode set /p "finish=Press Enter to close..."
exit /b %rc%
