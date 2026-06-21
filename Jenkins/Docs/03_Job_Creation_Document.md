# Job Creation Document

## 1. Overview

Create four Jenkins Pipeline jobs plus one master parameterized job for the Saudi Exchange automation project.

## 2. Master Parameterized Job

| Field | Value |
|-------|-------|
| Job Name | `SaudiExchange-Automation-Master` |
| Type | Pipeline |
| Script Path | `Jenkinsfile` |
| Branch | `master` |

### Supported Parameters

- TEST_SUITE: smoke, sanity, regression, e2e, negative, master
- ENVIRONMENT: QA, UAT, Production
- BROWSER: chrome, firefox, edge
- HEADLESS: true/false
- PARALLEL_BROWSERS: true/false
- THREAD_COUNT: 1-4
- ENABLE_RETRY: true/false
- SEND_EMAIL: true/false
- GIT_BRANCH: master

## 3. Dedicated Job Definitions

| Job Name | Pipeline File | Default Schedule |
|----------|---------------|------------------|
| SaudiExchange-Smoke | `Jenkins/pipelines/smoke.Jenkinsfile` | Daily 8:00 AM |
| SaudiExchange-Sanity | `Jenkins/pipelines/sanity.Jenkinsfile` | Every 4 hours |
| SaudiExchange-Regression | `Jenkins/pipelines/regression.Jenkinsfile` | Daily 11:00 PM |
| SaudiExchange-E2E | `Jenkins/pipelines/e2e.Jenkinsfile` | Daily 1:00 AM |

## 4. Steps to Create a Job

1. Jenkins Dashboard → **New Item**
2. Enter job name → select **Pipeline** → OK
3. Under **Pipeline** section:
   - Definition: **Pipeline script from SCM**
   - SCM: **Git**
   - Repository URL: `https://github.com/sameer80/SaudiExchangeAutomation.git`
   - Credentials: `github-sameer80-credentials`
   - Branch: `*/master`
   - Script Path: choose appropriate Jenkinsfile path
4. Save

## 5. One-Click Execution

1. Open the required job
2. Click **Build with Parameters**
3. Select browser, environment, and suite
4. Click **Build**

## 6. Recommended Job Matrix

| Job | Environment | Browser | Suite |
|-----|-------------|---------|-------|
| Smoke | QA | Chrome | smoke |
| Sanity | QA | Chrome | sanity |
| Regression | QA | Chrome | regression |
| E2E | QA | Chrome | master |
| Nightly Regression | UAT | Chrome | regression |
| Production Read-Only | Production | Chrome | sanity |

## 7. Verification Checklist

- [ ] Git checkout successful
- [ ] Maven compile successful
- [ ] Tests executed
- [ ] Extent report published
- [ ] JUnit results visible
- [ ] Email notification received
