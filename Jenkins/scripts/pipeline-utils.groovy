/**
 * Shared pipeline helpers for Saudi Exchange automation jobs.
 */
def resolveSuiteFile(String suite) {
    def suites = [
        'master'    : 'src/test/resources/testng-master.xml',
        'smoke'     : '../../Config/testng-smoke.xml',
        'sanity'    : '../../Config/testng-sanity.xml',
        'regression': '../../Config/testng-regression.xml',
        'e2e'       : '../../Config/testng-e2e.xml',
        'negative'  : '../../Config/testng-negative.xml'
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

def runMavenTests(Map args) {
    def suiteFile = resolveSuiteFile(args.suite)
    def environmentName = resolveEnvironment(args.environment)
    def mavenArgs = "clean test -DsuiteXmlFile=${suiteFile} -Dbrowser=${args.browser} -Dheadless=${args.headless} -Denvironment=${environmentName} -DprojectRoot=${env.WORKSPACE} -Dretry.count=${args.retryCount}"

    dir('Automation_Framework/Source_Code') {
        if (isUnix()) {
            sh "mvn ${mavenArgs}"
        } else {
            bat "mvn ${mavenArgs}"
        }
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
        'Final_Report/Jenkins_Execution_Summary.txt'
    ].join(','), allowEmptyArchive: true, fingerprint: true
}

def generateExecutionSummary() {
    def summaryFile = "${env.WORKSPACE}/Final_Report/Jenkins_Execution_Summary.txt"
    dir('Automation_Framework/Source_Code') {
        def parser = load "${env.WORKSPACE}/Jenkins/scripts/parse-test-results.groovy"
        parser.writeSummary(summaryFile)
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
        <p><b>Suite:</b> ${params.TEST_SUITE}</p>
        <p><b>Environment:</b> ${params.ENVIRONMENT}</p>
        <p><b>Browser:</b> ${params.BROWSER}</p>
        <p><b>Build URL:</b> <a href="${env.BUILD_URL}">${env.BUILD_URL}</a></p>
        <p><b>Extent Report:</b> <a href="${env.BUILD_URL}Extent_20HTML_20Report/">Open Report</a></p>
        <pre>${summary}</pre>
        """.stripIndent(),
        mimeType: 'text/html',
        to: "${env.REPORT_EMAIL ?: 'softeware.sameer@gmail.com'}"
    )
}

return this
