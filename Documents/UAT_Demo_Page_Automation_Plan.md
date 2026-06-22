# UAT Demo HTML Page — Automation Implementation Plan

**Project:** Saudi Exchange Automation Framework  
**New page:** `DemoWebPage/saudi-exchange-demo.html` (Saudi Exchange Demo)  
**Prepared for:** Development / QA Team  
**Date:** 21-Jun-2026

---

## 1. Requirement Summary

| Requirement | Status |
|-------------|--------|
| Automation for new UAT HTML page | Implemented |
| Integration with existing smoke framework | Implemented (`demo-smoke` suite) |
| Jenkins trigger on Git push | Configured (SCM poll + webhook guide) |
| Run against latest UAT HTML page | Configured via `demo.base.url` |
| Auto smoke execution after push | Jenkins job `SaudiExchange-UAT-Demo-Smoke` |
| Pass/Fail reports + failure screenshots | Extent + JUnit + Screenshots (existing) |

---

## 2. Expected Flow

```
Developer Code Push
    → Git Repository (GitHub)
    → Jenkins Trigger (webhook or SCM poll every 2 min)
    → Verify UAT Demo Page is reachable
    → Execute demo-smoke TestNG suite
    → Generate Extent HTML + JUnit report
    → Capture failure screenshots
    → Email report to softeware.sameer@gmail.com
```

---

## 3. Implementation Approach

### Phase 1 — Page Objects & Tests (Done)

| Component | Path |
|-----------|------|
| Demo URL config | `DemoUrls.java` + `config-uat.properties` (`demo.base.url`) |
| Page objects | `pages/demo/DemoHomePage`, `DemoSearchPage`, `DemoMarketWatchPage`, `DemoNewsPage` |
| Base test | `tests/demo/DemoBaseTest.java` |
| Smoke tests (8) | `tests/demo/DemoPageSmokeTest.java` |
| Negative tests (3) | `tests/demo/DemoPageNegativeTest.java` |
| TestNG suite | `Config/testng-demo-smoke.xml` |

### Phase 2 — Jenkins CI Integration (Done)

| Component | Path |
|-----------|------|
| Master pipeline | `Jenkinsfile` — added `demo-smoke` suite option |
| UAT demo pipeline | `Jenkins/pipelines/demo-smoke.Jenkinsfile` |
| Pipeline helpers | `Jenkins/scripts/pipeline-utils.groovy` — UAT health check + demo URL override |
| SCM trigger | `pollSCM('H/2 * * * *')` on every 2 minutes |

### Phase 3 — UAT Deployment URL (Team action)

When the HTML page is deployed to UAT server, update:

```properties
# Automation_Framework/Config/config-uat.properties
demo.base.url=https://<your-uat-server>/saudi-exchange-demo.html
```

Or pass Jenkins parameter: `DEMO_BASE_URL=https://<uat-url>/saudi-exchange-demo.html`

---

## 4. Effort Estimate

| Task | Effort | Owner |
|------|--------|-------|
| Page objects + smoke scripts | 1–2 days | Automation | **Done** |
| Negative test scripts | 0.5 day | Automation | **Done** |
| Jenkins pipeline integration | 0.5–1 day | DevOps | **Done** |
| Git webhook configuration | 0.5 day | DevOps | Pending (see Section 6) |
| UAT URL configuration | 0.5 hour | Dev team | Pending deployment URL |
| Test execution + report validation | 0.5 day | QA | Ready to run |
| **Total estimated** | **3–4 days** | | **~80% complete** |

---

## 5. How to Run

### Local

```bat
cd F:\SaudiExchangeAutomation\Automation_Framework\Source_Code
mvn clean test -DsuiteXmlFile=../Config/testng-demo-smoke.xml -Denvironment=uat -Dheadless=true -DprojectRoot=F:/SaudiExchangeAutomation
```

### Jenkins

1. Start Jenkins: `tools\jenkins\start-jenkins.bat`
2. Open: http://localhost:8080
3. Run job: **SaudiExchange-UAT-Demo-Smoke**
4. Or Master job with `TEST_SUITE=demo-smoke`, `ENVIRONMENT=UAT`

### Reports

| Report | Location |
|--------|----------|
| Extent HTML | `Automation_Framework/Reports/ExtentReport_*.html` |
| Screenshots | `Automation_Framework/Reports/Screenshots/` |
| JUnit XML | `Source_Code/target/surefire-reports/` |
| Jenkins summary | `Final_Report/Jenkins_Execution_Summary.txt` |

---

## 6. Git Webhook Setup (for instant trigger on push)

### Option A — GitHub Webhook (recommended)

1. GitHub repo → **Settings** → **Webhooks** → **Add webhook**
2. Payload URL: `http://<jenkins-host>:8080/github-webhook/`
3. Content type: `application/json`
4. Events: **Just the push event**
5. In Jenkins job → **Build Triggers** → enable **GitHub hook trigger for GITScm polling**

### Option B — SCM Polling (already enabled)

Jenkins polls Git every 2 minutes (`H/2 * * * *`). No webhook needed; slight delay after push.

---

## 7. Test Coverage — Demo Page

### Smoke (8 tests)

- Page load + disclaimer banner
- Logo and navigation
- Market summary cards
- Valid search (SLOG)
- Market watch table (6 columns, 5+ rows)
- News Read More
- Language switch (EN/AR)
- Footer visibility

### Negative (3 tests)

- Blank search error
- Invalid company error
- Special character error

---

## 8. Deliverables Checklist

- [x] Automation scripts for new HTML page
- [x] Integration with existing framework (Maven + TestNG + Page Object Model)
- [x] Jenkins trigger configuration (SCM poll)
- [x] Automated execution pipeline (`demo-smoke`)
- [x] Execution report with Pass/Fail (Extent + JUnit)
- [x] Failure screenshots in reports
- [ ] GitHub webhook (team to configure when server is exposed)
- [ ] UAT deployed URL (team to provide when page is live on UAT server)

---

## 9. Confirmation Statement

We confirm the implementation approach:

1. **Reuse existing framework** — same Maven project, Extent Reports, screenshot utility, Jenkins helpers.
2. **Separate `demo-smoke` suite** — runs against UAT HTML page without affecting production smoke tests.
3. **Configurable UAT URL** — `demo.base.url` in config or `DEMO_BASE_URL` Jenkins parameter.
4. **CI on every Git push** — via SCM polling (active) or GitHub webhook (optional setup).
5. **Reports emailed automatically** on build completion.

**Remaining team actions:** Provide UAT deployment URL and configure GitHub webhook if instant trigger is required.

---

**Contact:** softeware.sameer@gmail.com
