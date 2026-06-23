@echo off
setlocal
echo ============================================
echo  CLIENT DEMO - Visible Step Execution
echo  URL: https://www.saudiexchange.sa/
echo  A large step panel will show on the LEFT
echo  side of the browser during each test.
echo ============================================
set MAVEN_HOME=F:\SaudiExchangeAutomation\tools\apache-maven-3.9.9
set PATH=%MAVEN_HOME%\bin;%PATH%
cd /d F:\SaudiExchangeAutomation\Automation_Framework\Source_Code
mvn clean test -DsuiteXmlFile=../Config/testng-client-live-demo.xml -Denvironment=qa -Dheadless=false -Ddemo.show.steps=true -Ddemo.show.alerts=false -Ddemo.step.pause.ms=3000 -DprojectRoot=F:\SaudiExchangeAutomation
echo.
echo Open report: F:\SaudiExchangeAutomation\Automation_Framework\Reports\
pause
endlocal
