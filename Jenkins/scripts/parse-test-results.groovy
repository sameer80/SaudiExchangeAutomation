def writeSummary(String outputPath) {
    def resultsFile = 'target/surefire-reports/testng-results.xml'
    if (!fileExists(resultsFile)) {
        writeFile file: outputPath, text: "No TestNG results found.\n"
        return
    }

    def xml = readFile(resultsFile)
    def total = (xml =~ /total="(\d+)"/).find() ? (xml =~ /total="(\d+)"/)[0][1] : '0'
    def passed = (xml =~ /passed="(\d+)"/).find() ? (xml =~ /passed="(\d+)"/)[0][1] : '0'
    def failed = (xml =~ /failed="(\d+)"/).find() ? (xml =~ /failed="(\d+)"/)[0][1] : '0'
    def skipped = (xml =~ /skipped="(\d+)"/).find() ? (xml =~ /skipped="(\d+)"/)[0][1] : '0'
    def passPct = total.toInteger() == 0 ? 0 : Math.round((passed.toDouble() / total.toDouble()) * 10000) / 100

    def failureLines = ''
    if (failed.toInteger() > 0) {
        def methodPattern = /<test-method(?![^>]*is-config="true")[^>]*status="FAIL"[^>]*name="([^"]+)"(?:[^>]*description="([^"]*)")?[^>]*>[\s\S]*?<\/test-method>/
        def matcher = (xml =~ methodPattern)
        while (matcher.find()) {
            def name = matcher.group(1)
            def desc = matcher.group(2) ?: name
            failureLines += "  - ${desc} (${name})\n"
        }
        failureLines = "\nFailed Tests:\n${failureLines}\nSee Customer_Comparison_Report.html for Expected vs Actual details.\n"
    }

    def content = """Saudi Exchange Automation - Execution Summary
=========================================
Execution Time : ${new Date()}
Total Tests    : ${total}
Passed         : ${passed}
Failed         : ${failed}
Skipped        : ${skipped}
Pass Percentage: ${passPct}%
${failureLines}"""
    writeFile file: outputPath, text: content
}

return this
