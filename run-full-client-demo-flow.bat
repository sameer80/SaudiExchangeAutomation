@echo off
setlocal EnableDelayedExpansion
title Saudi Exchange - Full Client Demo Flow
color 0A

set PROJECT_ROOT=F:\SaudiExchangeAutomation
set DEMO_HTML=%PROJECT_ROOT%\DemoWebPage\saudi-exchange-demo.html
set DEMO_URL=file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html
set JENKINS_URL=http://localhost:8080
set JENKINS_JOB=SaudiExchange-UAT-Demo-Smoke
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot
set MAVEN_HOME=%PROJECT_ROOT%\tools\apache-maven-3.9.9
set PATH=%JAVA_HOME%\bin;%MAVEN_HOME%\bin;%PATH%

cd /d %PROJECT_ROOT%

echo.
echo ============================================================
echo   SAUDI EXCHANGE - FULL CLIENT DEMO FLOW
echo   Story: Original PASS -^> You push change -^> Jenkins FAIL
echo         -^> Customer Comparison Report explains WHY
echo ============================================================
echo.
echo  Demo URL: %DEMO_URL%
echo  Jenkins : %JENKINS_URL%
echo.

REM ============================================================
REM  PHASE 1 - ORIGINAL HTML (ALL TESTS PASS)
REM ============================================================
echo ============================================================
echo  PHASE 1 of 3 - Run tests on ORIGINAL demo HTML (PASS)
echo ============================================================
echo.

echo [1a] Restoring original demo HTML from Git...
git checkout -- DemoWebPage\saudi-exchange-demo.html 2>nul
if errorlevel 1 (
    echo Warning: could not restore from git. Using current file.
) else (
    echo Original saudi-exchange-demo.html restored.
)
echo.

echo [1b] Starting Jenkins if not running...
powershell -Command "try { $r=Invoke-WebRequest -Uri '%JENKINS_URL%/login' -UseBasicParsing -TimeoutSec 5; if($r.StatusCode -eq 200){ exit 0 } else { exit 1 } } catch { exit 1 }"
if errorlevel 1 (
    echo Jenkins is not running. Starting Jenkins...
    start "Jenkins" /MIN cmd /c "%PROJECT_ROOT%\tools\jenkins\start-jenkins.bat"
    echo Waiting 35 seconds for Jenkins...
    timeout /t 35 /nobreak >nul
)

echo.
echo [1c] Running ORIGINAL demo tests locally (visible browser)...
echo       Same 11 test cases that Jenkins will run after your push.
echo.
cd /d %PROJECT_ROOT%\Automation_Framework\Source_Code
call mvn clean test -DsuiteXmlFile=../Config/testng-demo-smoke.xml -Denvironment=uat -Dheadless=false -DprojectRoot=%PROJECT_ROOT% -Ddemo.base.url=%DEMO_URL%
set PHASE1_RESULT=%ERRORLEVEL%
cd /d %PROJECT_ROOT%

echo.
if %PHASE1_RESULT% NEQ 0 (
    color 0C
    echo *** PHASE 1 FAILED on original HTML. Fix the page before client demo. ***
    echo Report: %PROJECT_ROOT%\Automation_Framework\Reports\
    pause
    exit /b 1
)

color 0A
echo ============================================================
echo  PHASE 1 COMPLETE - ALL TESTS PASSED (Original HTML)
echo ============================================================
echo  Show client: %PROJECT_ROOT%\Automation_Framework\Reports\
echo  (Open latest ExtentReport_*.html - all green)
echo ============================================================
echo.
start "" "%PROJECT_ROOT%\Automation_Framework\Reports"
timeout /t 3 /nobreak >nul
echo.

REM ============================================================
REM  PHASE 2 - YOU CHANGE HTML AND PUSH TO GIT
REM ============================================================
color 0E
echo ============================================================
echo  PHASE 2 of 3 - YOU change HTML and PUSH to Git
echo ============================================================
echo.
echo  TELL THE CUSTOMER:
echo  "When a developer changes the web page and pushes code,
echo   our CI pipeline runs the SAME tests automatically."
echo.
echo  YOUR ACTION NOW:
echo  1. Open: %DEMO_HTML%
echo  2. Break something (example: change id="searchButton" to id="searchButtonBroken")
echo  3. Save the file
echo  4. Run these commands (or use your IDE):
echo.
echo     cd %PROJECT_ROOT%
echo     git add DemoWebPage\saudi-exchange-demo.html
echo     git commit -m "Client demo: intentional HTML change"
echo     git push origin master
echo.
echo  5. Come back here and press Enter ONLY AFTER push is done.
echo.
echo ============================================================
set /p PHASE2_DONE=Press Enter after you have PUSHED the changed code...
color 0A
echo.

REM ============================================================
REM  PHASE 3 - JENKINS RUNS SAME TESTS + COMPARISON REPORT
REM ============================================================
echo ============================================================
echo  PHASE 3 of 3 - Jenkins runs SAME tests on CHANGED HTML
echo ============================================================
echo.

if not exist "%PROJECT_ROOT%\tools\jenkins\jenkins-cli.jar" (
    curl.exe -s -o "%PROJECT_ROOT%\tools\jenkins\jenkins-cli.jar" "%JENKINS_URL%/jnlpJars/jenkins-cli.jar"
)

echo [3a] Triggering Jenkins: %JENKINS_JOB% (visible browser)...
"%JAVA_HOME%\bin\java.exe" -jar "%PROJECT_ROOT%\tools\jenkins\jenkins-cli.jar" -s %JENKINS_URL%/ -auth admin:SaudiExchange@2026 -webSocket build -p ENVIRONMENT=UAT -p BROWSER=chrome -p HEADLESS=false -p SEND_EMAIL=false -p "DEMO_BASE_URL=%DEMO_URL%" %JENKINS_JOB%

echo.
echo [3b] Waiting for Jenkins build to finish (watch browser on screen)...
set BUILD_NUM=
set BUILDING=1
set WAIT_COUNT=0

:wait_loop
timeout /t 10 /nobreak >nul
set /a WAIT_COUNT+=1
for /f "delims=" %%i in ('curl.exe -s -u admin:SaudiExchange@2026 "%JENKINS_URL%/job/%JENKINS_JOB%/lastBuild/api/json?tree=number,building,result"') do set BUILD_JSON=%%i

echo !BUILD_JSON! | findstr /C:"\"building\":false" >nul
if errorlevel 1 (
    if !WAIT_COUNT! LSS 90 (
        echo   ... still running (!WAIT_COUNT!0s^)
        goto wait_loop
    )
    echo Timeout waiting for build. Open Jenkins manually.
    goto open_reports
)

for /f "tokens=2 delims=:," %%a in ('echo !BUILD_JSON! ^| findstr /C:"\"number\""') do set BUILD_NUM=%%a
set BUILD_NUM=!BUILD_NUM: =!

echo.
echo Build #!BUILD_NUM! finished.
echo !BUILD_JSON! | findstr /C:"\"result\":\"SUCCESS\"" >nul
if not errorlevel 1 (
    color 0E
    echo NOTE: Build succeeded - HTML may not be broken enough. Break searchButton for clear FAIL demo.
) else (
    color 0C
    echo ============================================================
    echo  EXPECTED: TESTS FAILED after your HTML change - GOOD for demo!
    echo ============================================================
)
color 0A

:open_reports
echo.
echo [3c] Opening reports for customer...
echo.
echo  CUSTOMER COMPARISON REPORT (Expected vs Actual - main impress item):
start "" "%JENKINS_URL%/job/%JENKINS_JOB%/lastBuild/Customer_20Comparison_20Report/"
timeout /t 2 /nobreak >nul
echo  EXTENT HTML REPORT (screenshots):
start "" "%JENKINS_URL%/job/%JENKINS_JOB%/lastBuild/Extent_20HTML_20Report/"
timeout /t 2 /nobreak >nul
echo  JENKINS BUILD PAGE:
start "" "%JENKINS_URL%/job/%JENKINS_JOB%/lastBuild/"

echo.
echo ============================================================
echo  DEMO FLOW COMPLETE - WHAT CUSTOMER SAW
echo ============================================================
echo  1. ORIGINAL page  -^> tests PASSED   (Phase 1)
echo  2. YOU pushed     -^> code CHANGED   (Phase 2)
echo  3. JENKINS ran    -^> SAME tests     (Phase 3)
echo  4. REPORT showed  -^> WHY it failed  (Comparison Report)
echo.
echo  TELL THE CUSTOMER:
echo  "Any HTML change is caught within minutes of Git push.
echo   Expected vs Actual is documented for audit and release gate."
echo ============================================================
echo.
echo  Restore original page after demo:
echo    git checkout -- DemoWebPage\saudi-exchange-demo.html
echo.
pause
endlocal
