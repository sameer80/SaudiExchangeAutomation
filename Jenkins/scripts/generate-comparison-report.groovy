/**
 * Customer-facing failure comparison report (HTML) from TestNG results.
 * Sandbox-safe for Jenkins pipeline (no << operator, no java.io.File).
 */

def defaultDemoInsights() {
    return [
        verifyDemoPageLoads              : [area: 'Homepage', element: 'demoNotice, page title', expected: 'Demo page loads with title "Saudi Exchange Demo"', impact: 'Users cannot access the demo portal'],
        verifyLogoAndNavigation          : [area: 'Branding & Navigation', element: 'logoText, mainNav', expected: 'Logo and main menu visible', impact: 'Site navigation is broken for end users'],
        verifyMarketSummaryCards         : [area: 'Market Summary', element: 'heroTitle, mainIndexCard, marketSummary', expected: 'Hero and market summary cards displayed', impact: 'Market data overview unavailable'],
        verifyValidCompanySearch         : [area: 'Company Search', element: 'searchInput, searchButton, searchResult', expected: 'Search "SLOG" shows company result panel', impact: 'Investors cannot search listed companies'],
        verifyMarketWatchTable           : [area: 'Market Watch', element: 'marketTable, rowSLOG', expected: 'Table with 6 columns and at least 5 rows including SLOG', impact: 'Live market watch data not shown'],
        verifyNewsReadMore               : [area: 'News', element: 'readMoreNews1, newsDetailPanel', expected: 'Read more opens news detail panel', impact: 'News articles cannot be read'],
        verifyLanguageSwitch             : [area: 'Language', element: 'languageSwitch', expected: 'RTL/LTR direction toggles on switch', impact: 'Arabic/English switch broken'],
        verifyFooterDisplayed            : [area: 'Footer', element: 'siteFooter', expected: 'Footer section visible', impact: 'Legal links and contact info missing'],
        verifyBlankSearchShowsError      : [area: 'Validation', element: 'blankSearchTrigger, errorMessage', expected: 'Blank search shows error message', impact: 'Invalid input not handled'],
        verifyInvalidSearchShowsError    : [area: 'Validation', element: 'searchInput, errorMessage', expected: 'Unknown company shows error', impact: 'Bad search data not rejected'],
        verifySpecialCharacterSearchShowsError: [area: 'Validation', element: 'searchInput, errorMessage', expected: 'Special characters show error', impact: 'Security/validation gap on search'],
        tc01_demoHomepageVerification    : [area: 'TC01 Homepage (Demo HTML)', element: 'demoNotice, logoText, mainNav, siteFooter', expected: 'Demo page loads with logo, nav, footer', impact: 'Demo portal homepage broken after code change'],
        tc02_demoNavigationAndMarketData   : [area: 'TC02 Navigation & Market (Demo HTML)', element: 'navMarkets, marketSummary, marketTable', expected: 'Markets navigation and market watch table visible', impact: 'Market data section unavailable on demo page'],
        tc03_demoSearchFlowVerification    : [area: 'TC03 Company Search (Demo HTML)', element: 'searchInput, searchButton, searchResult', expected: 'Search SLOG shows company result', impact: 'Company search broken after HTML change'],
        tc01_liveHomepageVerification      : [area: 'TC01 Homepage (Live Web)', element: 'saudiexchange.sa homepage', expected: 'Live homepage branding and footer visible', impact: 'Live site homepage regression'],
        tc02_liveNavigationAndMarketData   : [area: 'TC02 Navigation (Live Web)', element: 'navigation, market summary', expected: 'Navigation and market data visible', impact: 'Live site market navigation broken'],
        tc03_liveSearchFlowVerification    : [area: 'TC03 Search (Live Web)', element: 'search, Aramco results', expected: 'Aramco search returns results', impact: 'Live site company search broken']
    ]
}

def escapeHtml(String text) {
    if (text == null) return ''
    return text.replace('&', '&amp;').replace('<', '&lt;').replace('>', '&gt;').replace('"', '&quot;')
}

def parseExpectedActual(String message) {
    def expected = ''
    def actual = ''
    def detail = message ?: ''
    def matcher = (detail =~ /expected\s*\[([^\]]*)\]\s*but found\s*\[([^\]]*)\]/)
    if (matcher.find()) {
        expected = matcher.group(1)
        actual = matcher.group(2)
    } else {
        def eqMatcher = (detail =~ /expected\s*\[([^\]]*)\]\s*but got\s*\[([^\]]*)\]/)
        if (eqMatcher.find()) {
            expected = eqMatcher.group(1)
            actual = eqMatcher.group(2)
        }
    }
    return [expected: expected, actual: actual, detail: detail]
}

def parseFailures(String xml, Map insights) {
    def failures = []
    def methodPattern = /<test-method(?![^>]*is-config="true")[^>]*status="FAIL"[^>]*name="([^"]+)"(?:[^>]*description="([^"]*)")?[^>]*>([\s\S]*?)<\/test-method>/
    def matcher = (xml =~ methodPattern)
    while (matcher.find()) {
        def name = matcher.group(1)
        def description = matcher.group(2) ?: name
        def body = matcher.group(3)
        def message = ''
        def msgMatcher = (body =~ /<message>([\s\S]*?)<\/message>/)
        if (msgMatcher.find()) {
            message = msgMatcher.group(1).trim()
        } else {
            def shortMatcher = (body =~ /<short-message>([\s\S]*?)<\/short-message>/)
            if (shortMatcher.find()) message = shortMatcher.group(1).trim()
        }
        message = message.replaceAll(/<!\[CDATA\[|\]\]>/, '')
        def parsed = parseExpectedActual(message)
        def meta = insights[name] ?: [area: 'Automation Check', element: 'N/A', expected: description, impact: 'Quality gate blocked — release not safe']
        failures.add([
            name       : name,
            description: description,
            area       : meta.area,
            element    : meta.element,
            expected   : parsed.expected ?: meta.expected,
            actual     : parsed.actual ?: 'Condition not met (see detail)',
            detail     : parsed.detail,
            impact     : meta.impact
        ])
    }
    return failures
}

def buildRowsHtml(boolean allPass, int total, List failures) {
    def rowsHtml = ''
    if (allPass) {
        rowsHtml = rowsHtml + """
        <tr class="pass-row">
          <td colspan="5"><strong>All ${total} automated checks passed.</strong> Demo page matches expected behaviour.</td>
        </tr>"""
    } else {
        failures.each { f ->
            rowsHtml = rowsHtml + """
        <tr class="fail-row">
          <td><strong>${escapeHtml(f.area)}</strong><br/><span class="muted">${escapeHtml(f.name)}</span></td>
          <td class="expected">${escapeHtml(f.expected)}</td>
          <td class="actual">${escapeHtml(f.actual)}</td>
          <td><span class="badge fail">FAILED</span><br/><small>${escapeHtml(f.detail)}</small></td>
          <td>${escapeHtml(f.impact)}<br/><small class="muted">Element: ${escapeHtml(f.element)}</small></td>
        </tr>
        <tr class="shot-row"><td colspan="5"><span class="muted">See Extent HTML Report on this build for failure screenshot.</span></td></tr>"""
        }
    }
    return rowsHtml
}

def buildExecutiveSummary(boolean allPass, int failed, int total) {
    if (allPass) {
        return ''
    }
    return """
    <div class="section">
      <h2>Why did it fail? (Executive summary)</h2>
      <p>After the latest code change, <strong>${failed} of ${total}</strong> automated quality checks did not match expected behaviour.
      The comparison below shows what the system <em>expected</em> versus what was <em>actually observed</em> in the browser.</p>
      <div class="compare-grid">
        <div class="compare-box before">
          <strong>&#10004; Expected (Before change)</strong>
          <p>All UI elements respond correctly — search, navigation, market data, and validation work as designed.</p>
        </div>
        <div class="compare-box after">
          <strong>&#10008; Actual (After change)</strong>
          <p>${failed} check(s) failed. A page element may have been renamed, removed, or broken (e.g. <code>searchButton</code> ID changed).</p>
        </div>
      </div>
    </div>"""
}

def buildHtml(Map stats, List failures, String demoUrl, String buildNumber) {
    def passed = stats.passed.toInteger()
    def failed = stats.failed.toInteger()
    def total = stats.total.toInteger()
    def allPass = failed == 0
    def statusClass = allPass ? 'pass' : 'fail'
    def statusText = allPass ? 'ALL CHECKS PASSED' : 'REGRESSION DETECTED — ACTION REQUIRED'
    def statusIcon = allPass ? '&#10004;' : '&#10008;'
    def rowsHtml = buildRowsHtml(allPass, total, failures)
    def executiveSummary = buildExecutiveSummary(allPass, failed, total)
    def timestamp = new Date().format('dd-MMM-yyyy HH:mm:ss')

    return """<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
  <title>Saudi Exchange — Customer Comparison Report</title>
  <style>
    * { box-sizing: border-box; }
    body { font-family: 'Segoe UI', Tahoma, sans-serif; margin: 0; background: #f0f4f8; color: #1a2b3c; }
    .header { background: linear-gradient(135deg, #0d4f3c 0%, #1a7a5e 100%); color: #fff; padding: 28px 40px; }
    .header h1 { margin: 0 0 8px; font-size: 1.75rem; }
    .header p { margin: 0; opacity: 0.9; }
    .banner { margin: 24px 40px; padding: 20px 28px; border-radius: 12px; font-size: 1.25rem; font-weight: 700; text-align: center; }
    .banner.pass { background: #d4edda; color: #155724; border: 2px solid #28a745; }
    .banner.fail { background: #f8d7da; color: #721c24; border: 2px solid #dc3545; }
    .container { max-width: 1200px; margin: 0 auto 40px; padding: 0 24px; }
    .cards { display: grid; grid-template-columns: repeat(auto-fit, minmax(160px, 1fr)); gap: 16px; margin-bottom: 28px; }
    .card { background: #fff; border-radius: 10px; padding: 18px; text-align: center; box-shadow: 0 2px 8px rgba(0,0,0,0.08); }
    .card .num { font-size: 2rem; font-weight: 700; }
    .card .lbl { font-size: 0.85rem; color: #666; margin-top: 4px; }
    .card.pass .num { color: #28a745; }
    .card.fail .num { color: #dc3545; }
    .section { background: #fff; border-radius: 12px; padding: 24px; margin-bottom: 24px; box-shadow: 0 2px 12px rgba(0,0,0,0.06); }
    .section h2 { margin-top: 0; color: #0d4f3c; border-bottom: 2px solid #e8f5e9; padding-bottom: 10px; }
    table { width: 100%; border-collapse: collapse; font-size: 0.92rem; }
    th { background: #0d4f3c; color: #fff; padding: 12px 10px; text-align: left; }
    td { padding: 12px 10px; border-bottom: 1px solid #eee; vertical-align: top; }
    .expected { background: #e8f5e9; color: #1b5e20; font-weight: 600; }
    .actual { background: #ffebee; color: #b71c1c; font-weight: 600; }
    .badge { display: inline-block; padding: 4px 10px; border-radius: 20px; font-size: 0.75rem; font-weight: 700; }
    .badge.fail { background: #dc3545; color: #fff; }
    .muted { color: #777; font-size: 0.82rem; }
    .compare-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 20px; }
    .compare-box { padding: 16px; border-radius: 8px; }
    .compare-box.before { background: #e8f5e9; border-left: 4px solid #28a745; }
    .compare-box.after { background: #ffebee; border-left: 4px solid #dc3545; }
    .footer { text-align: center; padding: 20px; color: #666; font-size: 0.85rem; }
  </style>
</head>
<body>
  <div class="header">
    <h1>Saudi Exchange Automation — Customer Comparison Report</h1>
    <p>Expected vs Actual · Generated ${timestamp}</p>
    <p>Demo page: ${escapeHtml(demoUrl)}</p>
  </div>
  <div class="banner ${statusClass}">${statusIcon} ${statusText}</div>
  <div class="container">
    <div class="cards">
      <div class="card"><div class="num">${total}</div><div class="lbl">Total Checks</div></div>
      <div class="card pass"><div class="num">${passed}</div><div class="lbl">Passed</div></div>
      <div class="card fail"><div class="num">${failed}</div><div class="lbl">Failed</div></div>
      <div class="card"><div class="num">${stats.passPct}%</div><div class="lbl">Pass Rate</div></div>
    </div>
    ${executiveSummary}
    <div class="section">
      <h2>Detailed Comparison — Expected vs Actual</h2>
      <table>
        <thead>
          <tr>
            <th>Test Area</th>
            <th>Expected</th>
            <th>Actual (Observed)</th>
            <th>Result</th>
            <th>Business Impact</th>
          </tr>
        </thead>
        <tbody>${rowsHtml}</tbody>
      </table>
    </div>
    <div class="section">
      <h2>What this proves to stakeholders</h2>
      <ul>
        <li><strong>Instant detection</strong> — broken HTML/locators are caught within minutes of a Git push.</li>
        <li><strong>Clear evidence</strong> — side-by-side expected vs actual for audit and client review.</li>
        <li><strong>Release gate</strong> — failed builds block silent regressions from reaching users.</li>
      </ul>
    </div>
  </div>
  <div class="footer">Saudi Exchange Automation Framework · Jenkins Build #${buildNumber}</div>
</body>
</html>"""
}

def writeComparisonReport(String outputPath, String demoUrl) {
    def resultsFile = 'Automation_Framework/Source_Code/target/surefire-reports/testng-results.xml'
    def insights = defaultDemoInsights()
    def demoPageUrl = demoUrl ?: 'file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html'
    def buildNumber = env.BUILD_NUMBER ?: 'local'

    if (!fileExists(resultsFile)) {
        writeFile file: outputPath, text: '<html><body><h1>No test results found</h1></body></html>'
        return
    }

    def xml = readFile(resultsFile)
    def total = (xml =~ /total="(\d+)"/).find() ? (xml =~ /total="(\d+)"/)[0][1] : '0'
    def passed = (xml =~ /passed="(\d+)"/).find() ? (xml =~ /passed="(\d+)"/)[0][1] : '0'
    def failed = (xml =~ /failed="(\d+)"/).find() ? (xml =~ /failed="(\d+)"/)[0][1] : '0'
    def passPct = total.toInteger() == 0 ? 0 : Math.round((passed.toDouble() / total.toDouble()) * 10000) / 100

    def stats = [total: total, passed: passed, failed: failed, passPct: passPct]
    def failures = parseFailures(xml, insights)
    def html = buildHtml(stats, failures, demoPageUrl, buildNumber)
    writeFile file: outputPath, text: html
}

return this
