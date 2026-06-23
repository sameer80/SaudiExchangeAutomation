# Smoke Test — 3 Scenarios (Live Site)

**Application:** https://www.saudiexchange.sa/  
**Script:** `ClientLiveSiteDemoTest.java`  
**Suite:** `testng-client-live-demo.xml`  
**Run:** `run-live-smoke-demo.bat`

---

## Scenario 1 — TC01: Homepage Verification

| Field | Detail |
|-------|--------|
| **Test ID** | TC01 |
| **Objective** | Verify Saudi Exchange homepage loads correctly |
| **URL** | `https://www.saudiexchange.sa/wps/portal/saudiexchange/home?locale=en` |

### Execution steps (visible on screen)

| Step | Action | Expected result |
|------|--------|-----------------|
| 1 | Open Saudi Exchange homepage | Page loads without error |
| 2 | Accept cookies if banner shown | Banner dismissed or not shown |
| 3 | Check page title and URL | URL contains `saudiexchange.sa`, title not empty |
| 4 | Verify homepage branding | Logo / TASI / Saudi Exchange text visible |
| 5 | Verify footer or contact | Footer or Contact section visible |

**Pass criteria:** All 5 steps complete — `TC01 PASSED`

---

## Scenario 2 — TC02: Navigation & Market Data

| Field | Detail |
|-------|--------|
| **Test ID** | TC02 |
| **Objective** | Verify navigation menu and market summary data |
| **URL** | Homepage → Market Summary page |

### Execution steps (visible on screen)

| Step | Action | Expected result |
|------|--------|-----------------|
| 1 | Load homepage | Homepage is ready |
| 2 | Check navigation menu | Main navigation or market menu visible |
| 3 | Read navigation labels | At least navigation/market content available |
| 4 | Show navigation label count | Labels counted and displayed on panel |
| 5 | Open Market Summary page | Market summary URL loads |
| 6 | Verify market data | Market data / market content visible |

**Pass criteria:** Navigation and market data verified — `TC02 PASSED`

---

## Scenario 3 — TC03: Company Search Flow

| Field | Detail |
|-------|--------|
| **Test ID** | TC03 |
| **Objective** | Verify company search with valid keyword |
| **URL** | `https://www.saudiexchange.sa/.../search?locale=en` |
| **Test data** | `Aramco` |

### Execution steps (visible on screen)

| Step | Action | Expected result |
|------|--------|-----------------|
| 1 | Open search page | Search page loads |
| 2 | Enter keyword `Aramco` | Text entered in search field |
| 3 | Submit search | Search results page loads |
| 4 | Validate search results | Results contain Aramco or search page loads |
| 5 | Confirm URL on Saudi Exchange domain | URL contains `saudiexchange.sa` |

**Pass criteria:** Search flow completes — `TC03 PASSED`

---

## How to run

```bat
F:\SaudiExchangeAutomation\run-live-smoke-demo.bat
```

Or Jenkins job with suite: `testng-client-live-demo.xml`

## Reports

| Report | Location |
|--------|----------|
| Extent HTML | `Automation_Framework/Reports/ExtentReport_*.html` |
| Screenshots (on fail) | `Automation_Framework/Reports/Screenshots/` |

## On-screen panel during run

- Left side panel shows **AUTOMATION EXECUTION LIVE**
- Each step updates with ✓ (done) or ► (running)
- 3 second pause per step for client visibility
