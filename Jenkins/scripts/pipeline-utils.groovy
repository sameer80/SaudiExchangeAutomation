/**
 * Shared pipeline helpers for Saudi Exchange automation jobs.
 */
def resolveSuiteFile(String suite) {
    def suites = [
        'master'     : 'src/test/resources/testng-master.xml',
        'smoke'      : '../Config/testng-smoke.xml',
        'demo-smoke'       : '../Config/testng-demo-smoke.xml',
        'demo-client-3'    : '../Config/testng-demo-client-3-scenarios.xml',
        'client-live-demo' : '../Config/testng-client-live-demo.xml',
        'sanity'     : '../Config/testng-sanity.xml',
        'regression' : '../Config/testng-regression.xml',
        'e2e'        : '../Config/testng-e2e.xml',
        'negative'   : '../Config/testng-negative.xml'
    ]
    return suites.get(suite, suites['smoke'])
}

def resolveEnvironment(String env) {
    def map = [
        'QA'         : 'qa',
        'UAT'        : 'uat',
        'Production' : 'prod'
    ]
    return map.get(env, 'qa')
}

def defaultDemoPageUrl() {
    return 'file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html'
}

def resolveDemoPageUrl(String overrideUrl) {
    def url = overrideUrl?.trim()
    return url ? url : defaultDemoPageUrl()
}

def runMavenTests(Map args) {
    def suiteFile = resolveSuiteFile(args.suite)
    def environmentName = resolveEnvironment(args.environment)
    def demoUrl = args.demoBaseUrl ?: ''
    if (args.suite == 'demo-smoke') {
        demoUrl = resolveDemoPageUrl(demoUrl)
    }
    if (args.suite == 'demo-client-3') {
        demoUrl = resolveDemoPageUrl(demoUrl)
    }
    def mavenArgs = "clean test -DsuiteXmlFile=${suiteFile} -Dbrowser=${args.browser} -Dheadless=${args.headless} -Denvironment=${environmentName} -DprojectRoot=${env.WORKSPACE} -Dretry.count=${args.retryCount}"
    if (args.suite == 'client-live-demo' && !args.headless) {
        mavenArgs += " -Ddemo.show.steps=true -Ddemo.show.alerts=false -Ddemo.step.pause.ms=3000"
    }
    if ((args.suite == 'demo-client-3' || args.suite == 'demo-smoke') && !args.headless) {
        mavenArgs += " -Ddemo.show.steps=true -Ddemo.show.alerts=false -Ddemo.step.pause.ms=3000"
    }
    if (demoUrl) {
        mavenArgs += " -Ddemo.base.url=${demoUrl}"
    }

    dir('Automation_Framework/Source_Code') {
        if (isUnix()) {
            sh "mvn ${mavenArgs}"
        } else {
            bat "mvn ${mavenArgs}"
        }
    }
}

def verifyUatDemoPage(String demoUrl) {
    demoUrl = resolveDemoPageUrl(demoUrl)
    if (demoUrl.startsWith('file://')) {
        echo "Local demo HTML page: ${demoUrl}"
        return
    }
    if (isUnix()) {
        sh "curl -f -I \"${demoUrl}\" || exit 1"
    } else {
        bat "powershell -Command \"try { $r=Invoke-WebRequest -Uri '${demoUrl}' -UseBasicParsing -TimeoutSec 30; if($r.StatusCode -ge 400){ exit 1 } } catch { exit 1 }\""
    }
}

def publishReports() {
    junit allowEmptyResults: true, testResults: 'Automation_Framework/Source_Code/target/surefire-reports/*.xml'

    publishHTML(target: [
        allowMissing         : true,
        alwaysLinkToLastBuild: true,
        keepAll              : true,
        reportDir            : 'Automation_Framework/Reports',
        reportFiles          : '*.html',
        reportName           : 'Extent HTML Report'
    ])

    publishHTML(target: [
        allowMissing         : true,
        alwaysLinkToLastBuild: true,
        keepAll              : true,
        reportDir            : 'Automation_Framework/Source_Code/target/surefire-reports',
        reportFiles          : 'index.html',
        reportName           : 'TestNG Report'
    ])

    archiveArtifacts artifacts: [
        'Automation_Framework/Reports/**/*.html',
        'Automation_Framework/Reports/Screenshots/**/*.png',
        'Automation_Framework/Source_Code/target/surefire-reports/**/*',
        'Final_Report/Jenkins_Execution_Summary.txt',
        'Final_Report/Customer_Comparison_Report.html'
    ].join(','), allowEmptyArchive: true, fingerprint: true
}

def generateExecutionSummary(String demoUrl = '') {
    def summaryFile = "${env.WORKSPACE}/Final_Report/Jenkins_Execution_Summary.txt"
    def comparisonFile = "${env.WORKSPACE}/Final_Report/Customer_Comparison_Report.html"
    dir('Automation_Framework/Source_Code') {
        def parser = load "${env.WORKSPACE}/Jenkins/scripts/parse-test-results.groovy"
        parser.writeSummary(summaryFile)
    }
    try {
        def comparison = load "${env.WORKSPACE}/Jenkins/scripts/generate-comparison-report.groovy"
        comparison.writeComparisonReport(comparisonFile, demoUrl)
        publishHTML(target: [
            allowMissing         : true,
            alwaysLinkToLastBuild: true,
            keepAll              : true,
            reportDir            : 'Final_Report',
            reportFiles          : 'Customer_Comparison_Report.html',
            reportName           : 'Customer Comparison Report'
        ])
    } catch (Exception ex) {
        echo "Warning: could not publish Customer Comparison Report: ${ex.message}"
    }
}

def sendExecutionEmail(String status) {
    def summary = ''
    try {
        summary = readFile("${env.WORKSPACE}/Final_Report/Jenkins_Execution_Summary.txt")
    } catch (ignored) {
        summary = 'Execution summary not available.'
    }

    emailext(
        subject: "[${status}] Saudi Exchange Automation - Build #${env.BUILD_NUMBER}",
        body: """
        <h2>Saudi Exchange Automation Execution Summary</h2>
        <p><b>Build:</b> #${env.BUILD_NUMBER}</p>
        <p><b>Status:</b> ${status}</p>
        <p><b>Job:</b> ${env.JOB_NAME}</p>
        <p><b>Environment:</b> ${params.ENVIRONMENT ?: 'N/A'}</p>
        <p><b>Browser:</b> ${params.BROWSER ?: 'chrome'}</p>
        <p><b>Build URL:</b> <a href="${env.BUILD_URL}">${env.BUILD_URL}</a></p>
        <p><b>Customer Comparison Report (Expected vs Actual):</b>
           <a href="${env.BUILD_URL}Customer_20Comparison_20Report/">Open Comparison Report</a></p>
        <p><b>Extent Report:</b> <a href="${env.BUILD_URL}Extent_20HTML_20Report/">Open Report</a></p>
        <pre>${summary}</pre>
        """.stripIndent(),
        mimeType: 'text/html',
        to: "${env.REPORT_EMAIL ?: 'softeware.sameer@gmail.com'}"
    )
}

return this
