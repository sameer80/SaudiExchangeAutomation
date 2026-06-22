@echo off
setlocal
set PATH=%PATH%;C:\Program Files\GitHub CLI

echo Saudi Exchange Automation - GitHub Setup
echo Account: https://github.com/sameer80
echo Repository: SaudiExchangeAutomation
echo.

where gh >nul 2>&1
if errorlevel 1 (
  echo GitHub CLI not found. Install from: https://cli.github.com/
  exit /b 1
)

gh auth status >nul 2>&1
if errorlevel 1 (
  echo Step 1: Sign in to GitHub...
  gh auth login
)

cd /d F:\SaudiExchangeAutomation

echo.
echo Step 2: Create repository and push...
gh repo create sameer80/SaudiExchangeAutomation --public --source=. --remote=origin --push --description "End-to-End Selenium automation framework for Saudi Exchange website"

if errorlevel 1 (
  echo.
  echo If the repository already exists, run:
  echo   git push -u origin master
) else (
  echo.
  echo Done: https://github.com/sameer80/SaudiExchangeAutomation
)

endlocal
