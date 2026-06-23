@echo off
setlocal EnableDelayedExpansion
title Saudi Exchange - Client Demo (3 Web + 3 HTML Tests)
color 0B

set PROJECT_ROOT=F:\SaudiExchangeAutomation
set DEMO_HTML=%PROJECT_ROOT%\DemoWebPage\saudi-exchange-demo.html
set DEMO_URL=file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html
set LIVE_URL=https://www.saudiexchange.sa/
set JENKINS_URL=http://localhost:8080
set JENKINS_JOB=SaudiExchange-UAT-Demo-Smoke
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot
set MAVEN_HOME=%PROJECT_ROOT%\tools\apache-maven-3.9.9
set PATH=%JAVA_HOME%\bin;%MAVEN_HOME%\bin;%PATH%

cd /d %PROJECT_ROOT%

echo.
echo ============================================================
echo   CLIENT DEMO - YOUR EXACT REQUIREMENT
echo ============================================================
echo   STEP A: 3 tests on LIVE WEB  (saudiexchange.sa)
echo   STEP B: YOU push changed HTML to Git
echo   STEP C: SAME 3 tests on DEMO HTML page (after push)
echo           + Customer Comparison Report if FAIL
echo ============================================================
echo.

REM ----- STEP A: 3 LIVE WEB TESTS -----
echo ============================================================
echo  STEP A - 3 LIVE WEB SMOKE TESTS (TC01 TC02 TC03)
echo  URL: %LIVE_URL%
echo ============================================================
echo.

powershell -Command "try { $r=Invoke-WebRequest -Uri '%JENKINS_URL%/login' -UseBasicParsing -TimeoutSec 5; exit 0 } catch { exit 1 }"
if errorlevel 1 (
    echo Starting Jenkins...
    start "Jenkins" /MIN cmd /c "%PROJECT_ROOT%\tools\jenkins\start-jenkins.bat"
    timeout /t 35 /nobreak >nul
)

echo Running 3 live web tests (visible browser + step panel)...
cd /d %PROJECT_ROOT%\Automation_Framework\Source_Code
call mvn clean test -DsuiteXmlFile=../Config/testng-client-live-demo.xml -Denvironment=qa -Dheadless=false -Ddemo.show.steps=true -Ddemo.show.alerts=false -Ddemo.step.pause.ms=3000 -DprojectRoot=%PROJECT_ROOT%
set LIVE_RESULT=%ERRORLEVEL%
cd /d %PROJECT_ROOT%

if %LIVE_RESULT% NEQ 0 (
    color 0C
    echo LIVE WEB tests FAILED. Fix before client demo.
    start "" "%PROJECT_ROOT%\Automation_Framework\Reports"
    pause
    exit /b 1
)

color 0A
echo.
echo  STEP A DONE - 3 LIVE WEB TESTS PASSED
echo  Report: %PROJECT_ROOT%\Automation_Framework\Reports\
start "" "%PROJECT_ROOT%\Automation_Framework\Reports"
echo.
timeout /t 2 /nobreak >nul

REM ----- STEP B: USER PUSH -----
color 0E
echo ============================================================
echo  STEP B - YOU change demo HTML and PUSH to Git
echo ============================================================
echo.
echo  SAME 3 test cases will run on demo HTML after your push:
echo    TC01 - Homepage verification
echo    TC02 - Navigation and market data
echo    TC03 - Company search (SLOG)
echo.
echo  1. Restore original HTML first (optional):
echo     git checkout -- DemoWebPage\saudi-exchange-demo.html
echo  2. Make your change in: %DEMO_HTML%
echo     Example break: id="searchButton" -^> id="searchButtonBroken"
echo  3. Push:
echo     git add DemoWebPage\saudi-exchange-demo.html
echo     git commit -m "Client demo: HTML change after live web pass"
echo     git push origin master
echo.
set /p PUSH_DONE=Press Enter AFTER you have pushed to Git...
color 0B

REM ----- STEP C: 3 DEMO HTML TESTS VIA JENKINS -----
echo.
echo ============================================================
echo  STEP C - SAME 3 TESTS on DEMO HTML (after Git push)
echo  URL: %DEMO_URL%
echo ============================================================
echo.

if not exist "%PROJECT_ROOT%\tools\jenkins\jenkins-cli.jar" (
    curl.exe -s -o "%PROJECT_ROOT%\tools\jenkins\jenkins-cli.jar" "%JENKINS_URL%/jnlpJars/jenkins-cli.jar"
)

echo Triggering Jenkins: %JENKINS_JOB% (3 demo HTML scenarios)...
"%JAVA_HOME%\bin\java.exe" -jar "%PROJECT_ROOT%\tools\jenkins\jenkins-cli.jar" -s %JENKINS_URL%/ -auth admin:SaudiExchange@2026 -webSocket build -p ENVIRONMENT=UAT -p BROWSER=chrome -p HEADLESS=false -p SEND_EMAIL=false -p "DEMO_BASE_URL=%DEMO_URL%" %JENKINS_JOB%

echo Waiting for Jenkins build...
set WAIT_COUNT=0
:wait_build
timeout /t 10 /nobreak >nul
set /a WAIT_COUNT+=1
for /f "delims=" %%i in ('curl.exe -s -u admin:SaudiExchange@2026 "%JENKINS_URL%/job/%JENKINS_JOB%/lastBuild/api/json?tree=number,building,result"') do set BUILD_JSON=%%i
echo !BUILD_JSON! | findstr /C:"\"building\":false" >nul
if errorlevel 1 (
    if !WAIT_COUNT! LSS 90 (
        echo   ... running (!WAIT_COUNT!0s^)
        goto wait_build
    )
    goto open_reports
)

echo.
echo Build finished: !BUILD_JSON!
echo !BUILD_JSON! | findstr /C:"\"result\":\"FAILURE\"" >nul
if not errorlevel 1 (
    color 0C
    echo  EXPECTED FAIL after HTML change - show Customer Comparison Report to client.
) else (
    color 0E
    echo  Build passed - HTML may not be broken. Change searchButton for clear FAIL demo.
)
color 0B

:open_reports
echo.
echo Opening reports...
start "" "%JENKINS_URL%/job/%JENKINS_JOB%/lastBuild/Customer_20Comparison_20Report/"
timeout /t 2 /nobreak >nul
start "" "%JENKINS_URL%/job/%JENKINS_JOB%/lastBuild/Extent_20HTML_20Report/"
timeout /t 2 /nobreak >nul
start "" "%JENKINS_URL%/job/%JENKINS_JOB%/lastBuild/"

echo.
echo ============================================================
echo  FLOW COMPLETE
echo ============================================================
echo  A) 3 tests LIVE WEB     -^> PASSED
echo  B) You PUSHED code      -^> CHANGE in Git
echo  C) 3 tests DEMO HTML    -^> Jenkins ran same scenarios
echo  D) Comparison Report    -^> Shows Expected vs Actual
echo ============================================================
pause
endlocal
