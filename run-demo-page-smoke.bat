@echo off
setlocal
echo ============================================
echo  3 DEMO HTML TESTS (same as live web TC01-03)
echo  URL: file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html
echo ============================================
set MAVEN_HOME=F:\SaudiExchangeAutomation\tools\apache-maven-3.9.9
set PATH=%MAVEN_HOME%\bin;%PATH%
cd /d F:\SaudiExchangeAutomation\Automation_Framework\Source_Code
mvn clean test -DsuiteXmlFile=../Config/testng-demo-client-3-scenarios.xml -Denvironment=uat -Dheadless=false -Ddemo.show.steps=true -Ddemo.show.alerts=false -Ddemo.step.pause.ms=3000 -DprojectRoot=F:\SaudiExchangeAutomation -Ddemo.base.url=file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html
echo.
echo Open report: F:\SaudiExchangeAutomation\Automation_Framework\Reports\
pause
endlocal
