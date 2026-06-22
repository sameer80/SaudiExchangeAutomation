@echo off
setlocal
echo ============================================
echo  DEMO PART 1 - Live Saudi Exchange Smoke
echo  URL: https://www.saudiexchange.sa/
echo ============================================
set MAVEN_HOME=F:\SaudiExchangeAutomation\tools\apache-maven-3.9.9
set PATH=%MAVEN_HOME%\bin;%PATH%
cd /d F:\SaudiExchangeAutomation\Automation_Framework\Source_Code
mvn clean test -DsuiteXmlFile=../Config/testng-smoke.xml -Denvironment=qa -Dheadless=true -DprojectRoot=F:\SaudiExchangeAutomation
echo.
echo Open report: F:\SaudiExchangeAutomation\Automation_Framework\Reports\
pause
endlocal
