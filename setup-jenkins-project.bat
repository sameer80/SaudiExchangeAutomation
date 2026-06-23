@echo off
setlocal
echo ============================================
echo  Saudi Exchange - Jenkins Project Setup
echo ============================================

set JENKINS_HOME=F:\SaudiExchangeAutomation\tools\jenkins\jenkins-home
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot
set PATH=%JAVA_HOME%\bin;%PATH%

echo.
echo [1/3] Checking Jenkins status...
powershell -Command "try { $r=Invoke-WebRequest -Uri 'http://localhost:8080/login' -UseBasicParsing -TimeoutSec 5; if($r.StatusCode -eq 200){ exit 0 } else { exit 1 } } catch { exit 1 }"
if errorlevel 1 (
    echo Jenkins is not running. Starting Jenkins...
    start "Jenkins" /MIN cmd /c "F:\SaudiExchangeAutomation\tools\jenkins\start-jenkins.bat"
    echo Waiting 35 seconds for Jenkins to start...
    timeout /t 35 /nobreak >nul
) else (
    echo Jenkins is already running.
)

echo.
echo [2/3] Jenkins jobs configured in:
echo   %JENKINS_HOME%\jobs
echo.
echo   SaudiExchange-Automation-Master   - Full parameterized pipeline
echo   SaudiExchange-Smoke               - Live site smoke (daily 8 AM)
echo   SaudiExchange-Client-Live-Demo      - 3 smoke scenarios (Git push)
echo   SaudiExchange-UAT-Demo-Smoke        - Demo HTML page (Git push)
echo   SaudiExchange-Sanity                - Sanity suite
echo   SaudiExchange-Regression            - Regression (nightly)
echo   SaudiExchange-E2E                   - End-to-end (nightly)

echo.
echo [3/3] Opening Jenkins in browser...
start http://localhost:8080

echo.
echo ============================================
echo  Jenkins URL : http://localhost:8080
echo  Login     : admin / SaudiExchange@2026
echo ============================================
echo.
echo Recommended first build:
echo   SaudiExchange-Client-Live-Demo -^> Build Now (browser opens visibly)
echo.
pause
endlocal
