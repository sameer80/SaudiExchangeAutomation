// Sanity Suite Job - Manual or scheduled every 4 hours
pipeline {
    agent any
    tools { jdk 'jdk-17'; maven 'Maven-3.9' }
    options { buildDiscarder(logRotator(numToKeepStr: '30', daysToKeepStr: '90')) }
    triggers { cron('0 */4 * * *') }
    parameters {
        choice(name: 'ENVIRONMENT', choices: ['QA', 'UAT', 'Production'], description: 'Environment')
        choice(name: 'BROWSER', choices: ['chrome', 'edge', 'firefox'], description: 'Browser')
    }
    stages {
        stage('Run Sanity Suite') {
            steps {
                script {
                    def utils = load "${env.WORKSPACE}/Jenkins/scripts/pipeline-utils.groovy"
                    checkout scm
                    utils.runMavenTests(suite: 'sanity', environment: params.ENVIRONMENT, browser: params.BROWSER, headless: true, retryCount: '1')
                    utils.generateExecutionSummary()
                    utils.publishReports()
                }
            }
        }
    }
}
