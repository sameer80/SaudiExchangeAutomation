// Smoke Suite Job - Daily 8:00 AM
// Create Jenkins Pipeline job and set "Pipeline script from SCM" -> Jenkins/pipelines/smoke.Jenkinsfile

@Library('pipeline-utils') _
// Fallback: use root Jenkinsfile with parameters below when shared library is unavailable.

pipeline {
    agent any
    tools { jdk 'jdk-17'; maven 'Maven-3.9' }
    options { buildDiscarder(logRotator(numToKeepStr: '30', daysToKeepStr: '90')) }
    triggers { cron('0 8 * * *') }
    parameters {
        choice(name: 'ENVIRONMENT', choices: ['QA', 'UAT', 'Production'], description: 'Environment')
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Browser')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Headless mode')
    }
    stages {
        stage('Run Smoke Suite') {
            steps {
                script {
                    def utils = load "${env.WORKSPACE}/Jenkins/scripts/pipeline-utils.groovy"
                    checkout scm
                    utils.runMavenTests(suite: 'smoke', environment: params.ENVIRONMENT, browser: params.BROWSER, headless: params.HEADLESS, retryCount: '1')
                    utils.generateExecutionSummary()
                    utils.publishReports()
                }
            }
        }
    }
}
