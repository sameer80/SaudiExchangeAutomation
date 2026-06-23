// Client Live Demo - 3 smoke scenarios on https://www.saudiexchange.sa/
// Pipeline script from SCM -> Jenkins/pipelines/client-live-demo.Jenkinsfile

pipeline {
    agent any
    tools { jdk 'jdk-17'; maven 'Maven-3.9' }
    options { buildDiscarder(logRotator(numToKeepStr: '30', daysToKeepStr: '90')) }

    triggers {
        pollSCM('H/2 * * * *')
    }

    parameters {
        choice(name: 'ENVIRONMENT', choices: ['QA', 'UAT', 'Production'], description: 'Environment')
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Browser')
        booleanParam(name: 'HEADLESS', defaultValue: false, description: 'Headless mode (false = visible browser with on-screen step panel)')
        booleanParam(name: 'SEND_EMAIL', defaultValue: true, description: 'Send report email')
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

        stage('Run 3 Live Site Smoke Scenarios') {
            steps {
                script {
                    def utils = load "${env.WORKSPACE}/Jenkins/scripts/pipeline-utils.groovy"
                    utils.runMavenTests(
                        suite: 'client-live-demo',
                        environment: params.ENVIRONMENT,
                        browser: params.BROWSER,
                        headless: params.HEADLESS,
                        retryCount: '1'
                    )
                    utils.generateExecutionSummary()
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
