// UAT Demo HTML Page - Auto-trigger on Git push (SCM polling)
// Pipeline script from SCM -> Jenkins/pipelines/demo-smoke.Jenkinsfile

pipeline {
    agent any
    tools { jdk 'jdk-17'; maven 'Maven-3.9' }
    options { buildDiscarder(logRotator(numToKeepStr: '30', daysToKeepStr: '90')) }

    triggers {
        pollSCM('H/2 * * * *')
    }

    parameters {
        choice(name: 'ENVIRONMENT', choices: ['UAT', 'QA'], description: 'Target environment')
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Browser')
        booleanParam(name: 'HEADLESS', defaultValue: false, description: 'Headless mode (false = visible browser during demo)')
        booleanParam(name: 'SEND_EMAIL', defaultValue: true, description: 'Send report email')
        string(name: 'DEMO_BASE_URL', defaultValue: 'file:///F:/SaudiExchangeAutomation/DemoWebPage/saudi-exchange-demo.html', description: 'Demo HTML page URL')
    }

    environment {
        REPORT_EMAIL = 'softeware.sameer@gmail.com'
    }

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }

        stage('Prepare Workspace') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mkdir -p Automation_Framework/Reports/Screenshots Final_Report'
                    } else {
                        bat 'if not exist "Automation_Framework\\Reports\\Screenshots" mkdir "Automation_Framework\\Reports\\Screenshots"'
                        bat 'if not exist "Final_Report" mkdir "Final_Report"'
                    }
                }
            }
        }

        stage('Verify UAT Demo Page') {
            steps {
                script {
                    def utils = load "${env.WORKSPACE}/Jenkins/scripts/pipeline-utils.groovy"
                    def demoUrl = utils.resolveDemoPageUrl(params.DEMO_BASE_URL?.trim())
                    echo "Demo tests will run against: ${demoUrl}"
                    utils.verifyUatDemoPage(demoUrl)
                }
            }
        }

        stage('Run Demo Smoke Suite') {
            steps {
                script {
                    def utils = load "${env.WORKSPACE}/Jenkins/scripts/pipeline-utils.groovy"
                    def demoUrl = utils.resolveDemoPageUrl(params.DEMO_BASE_URL?.trim())
                    utils.runMavenTests(
                        suite: 'demo-client-3',
                        environment: params.ENVIRONMENT,
                        browser: params.BROWSER,
                        headless: params.HEADLESS,
                        retryCount: '1',
                        demoBaseUrl: demoUrl
                    )
                    utils.generateExecutionSummary(demoUrl)
                    utils.publishReports()
                }
            }
        }
    }

    post {
        success {
            script {
                if (params.SEND_EMAIL) {
                    def utils = load "${env.WORKSPACE}/Jenkins/scripts/pipeline-utils.groovy"
                    utils.sendExecutionEmail('SUCCESS')
                }
            }
        }
        failure {
            script {
                if (params.SEND_EMAIL) {
                    def utils = load "${env.WORKSPACE}/Jenkins/scripts/pipeline-utils.groovy"
                    utils.sendExecutionEmail('FAILED')
                }
            }
        }
    }
}
