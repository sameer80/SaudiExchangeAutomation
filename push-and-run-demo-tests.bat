@echo off
setlocal
echo ============================================
echo  PART 2 - Push code and run demo page tests
echo  Demo URL: file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html
echo ============================================
echo.

set PROJECT_ROOT=F:\SaudiExchangeAutomation
set JENKINS_URL=http://localhost:8080
set DEMO_URL=file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot
set PATH=%JAVA_HOME%\bin;%PATH%

cd /d %PROJECT_ROOT%

echo [1/3] Git status...
git status --short
echo.

set /p COMMIT_MSG=Enter commit message (press Enter to skip commit): 
if not "%COMMIT_MSG%"=="" (
    echo Committing changes...
    git add -A
    git commit -m "%COMMIT_MSG%"
    if errorlevel 1 (
        echo Commit failed or nothing to commit.
    )
)

echo.
echo [2/3] Pushing to GitHub...
git push origin master
if errorlevel 1 (
    echo Push failed. Jenkins local repo may still run if you committed locally.
)

echo.
echo [3/3] Triggering Jenkins job: SaudiExchange-UAT-Demo-Smoke ...
powershell -Command "try { $r=Invoke-WebRequest -Uri '%JENKINS_URL%/login' -UseBasicParsing -TimeoutSec 5; if($r.StatusCode -ne 200){ exit 1 } } catch { exit 1 }"
if errorlevel 1 (
    echo Jenkins is not running. Start it with tools\jenkins\start-jenkins.bat
    echo After Jenkins starts, open SaudiExchange-UAT-Demo-Smoke and click Build Now.
    goto :done
)

if not exist "%PROJECT_ROOT%\tools\jenkins\jenkins-cli.jar" (
    curl.exe -s -o "%PROJECT_ROOT%\tools\jenkins\jenkins-cli.jar" "%JENKINS_URL%/jnlpJars/jenkins-cli.jar"
)

"%JAVA_HOME%\bin\java.exe" -jar "%PROJECT_ROOT%\tools\jenkins\jenkins-cli.jar" -s %JENKINS_URL%/ -auth admin:SaudiExchange@2026 -webSocket build -p ENVIRONMENT=UAT -p BROWSER=chrome -p HEADLESS=false -p SEND_EMAIL=true -p "DEMO_BASE_URL=%DEMO_URL%" SaudiExchange-UAT-Demo-Smoke

echo.
echo ============================================
echo  Jenkins will run demo page smoke tests on:
echo  %DEMO_URL%
echo.
echo  Build page: %JENKINS_URL%/job/SaudiExchange-UAT-Demo-Smoke/lastBuild/
echo  (Also auto-runs within ~2 min after any local git commit)
echo ============================================

:done
pause
endlocal
