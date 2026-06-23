# Client Demo Presentation — Step-by-Step Guide

**Purpose:** Show your customer how automation works on the **live Saudi Exchange site** (pass), then how **Git push** automatically runs tests on the **demo HTML page** and reports **pass/fail** when code changes.

---

## What the Client Will Understand

| Demo | What happens | Client message |
|------|----------------|----------------|
| **Part 1** | Tests run on `https://www.saudiexchange.sa/` | "Our automation validates the real website — all tests pass." |
| **Part 2** | Developer pushes code to Git → Jenkins runs automatically | "Every code push triggers automation — no manual effort." |
| **Part 3** | Someone changes the HTML page → tests fail → report + screenshot | "If developers break the page, we catch it immediately." |

---

## Before the Demo (One-Time Setup)

| Step | Action |
|------|--------|
| 1 | Start Jenkins: double-click `F:\SaudiExchangeAutomation\tools\jenkins\start-jenkins.bat` |
| 2 | Open Jenkins: http://localhost:8080/login |
| 3 | Login: `admin` / `SaudiExchange@2026` |
| 4 | Confirm jobs exist: **SaudiExchange-Smoke** and **SaudiExchange-UAT-Demo-Smoke** |
| 5 | Keep Chrome browser installed on the machine |

---

## PART 1 — Live Website Test (PASS Demo)

**Goal:** Show tests passing on the real Saudi Exchange website.

### Steps

1. Open Jenkins → click **SaudiExchange-Smoke**
2. Click **Build with Parameters**
3. Set:
   - **ENVIRONMENT:** `QA`
   - **BROWSER:** `chrome`
   - **HEADLESS:** `true`
4. Click **Build**
5. Wait for build to finish (about 10–15 minutes for full smoke)
6. Open build → click **Extent HTML Report**
7. Show client: **green / passed tests** against `https://www.saudiexchange.sa/`

### What to tell the client

> "This is our smoke automation running on the live Saudi Exchange website. All critical checks passed — homepage, navigation, search, and market data."

### Optional — Quick local run (without Jenkins)

```bat
F:\SaudiExchangeAutomation\run-live-smoke-demo.bat
```

---

## PART 2 — Git Push → Auto Run Demo Page (CI Demo)

**Goal:** Show that when code is pushed to Git, Jenkins automatically runs tests on the demo HTML page.

### Recommended — one batch file for full story (Part 2 + 3)

```bat
F:\SaudiExchangeAutomation\run-full-client-demo-flow.bat
```

1. **Phase 1** — Original HTML → tests **PASS** (show client green report)
2. **Phase 2** — You break HTML → `git push` → press Enter
3. **Phase 3** — Jenkins runs same tests → **FAIL** → **Customer Comparison Report** opens

### Manual steps (if not using batch file)

1. Make a small safe change (e.g. add a comment in `DemoWebPage\saudi-exchange-demo.html`)
2. Commit and push to Git:

```bat
cd F:\SaudiExchangeAutomation
git add DemoWebPage\saudi-exchange-demo.html
git commit -m "Demo: trigger CI automation on push"
git push origin master
```

3. Open Jenkins → **SaudiExchange-UAT-Demo-Smoke**
4. Within **2 minutes**, a new build should start automatically (SCM polling)
5. **Chrome opens visibly** on screen showing the demo HTML page during test execution
6. Show client the build running without anyone clicking "Build"
7. When finished, open **Extent HTML Report** and **TestNG Report**

### What to tell the client

> "When our developer pushes code to Git, Jenkins detects the change and automatically runs the UAT demo page automation. No manual test execution is needed."

### Demo page URL used by Jenkins (UAT)

```
file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html
```

Configured in: `Automation_Framework\Config\config-uat.properties` → `demo.base.url`

---

## PART 3 — Show FAILURE When Page Changes (Important Demo)

**Goal:** Prove that if someone breaks the HTML page, automation **fails** and the **report shows the failure** with screenshots.

### Steps to create a controlled failure

1. Open `F:\SaudiExchangeAutomation\DemoWebPage\saudi-exchange-demo.html`
2. **Break one element** (example — change search button ID):

   **Find:**
   ```html
   id="searchButton"
   ```
   **Change to:**
   ```html
   id="searchButtonBroken"
   ```

3. Save the file
4. Commit and push:

```bat
cd F:\SaudiExchangeAutomation
git add DemoWebPage\saudi-exchange-demo.html
git commit -m "Demo: intentional break for failure demo"
git push origin master
```

5. Wait for **SaudiExchange-UAT-Demo-Smoke** to auto-start in Jenkins — **browser opens automatically**
6. Build should finish with **FAILURE** (red)
7. Show client — **Customer Comparison Report** (main impress item):
   - Jenkins build page → click **Customer Comparison Report**
   - Shows **Expected vs Actual** table, business impact, and failure screenshot
   - Red banner: **REGRESSION DETECTED — ACTION REQUIRED**
8. Also show:
   - **Console Output** — which test failed
   - **Extent HTML Report** — red failed test
   - **Screenshots** folder — failure capture

### What to tell the client

> "We changed one line on the page. Automation immediately failed and reported exactly which feature broke. This protects us before bad code reaches production."

### After demo — fix the page

Change `id="searchButtonBroken"` back to `id="searchButton"`, commit, push — next Jenkins run should **pass** again.

---

## Full Flow Diagram (for client slide)

```
┌─────────────────────────────────────────────────────────────────┐
│  DEMO PART 1 — Live Site (Manual Jenkins run)                   │
│  URL: https://www.saudiexchange.sa/                             │
│  Job: SaudiExchange-Smoke                                       │
│  Result: ✅ PASS                                                  │
└─────────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│  DEMO PART 2 — Developer pushes code to Git                       │
│  Git Push → Jenkins auto-detects (within 2 min)                 │
│  Job: SaudiExchange-UAT-Demo-Smoke                              │
│  URL: file:///.../saudi-exchange-demo.html                      │
│  Result: ✅ PASS (if page is correct)                            │
└─────────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────────┐
│  DEMO PART 3 — Developer breaks HTML (change ID / remove button)  │
│  Git Push → Jenkins auto-runs again                             │
│  Result: ❌ FAIL → Report + Screenshot emailed                   │
└─────────────────────────────────────────────────────────────────┘
```

---

## Jenkins Jobs Summary

| Job name | When it runs | Test URL | Typical result in demo |
|----------|--------------|----------|-------------------------|
| **SaudiExchange-Smoke** | Manual / scheduled | `https://www.saudiexchange.sa/` | ✅ PASS |
| **SaudiExchange-UAT-Demo-Smoke** | Auto on Git push (every 2 min poll) | `file:///F:/.../saudi-exchange-demo.html` | ✅ PASS or ❌ FAIL after change |

---

## Reports to Show Client

| Report | Where in Jenkins |
|--------|------------------|
| Pass/Fail summary | Build page (blue = pass, red = fail) |
| Extent HTML Report | Left menu on build page |
| TestNG Report | Left menu on build page |
| Failure screenshots | `Automation_Framework/Reports/Screenshots/` |
| Email notification | `softeware.sameer@gmail.com` (if SMTP configured) |

---

## Quick Reference Commands

### Run live site smoke (local)

```bat
F:\SaudiExchangeAutomation\run-live-smoke-demo.bat
```

### Run demo page smoke (local)

```bat
F:\SaudiExchangeAutomation\run-demo-page-smoke.bat
```

### Start Jenkins

```bat
F:\SaudiExchangeAutomation\tools\jenkins\start-jenkins.bat
```

---

## Client Q&A — Ready Answers

**Q: Does automation run on every code push?**  
A: Yes. Jenkins polls Git every 2 minutes. On push, the UAT demo job runs automatically.

**Q: What if a developer breaks the page?**  
A: Tests fail, Jenkins shows red build, Extent report marks failed tests, and screenshots are captured.

**Q: Do you test the real website too?**  
A: Yes. SaudiExchange-Smoke job runs against https://www.saudiexchange.sa/

**Q: Can we use our own UAT server URL later?**  
A: Yes. Update `demo.base.url` in config or Jenkins parameter `DEMO_BASE_URL`.

---

## Recommended Demo Order (30 minutes)

| Time | Activity |
|------|----------|
| 5 min | Part 1 — Show live site smoke **PASS** report |
| 5 min | Explain framework (Java, Selenium, Jenkins) |
| 10 min | Part 2 — Push code, show Jenkins **auto-start** |
| 10 min | Part 3 — Break HTML, push, show **FAIL** report + screenshot |
| 5 min | Fix HTML, push, show **PASS** again |

---

**Document:** Client Demo Guide v1.0  
**Project:** `F:\SaudiExchangeAutomation\`  
**Contact:** softeware.sameer@gmail.com
