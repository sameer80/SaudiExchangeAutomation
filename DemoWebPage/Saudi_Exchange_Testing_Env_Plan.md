# Saudi Exchange Demo — Testing Environment Plan (Replica Strategy)

**Project:** Saudi Exchange Automation Framework  
**Replica Name:** Saudi Exchange Demo  
**Purpose:** Safe automation practice environment without copyright or branding risk  
**Location:** `F:\SaudiExchangeAutomation\DemoWebPage\`

---

## 1. Why Saudi Exchange Demo Replica?

| Risk with real site | Saudi Exchange Demo solution |
|---------------------|------------------------------|
| Copyright on logos, images, text | Training replica with **original demo content only** |
| Terms of use / scraping limits | Local HTML file — full control |
| Unstable live data | Fixed demo data for repeatable tests |
| Network dependency | Runs offline on your machine |
| Client demo legal concerns | Clear disclaimer: not official saudiexchange.sa |

**Saudi Exchange Demo is a training replica.**  
It mirrors **common exchange UI patterns** (header, market cards, search, table, news) using **100% fictional companies, news, and numbers** — not copied from the live website.

---

## 2. What We Replicate vs What We Do NOT Copy

### Replicated (safe — generic patterns only)

| Pattern | Demo element | Automation ID |
|---------|--------------|---------------|
| Header + navigation | `#siteHeader`, `#mainNav` | `navHome`, `navMarkets`, etc. |
| Language toggle | `#languageSwitch` | EN / AR switch |
| Company search | `#searchInput`, `#searchButton` | Search flow |
| Market summary cards | `#mainIndexCard`, etc. | 6 indicator cards |
| Market watch table | `#marketTable` | 6-column stock table |
| News / announcements | `#newsGrid`, `#readMoreNews1` | Card + detail panel |
| Error validation | `#errorMessage` | Blank / invalid / special chars |
| Footer links | `#siteFooter` | About, Contact, Privacy, Terms |

### NOT copied (avoids legal issues)

- Official Saudi Exchange logo or trademark artwork
- Real listed company names or live ticker symbols
- Real news headlines or regulatory announcements
- Real images, icons, or proprietary CSS from saudiexchange.sa
- Exact pixel-copy of production HTML

---

## 3. Testing Environment Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                    TESTING ENVIRONMENT (EV)                  │
├─────────────────────────────────────────────────────────────┤
│  Layer 1: Saudi Exchange Demo Page (Replica)               │
│    • saudi-exchange-demo.html                                │
│    • file:// or http://localhost:8765                        │
├─────────────────────────────────────────────────────────────┤
│  Layer 2: Selenium Automation Framework                     │
│    • Java + TestNG + Maven                                   │
│    • Page Objects using demo page IDs                        │
├─────────────────────────────────────────────────────────────┤
│  Layer 3: Jenkins CI                                         │
│    • Smoke / Regression jobs                                 │
│    • Reports → softeware.sameer@gmail.com                    │
├─────────────────────────────────────────────────────────────┤
│  Layer 4: Production UAT (real site — limited)             │
│    • https://www.saudiexchange.sa/                           │
│    • Small smoke suite only                                  │
└─────────────────────────────────────────────────────────────┘
```

---

## 4. Environment Setup

### Option A — Direct file

```
F:\SaudiExchangeAutomation\DemoWebPage\saudi-exchange-demo.html
```

```java
driver.get("file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html");
```

### Option B — Local HTTP server (Jenkins / CI)

```bat
cd F:\SaudiExchangeAutomation\DemoWebPage
python -m http.server 8765
```

URL: `http://localhost:8765/saudi-exchange-demo.html`

---

## 5. Test Data (Fictional)

| Symbol | Company | Valid search |
|--------|---------|--------------|
| SLOG | Saudi Demo Logistics Co. | `SLOG`, `Logistics` |
| MERD | Meridian Energy Demo Ltd. | `MERD`, `Meridian` |
| CORT | Coastal Retail Practice Inc. | `CORT`, `Coastal` |
| TVAL | Tech Valley Sandbox Corp. | `TVAL`, `Tech Valley` |
| HDBK | Horizon Demo Bank | `HDBK`, `Horizon` |

---

## 6. Copyright-Safe Checklist

- [x] Name includes **Demo** — Saudi Exchange **Demo**
- [x] Disclaimer banner on page
- [x] Fictional companies and symbols only
- [x] Synthetic market numbers and news
- [x] No official logo download
- [x] No copy-paste of live site HTML
- [x] Separate local URL from production

---

## 7. Client Presentation Statement

> *"We built a **Saudi Exchange Demo** replica for automation training and regression testing. It uses original fictional content and standard exchange UI patterns. This avoids copying the live saudiexchange.sa website while enabling full smoke, functional, negative, and E2E coverage. Production validation on the real site is limited to a small smoke suite."*

---

## 8. Deliverables

| # | File |
|---|------|
| 1 | `saudi-exchange-demo.html` |
| 2 | `saudi-exchange-demo-screenshot.png` |
| 3 | `Automation_Locators.md` |
| 4 | `Test_Scenarios.md` |
| 5 | `Saudi_Exchange_Testing_Env_Plan.md` |

---

**Version:** 1.1 | **Updated:** 21-Jun-2026 | **Contact:** demo@saudiexchange-demo.test
