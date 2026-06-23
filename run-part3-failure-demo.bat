@echo off
setlocal
echo ============================================
echo  PART 3 - Break demo page + push + FAIL demo
echo  Shows Customer Comparison Report to client
echo ============================================
echo.
echo This will change searchButton ID to break company search,
echo then push and trigger Jenkins (visible browser + comparison report).
echo.
set /p CONFIRM=Continue? (Y/N): 
if /I not "%CONFIRM%"=="Y" exit /b 0

set PROJECT_ROOT=F:\SaudiExchangeAutomation
set DEMO_HTML=%PROJECT_ROOT%\DemoWebPage\saudi-exchange-demo.html
set JENKINS_URL=http://localhost:8080
set DEMO_URL=file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot
set PATH=%JAVA_HOME%\bin;%PATH%

cd /d %PROJECT_ROOT%

echo.
echo [1/4] Breaking searchButton ID in demo HTML...
powershell -NoProfile -Command "(Get-Content '%DEMO_HTML%' -Raw) -replace 'id=\"searchButton\"','id=\"searchButtonBroken\"' | Set-Content '%DEMO_HTML%' -NoNewline"

echo [2/4] Committing intentional break...
git add DemoWebPage\saudi-exchange-demo.html
git commit -m "Demo Part 3: intentional break for failure comparison report"

echo [3/4] Pushing to GitHub...
git push origin master

echo [4/4] Triggering Jenkins UAT Demo Smoke...
if not exist "%PROJECT_ROOT%\tools\jenkins\jenkins-cli.jar" (
    curl.exe -s -o "%PROJECT_ROOT%\tools\jenkins\jenkins-cli.jar" "%JENKINS_URL%/jnlpJars/jenkins-cli.jar"
)
"%JAVA_HOME%\bin\java.exe" -jar "%PROJECT_ROOT%\tools\jenkins\jenkins-cli.jar" -s %JENKINS_URL%/ -auth admin:SaudiExchange@2026 -webSocket build -p ENVIRONMENT=UAT -p BROWSER=chrome -p HEADLESS=false -p SEND_EMAIL=true -p "DEMO_BASE_URL=%DEMO_URL%" SaudiExchange-UAT-Demo-Smoke

echo.
echo ============================================
echo  After build FAILS, show customer:
echo  Jenkins -^> SaudiExchange-UAT-Demo-Smoke -^> last build
echo  Click: Customer Comparison Report
echo  %JENKINS_URL%/job/SaudiExchange-UAT-Demo-Smoke/lastBuild/Customer_20Comparison_20Report/
echo ============================================
echo.
echo To RESTORE the page after demo, run:
echo   git checkout -- DemoWebPage\saudi-exchange-demo.html
echo.
pause
endlocal
