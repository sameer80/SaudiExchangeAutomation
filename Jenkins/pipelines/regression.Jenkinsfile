// Regression Suite Job - Daily 11:00 PM
pipeline {
    agent any
    tools { jdk 'jdk-17'; maven 'Maven-3.9' }
    options { buildDiscarder(logRotator(numToKeepStr: '30', daysToKeepStr: '90')) }
    triggers { cron('0 23 * * *') }
    parameters {
        choice(name: 'ENVIRONMENT', choices: ['QA', 'UAT', 'Production'], description: 'Environment')
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Browser')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Headless mode')
        booleanParam(name: 'PARALLEL_BROWSERS', defaultValue: false, description: 'Parallel cross-browser execution')
    }
    stages {
        stage('Run Regression Suite') {
            steps {
                script {
                    def utils = load "${env.WORKSPACE}/Jenkins/scripts/pipeline-utils.groovy"
                    checkout scm
                    if (params.PARALLEL_BROWSERS) {
                        parallel(
                            chrome: { utils.runMavenTests(suite: 'regression', environment: params.ENVIRONMENT, browser: 'chrome', headless: params.HEADLESS, retryCount: '1') },
                            firefox: { utils.runMavenTests(suite: 'regression', environment: params.ENVIRONMENT, browser: 'firefox', headless: params.HEADLESS, retryCount: '1') },
                            edge: { utils.runMavenTests(suite: 'regression', environment: params.ENVIRONMENT, browser: 'edge', headless: params.HEADLESS, retryCount: '1') }
                        )
                    } else {
                        utils.runMavenTests(suite: 'regression', environment: params.ENVIRONMENT, browser: params.BROWSER, headless: params.HEADLESS, retryCount: '1')
                    }
                    utils.generateExecutionSummary()
                    utils.publishReports()
                }
            }
        }
    }
}
