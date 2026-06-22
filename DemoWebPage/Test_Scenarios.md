# Test Scenarios — Saudi Exchange Demo Page

**Page:** `DemoWebPage/saudi-exchange-demo.html`  
**Brand:** Saudi Exchange Demo (copyright-safe training replica)  
**Purpose:** Automation practice (smoke, functional, negative, UI, E2E)

---

## Positive Test Scenarios

| ID | Scenario | Steps | Expected Result |
|----|----------|-------|-----------------|
| POS-01 | Page loads successfully | Open demo HTML in browser | Page title, header, hero, and footer are visible |
| POS-02 | Demo banner displayed | Verify `#demoNotice` | Banner text confirms training/demo usage |
| POS-03 | Navigation menu visible | Verify `#mainNav` links | Home, Markets, Companies, Market Watch, News, Testing links present |
| POS-04 | Hero section content | Verify `#heroTitle`, `#heroSubtitle` | Hero text and CTA button displayed |
| POS-05 | Hero CTA scroll | Click `#heroCtaButton` | Page scrolls to Market Summary section |
| POS-06 | Market summary cards | Verify all 6 cards under `#marketSummaryCards` | Main Index, Volume, Value, Trades, Gainers, Losers visible |
| POS-07 | Main index value | Read `#mainIndexValue` | Numeric index value displayed (e.g. 12,458.32) |
| POS-08 | Valid search by symbol | Enter `SLOG` in `#searchInput`, click `#searchButton` | `#searchResult` visible with company details |
| POS-09 | Valid search by name | Enter `Meridian` in `#searchInput`, click Search | Result shows MERD company details |
| POS-10 | Search via Enter key | Type `HDBK`, press Enter | Valid result displayed |
| POS-11 | Header quick search | Click `#headerSearchToggle`, enter `CORT`, click `#headerSearchBtn` | Search result shown; page scrolls to company search |
| POS-12 | Market table structure | Verify `#marketTable` headers | 6 columns: Company, Symbol, Price, Change %, Volume, Status |
| POS-13 | Market table row count | Count `#marketTableBody tr` | At least 5 demo rows present |
| POS-14 | Row data validation | Verify `#rowSLOG` cells | SLOG row contains price and Open status |
| POS-15 | News cards visible | Verify `#newsCard1`, `#newsCard2`, `#newsCard3` | Three news/announcement cards displayed |
| POS-16 | Read more news | Click `#readMoreNews1` | `#newsDetailPanel` shows expanded article content |
| POS-17 | Read more announcement | Click `#readMoreAnnouncement1` | Detail panel updates with announcement text |
| POS-18 | Language switch EN → AR | Click `#languageSwitch` | Page switches to Arabic (`dir="rtl"`), logo text changes |
| POS-19 | Language switch AR → EN | Click `#languageSwitch` again | Page returns to English (`dir="ltr"`) |
| POS-20 | Footer links present | Verify `#footerAboutLink`, `#footerContactEmail`, `#footerPrivacyLink`, `#footerTermsLink` | All footer sections accessible |
| POS-21 | Responsive header | Resize browser to mobile width | Header, nav, and actions remain usable |
| POS-22 | Active nav state | Click `#navMarkets` | Markets link receives `active` class |
| POS-23 | Market status bar | Verify `#marketStatusText` | Market status text displayed in top bar |
| POS-24 | Gainers/Losers styling | Verify `#gainersValue`, `#losersValue` | Gainers green, losers red styling applied |
| POS-25 | Clear validation messages | Run negative validation, click `#clearValidationBtn` | Validation area reset to default text |

---

## Negative Test Scenarios

| ID | Scenario | Steps | Expected Result |
|----|----------|-------|-----------------|
| NEG-01 | Blank search | Leave `#searchInput` empty, click `#searchButton` | `#errorMessage` visible with blank search error |
| NEG-02 | Blank search trigger | Click `#blankSearchTrigger` | Error message displayed for empty search |
| NEG-03 | Invalid company name | Enter `XYZ_UNKNOWN_999`, click Search | Error: no matching company found |
| NEG-04 | Special characters in search | Enter `@#$%^` in `#searchInput`, click Search | Special character validation error shown |
| NEG-05 | Long text input in search | Enter 121+ characters in `#searchInput`, click Search | Long text validation error shown |
| NEG-06 | Whitespace-only search | Enter spaces only, click Search | Treated as blank; error message shown |
| NEG-07 | Invalid company field test | Enter unknown value in `#invalidCompanyInput`, click `#runNegativeValidationBtn` | Validation box reports no match |
| NEG-08 | Special chars negative field | Enter `@#$` in `#specialCharsInput`, run validation | Special character validation triggered message |
| NEG-09 | Long text negative field | Paste 150+ chars in `#longTextInput`, run validation | Long text validation triggered message |
| NEG-10 | Disabled button | Verify `#disabledActionButton` | Button is disabled and not clickable |
| NEG-11 | Disabled button click attempt | Try clicking disabled button via automation | No action performed; remains disabled |
| NEG-12 | Error message hidden after valid search | Trigger error, then search `SLOG` | `#errorMessage` hidden; `#searchResult` visible |
| NEG-13 | Case-insensitive invalid search | Search `zzzzinvalid` | Invalid company error displayed |
| NEG-14 | Partial invalid symbol | Search `DES` (partial, no exact match) | Invalid company error unless partial name matches |
| NEG-15 | SQL injection style input | Enter `' OR '1'='1` in search | Treated as invalid/special chars; no result |
| NEG-16 | XSS-style input | Enter `<script>alert(1)</script>` | Special chars blocked; no script execution |
| NEG-17 | Empty negative validation | Click `#runNegativeValidationBtn` without filling fields | Message: no negative conditions detected |
| NEG-18 | Header search empty | Open header search, click `#headerSearchBtn` with empty input | Blank search error on main search area |
| NEG-19 | Multiple rapid searches | Submit invalid then valid searches quickly | UI shows correct final state without stale errors |
| NEG-20 | Closed status row | Verify `#rowTVAL` status badge | Row shows Closed status for negative/status tests |

---

## Suggested Test Suite Mapping

| Suite | Scenario IDs |
|-------|----------------|
| Smoke | POS-01, POS-03, POS-06, POS-08, POS-12, POS-20 |
| Functional | POS-05, POS-09, POS-11, POS-16, POS-18, POS-22 |
| Negative | NEG-01 to NEG-12 |
| Regression | All POS + NEG-01 to NEG-20 |
| UI | POS-02, POS-04, POS-21, POS-24 |
| E2E | POS-01 → POS-08 → POS-16 → NEG-01 → POS-25 |

---

## Sample Test Data

| Type | Input | Expected |
|------|-------|----------|
| Valid symbol | `SLOG` | Saudi Demo Logistics Co. |
| Valid symbol | `MERD` | Meridian Energy Demo Ltd. |
| Valid name | `Horizon Demo Bank` | HDBK symbol |
| Invalid | `NOTACOMPANY` | Error message |
| Special chars | `@@@` | Special character error |
| Long text | 121+ `A` characters | Length error |
| Blank | `` (empty) | Blank search error |
