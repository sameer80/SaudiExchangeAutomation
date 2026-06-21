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

    def content = """Saudi Exchange Automation - Execution Summary
=========================================
Execution Time : ${new Date()}
Total Tests    : ${total}
Passed         : ${passed}
Failed         : ${failed}
Skipped        : ${skipped}
Pass Percentage: ${passPct}%
"""
    writeFile file: outputPath, text: content
}

return this
