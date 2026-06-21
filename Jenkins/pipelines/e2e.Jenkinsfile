// Full End-to-End Job - Nightly 1:00 AM
pipeline {
    agent any
    tools { jdk 'jdk-17'; maven 'Maven-3.9' }
    options { buildDiscarder(logRotator(numToKeepStr: '30', daysToKeepStr: '90')) }
    triggers { cron('0 1 * * *') }
    parameters {
        choice(name: 'ENVIRONMENT', choices: ['QA', 'UAT', 'Production'], description: 'Environment')
        choice(name: 'TEST_SUITE', choices: ['master', 'e2e'], description: 'Full master or E2E only')
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Browser')
        booleanParam(name: 'PARALLEL_BROWSERS', defaultValue: false, description: 'Parallel cross-browser execution')
    }
    stages {
        stage('Run E2E / Master Suite') {
            steps {
                script {
                    def utils = load "${env.WORKSPACE}/Jenkins/scripts/pipeline-utils.groovy"
                    checkout scm
                    utils.runMavenTests(suite: params.TEST_SUITE, environment: params.ENVIRONMENT, browser: params.BROWSER, headless: true, retryCount: '1')
                    utils.generateExecutionSummary()
                    utils.publishReports()
                }
            }
        }
    }
}
