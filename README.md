# Saudi Exchange Automation Framework

End-to-end automation testing framework for https://www.saudiexchange.sa/

## Technology Stack

- Java 17
- Selenium WebDriver 4.x
- TestNG
- Maven
- Page Object Model (POM)
- Extent Reports
- WebDriverManager
- Jenkins ready

## Project Structure

```
F:\SaudiExchangeAutomation
├── Documents/                  # Test documentation (Word/Excel)
├── Automation_Framework/
│   ├── Source_Code/            # Maven Java project
│   ├── PageObjects/            # Page object reference
│   ├── TestScripts/            # Test suite XML references
│   ├── Utilities/              # Utility reference
│   ├── Config/                 # Runtime configuration
│   └── Reports/                # HTML Extent reports
├── Screenshots/                # Failure screenshots
├── TestData/                   # CSV test data
└── Final_Report/               # Final summary report
```

## Prerequisites

- JDK 17+
- Maven 3.9+
- Chrome / Firefox / Edge browser

## Configuration

Edit `Automation_Framework/Config/config.properties`:

- `base.url` - Application URL
- `browser` - chrome | firefox | edge
- `headless` - true | false
- `implicit.wait`, `explicit.wait`, `page.load.timeout`

## Run Tests

```powershell
cd F:\SaudiExchangeAutomation\Automation_Framework\Source_Code
mvn clean test
```

Run smoke suite:

```powershell
mvn clean test -DsuiteXmlFile=../../Config/testng-smoke.xml
```

Run regression suite:

```powershell
mvn clean test -DsuiteXmlFile=../../Config/testng-regression.xml
```

## Reports

After execution:

- HTML Extent Report: `Automation_Framework/Reports/ExtentReport_*.html`
- Screenshots on failure: `Screenshots/`
- Surefire reports: `Automation_Framework/Source_Code/target/surefire-reports/`

## Test Coverage

| Suite | Description |
|-------|-------------|
| Smoke | Homepage, logo, navigation, market data |
| Functional | Search, market, news, language switch |
| Negative | Invalid search, blank input, broken URL, security input |
| Regression | Critical flows, search, market data |
| E2E | Search → Company → Market journey |
| UI | Logo, responsive layout, page load, broken links |

## Jenkins CI/CD

The project is fully Jenkins-ready with parameterized one-click execution.

| Deliverable | Location |
|-------------|----------|
| Main Pipeline | `Jenkinsfile` |
| Smoke Job | `Jenkins/pipelines/smoke.Jenkinsfile` |
| Sanity Job | `Jenkins/pipelines/sanity.Jenkinsfile` |
| Regression Job | `Jenkins/pipelines/regression.Jenkinsfile` |
| E2E Job | `Jenkins/pipelines/e2e.Jenkinsfile` |
| Jenkins Docs | `Jenkins/Docs/` |

Quick start:
1. Create Pipeline job from SCM → `https://github.com/sameer80/SaudiExchangeAutomation.git`
2. Script path: `Jenkinsfile`
3. Configure JDK `jdk-17`, Maven `Maven-3.9`, Git credentials
4. Build with Parameters → smoke / QA / chrome

See `Jenkins/Docs/01_Jenkins_Installation_Guide.md` for full setup.
