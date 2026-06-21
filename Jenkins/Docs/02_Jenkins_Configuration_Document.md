# Jenkins Configuration Document

## 1. Global Tool Configuration

| Tool | Name in Jenkins | Notes |
|------|-----------------|-------|
| JDK | `jdk-17` | Required by Jenkinsfile |
| Maven | `Maven-3.9` | Required by Jenkinsfile |

Path: **Manage Jenkins → Global Tool Configuration**

## 2. Environment Variables

Configure in job or globally:

| Variable | Example | Purpose |
|----------|---------|---------|
| `REPORT_EMAIL` | softeware.sameer@gmail.com | Primary report recipient |
| `QA_TEAM_EMAIL` | softeware.sameer@gmail.com | Email recipients |
| `AUTOMATION_TEAM_EMAIL` | softeware.sameer@gmail.com | Email recipients |
| `PM_EMAIL` | softeware.sameer@gmail.com | Email recipients |

## 3. Git Integration

| Setting | Value |
|---------|-------|
| Repository URL | https://github.com/sameer80/SaudiExchangeAutomation.git |
| Credentials ID | github-sameer80-credentials |
| Default Branch | master |

## 4. Framework Environment Files

| Environment | Config File |
|-------------|-------------|
| QA | `Automation_Framework/Config/config-qa.properties` |
| UAT | `Automation_Framework/Config/config-uat.properties` |
| Production | `Automation_Framework/Config/config-prod.properties` |

Pipeline passes `-Denvironment=qa|uat|prod` to Maven.

## 5. Report Directories

| Report Type | Path |
|-------------|------|
| Extent HTML | `Automation_Framework/Reports/` |
| TestNG HTML | `Automation_Framework/Source_Code/target/surefire-reports/` |
| Surefire XML | `Automation_Framework/Source_Code/target/surefire-reports/*.xml` |
| Screenshots | `Automation_Framework/Reports/Screenshots/` |
| Execution Summary | `Final_Report/Jenkins_Execution_Summary.txt` |

## 6. Build Retention

Configured in root `Jenkinsfile`:

- Keep last **30 builds**
- Keep artifacts **90 days**

## 7. Security Recommendations

- Use GitHub PAT instead of password
- Restrict Production job to read-only suites
- Store credentials only in Jenkins Credentials Manager
- Enable Jenkins audit logging

## 8. Agent Configuration

For parallel browser execution, use:

- Dedicated Jenkins agent with sufficient RAM (8 GB+ recommended)
- Headless browser mode enabled
- Stable network access to https://www.saudiexchange.sa/
