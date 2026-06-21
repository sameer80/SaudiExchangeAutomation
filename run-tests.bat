@echo off
setlocal
set MAVEN_HOME=F:\SaudiExchangeAutomation\tools\apache-maven-3.9.9
set PATH=%MAVEN_HOME%\bin;%PATH%
cd /d F:\SaudiExchangeAutomation\Automation_Framework\Source_Code
mvn clean test -Dheadless=true -DprojectRoot=F:\SaudiExchangeAutomation %*
endlocal
