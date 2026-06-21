# Jenkins Pipeline Script (Jenkinsfile)

## 1. Primary Pipeline

Main CI/CD entry point:

```
Jenkinsfile
```

Features:
- Parameterized one-click execution
- Browser and environment selection
- Suite selection (smoke, sanity, regression, e2e, negative, master)
- Parallel browser execution
- Retry failed tests once
- HTML/JUnit report publishing
- Email notifications
- Build retention (30 builds / 90 days)
- Scheduled smoke + SCM polling

## 2. Dedicated Job Pipelines

| File | Purpose |
|------|---------|
| `Jenkins/pipelines/smoke.Jenkinsfile` | Daily smoke suite |
| `Jenkins/pipelines/sanity.Jenkinsfile` | Sanity checks |
| `Jenkins/pipelines/regression.Jenkinsfile` | Nightly regression |
| `Jenkins/pipelines/e2e.Jenkinsfile` | Full E2E/master execution |

## 3. Shared Utilities

| File | Purpose |
|------|---------|
| `Jenkins/scripts/pipeline-utils.groovy` | Maven execution, reporting, email |
| `Jenkins/scripts/parse-test-results.groovy` | Metrics extraction |

## 4. Example Maven Command

```bat
mvn clean test ^
  -DsuiteXmlFile=../../Config/testng-smoke.xml ^
  -Dbrowser=chrome ^
  -Dheadless=true ^
  -Denvironment=qa ^
  -DprojectRoot=%WORKSPACE% ^
  -Dretry.count=1
```

## 5. Git Repository

```
https://github.com/sameer80/SaudiExchangeAutomation.git
```

## 6. Quick Start

1. Create Pipeline job from SCM
2. Point to root `Jenkinsfile`
3. Configure Git credentials
4. Build with Parameters → smoke / QA / chrome

## 7. Related Documents

See `Jenkins/Docs/` for installation, job creation, triggers, email, scheduling, and parallel execution guides.
