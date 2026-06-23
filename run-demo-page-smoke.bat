@echo off
setlocal
echo ============================================
echo  DEMO PART 2/3 - UAT Demo HTML Page Smoke
echo  URL: file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html
echo ============================================
set MAVEN_HOME=F:\SaudiExchangeAutomation\tools\apache-maven-3.9.9
set PATH=%MAVEN_HOME%\bin;%PATH%
cd /d F:\SaudiExchangeAutomation\Automation_Framework\Source_Code
mvn clean test -DsuiteXmlFile=../Config/testng-demo-smoke.xml -Denvironment=uat -Dheadless=false -DprojectRoot=F:\SaudiExchangeAutomation -Ddemo.base.url=file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html
echo.
echo Open report: F:\SaudiExchangeAutomation\Automation_Framework\Reports\
pause
endlocal
