# Automation Locators — Saudi Exchange Demo Page

**Page:** `DemoWebPage/saudi-exchange-demo.html`  
**Brand:** Saudi Exchange Demo (fictional training replica)  
**Base URL (local):** `file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html`

---

## Recommended Locator Strategy

| Priority | Strategy | Example |
|----------|----------|---------|
| 1 | ID | `By.id("searchInput")` |
| 2 | CSS selector | `By.cssSelector("#marketTable tbody tr")` |
| 3 | Link text | `By.linkText("Markets")` |
| 4 | XPath | Use only when ID/CSS is insufficient |

---

## Header & Navigation

| Element | ID | Selenium (Java) |
|---------|-----|-----------------|
| Demo notice banner | `demoNotice` | `driver.findElement(By.id("demoNotice"))` |
| Site header | `siteHeader` | `driver.findElement(By.id("siteHeader"))` |
| Logo text | `logoText` | `driver.findElement(By.id("logoText"))` |
| Main navigation | `mainNav` | `driver.findElement(By.id("mainNav"))` |
| Home nav link | `navHome` | `driver.findElement(By.id("navHome"))` |
| Markets nav link | `navMarkets` | `driver.findElement(By.id("navMarkets"))` |
| Companies nav link | `navCompanies` | `driver.findElement(By.id("navCompanies"))` |
| Market Watch nav link | `navMarketWatch` | `driver.findElement(By.id("navMarketWatch"))` |
| News nav link | `navNews` | `driver.findElement(By.id("navNews"))` |
| Testing nav link | `navTesting` | `driver.findElement(By.id("navTesting"))` |
| Language switch | `languageSwitch` | `driver.findElement(By.id("languageSwitch"))` |
| Header search toggle | `headerSearchToggle` | `driver.findElement(By.id("headerSearchToggle"))` |
| Header search box | `headerSearchBox` | `driver.findElement(By.id("headerSearchBox"))` |
| Header search input | `headerSearchInput` | `driver.findElement(By.id("headerSearchInput"))` |
| Header search button | `headerSearchBtn` | `driver.findElement(By.id("headerSearchBtn"))` |
| Market status text | `marketStatusText` | `driver.findElement(By.id("marketStatusText"))` |
| Last updated label | `lastUpdated` | `driver.findElement(By.id("lastUpdated"))` |

---

## Hero / Banner

| Element | ID | Selenium (Java) |
|---------|-----|-----------------|
| Home banner section | `homeBanner` | `driver.findElement(By.id("homeBanner"))` |
| Hero title | `heroTitle` | `driver.findElement(By.id("heroTitle"))` |
| Hero subtitle | `heroSubtitle` | `driver.findElement(By.id("heroSubtitle"))` |
| Hero CTA button | `heroCtaButton` | `driver.findElement(By.id("heroCtaButton"))` |
| Hero market summary | `heroMarketSummary` | `driver.findElement(By.id("heroMarketSummary"))` |
| Hero index value | `heroIndexValue` | `driver.findElement(By.id("heroIndexValue"))` |
| Hero index change | `heroIndexChange` | `driver.findElement(By.id("heroIndexChange"))` |

---

## Market Summary Cards

| Element | ID | Selenium (Java) |
|---------|-----|-----------------|
| Market summary section | `marketSummary` | `driver.findElement(By.id("marketSummary"))` |
| Summary cards container | `marketSummaryCards` | `driver.findElement(By.id("marketSummaryCards"))` |
| Main Index card | `mainIndexCard` | `driver.findElement(By.id("mainIndexCard"))` |
| Main Index value | `mainIndexValue` | `driver.findElement(By.id("mainIndexValue"))` |
| Main Index change | `mainIndexChange` | `driver.findElement(By.id("mainIndexChange"))` |
| Market Volume card | `marketVolumeCard` | `driver.findElement(By.id("marketVolumeCard"))` |
| Market Volume value | `marketVolumeValue` | `driver.findElement(By.id("marketVolumeValue"))` |
| Value Traded card | `valueTradedCard` | `driver.findElement(By.id("valueTradedCard"))` |
| Value Traded value | `valueTradedValue` | `driver.findElement(By.id("valueTradedValue"))` |
| Number of Trades card | `tradesCountCard` | `driver.findElement(By.id("tradesCountCard"))` |
| Trades count value | `tradesCountValue` | `driver.findElement(By.id("tradesCountValue"))` |
| Gainers card | `gainersCard` | `driver.findElement(By.id("gainersCard"))` |
| Gainers value | `gainersValue` | `driver.findElement(By.id("gainersValue"))` |
| Losers card | `losersCard` | `driver.findElement(By.id("losersCard"))` |
| Losers value | `losersValue` | `driver.findElement(By.id("losersValue"))` |

---

## Company Search

| Element | ID | Selenium (Java) |
|---------|-----|-----------------|
| Company search section | `companySearch` | `driver.findElement(By.id("companySearch"))` |
| Search input | `searchInput` | `driver.findElement(By.id("searchInput"))` |
| Search button | `searchButton` | `driver.findElement(By.id("searchButton"))` |
| Error message | `errorMessage` | `driver.findElement(By.id("errorMessage"))` |
| Search result panel | `searchResult` | `driver.findElement(By.id("searchResult"))` |
| Result company name | `searchResultCompany` | `driver.findElement(By.id("searchResultCompany"))` |
| Result symbol | `searchResultSymbol` | `driver.findElement(By.id("searchResultSymbol"))` |
| Result price | `searchResultPrice` | `driver.findElement(By.id("searchResultPrice"))` |

---

## Market Watch Table

| Element | ID | Selenium (Java) |
|---------|-----|-----------------|
| Market watch section | `marketWatch` | `driver.findElement(By.id("marketWatch"))` |
| Market table | `marketTable` | `driver.findElement(By.id("marketTable"))` |
| Table body | `marketTableBody` | `driver.findElement(By.id("marketTableBody"))` |
| SLOG row | `rowSLOG` | `driver.findElement(By.id("rowSLOG"))` |
| MERD row | `rowMERD` | `driver.findElement(By.id("rowMERD"))` |
| CORT row | `rowCORT` | `driver.findElement(By.id("rowCORT"))` |
| TVAL row | `rowTVAL` | `driver.findElement(By.id("rowTVAL"))` |
| HDBK row | `rowHDBK` | `driver.findElement(By.id("rowHDBK"))` |

**Table row CSS examples:**
- All rows: `#marketTable tbody tr`
- Row by symbol: `#marketTable tbody tr td:nth-child(2)` (filter in code)

---

## News & Announcements

| Element | ID | Selenium (Java) |
|---------|-----|-----------------|
| News section | `newsSection` | `driver.findElement(By.id("newsSection"))` |
| News grid | `newsGrid` | `driver.findElement(By.id("newsGrid"))` |
| News card 1 | `newsCard1` | `driver.findElement(By.id("newsCard1"))` |
| Read more news 1 | `readMoreNews1` | `driver.findElement(By.id("readMoreNews1"))` |
| Announcement read more | `readMoreAnnouncement1` | `driver.findElement(By.id("readMoreAnnouncement1"))` |
| Read more news 2 | `readMoreNews2` | `driver.findElement(By.id("readMoreNews2"))` |
| News detail panel | `newsDetailPanel` | `driver.findElement(By.id("newsDetailPanel"))` |
| News detail title | `newsDetailTitle` | `driver.findElement(By.id("newsDetailTitle"))` |
| News detail body | `newsDetailBody` | `driver.findElement(By.id("newsDetailBody"))` |

---

## Negative Testing Elements

| Element | ID | Selenium (Java) |
|---------|-----|-----------------|
| Negative testing section | `negativeTesting` | `driver.findElement(By.id("negativeTesting"))` |
| Blank search trigger | `blankSearchTrigger` | `driver.findElement(By.id("blankSearchTrigger"))` |
| Invalid company input | `invalidCompanyInput` | `driver.findElement(By.id("invalidCompanyInput"))` |
| Special characters input | `specialCharsInput` | `driver.findElement(By.id("specialCharsInput"))` |
| Long text input | `longTextInput` | `driver.findElement(By.id("longTextInput"))` |
| Disabled button | `disabledActionButton` | `driver.findElement(By.id("disabledActionButton"))` |
| Validation message box | `validationMessageBox` | `driver.findElement(By.id("validationMessageBox"))` |
| Run negative validation | `runNegativeValidationBtn` | `driver.findElement(By.id("runNegativeValidationBtn"))` |
| Clear validation | `clearValidationBtn` | `driver.findElement(By.id("clearValidationBtn"))` |

---

## Footer

| Element | ID | Selenium (Java) |
|---------|-----|-----------------|
| Site footer | `siteFooter` | `driver.findElement(By.id("siteFooter"))` |
| About link | `footerAboutLink` | `driver.findElement(By.id("footerAboutLink"))` |
| Contact email | `footerContactEmail` | `driver.findElement(By.id("footerContactEmail"))` |
| Privacy link | `footerPrivacyLink` | `driver.findElement(By.id("footerPrivacyLink"))` |
| Terms link | `footerTermsLink` | `driver.findElement(By.id("footerTermsLink"))` |
| Copyright text | `footerCopyright` | `driver.findElement(By.id("footerCopyright"))` |

---

## Useful CSS Selectors

```java
// Active navigation link
driver.findElement(By.cssSelector("#mainNav a.active"));

// All summary cards
driver.findElements(By.cssSelector("#marketSummaryCards .summary-card"));

// Table headers
driver.findElements(By.cssSelector("#marketTable thead th"));

// Visible error message
driver.findElement(By.cssSelector("#errorMessage.visible"));

// Open status badges
driver.findElements(By.cssSelector("#marketTable .status-open"));
```

---

## Page Object Mapping Suggestion

| Page Object Class | Section IDs |
|-------------------|-------------|
| `DemoHeaderPage` | `siteHeader`, `mainNav`, `languageSwitch`, `headerSearchToggle` |
| `DemoHomePage` | `homeBanner`, `marketSummary`, `mainIndexCard` |
| `DemoSearchPage` | `searchInput`, `searchButton`, `errorMessage`, `searchResult` |
| `DemoMarketWatchPage` | `marketTable`, `marketTableBody` |
| `DemoNewsPage` | `newsGrid`, `readMoreNews1`, `newsDetailPanel` |
| `DemoNegativeTestPage` | `negativeTesting`, `invalidCompanyInput`, `validationMessageBox` |
| `DemoFooterPage` | `siteFooter`, `footerAboutLink`, `footerTermsLink` |
