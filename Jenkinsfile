pipeline {
    agent any

    tools {
        jdk 'jdk-17'
        maven 'Maven-3.9'
    }

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '30', artifactNumToKeepStr: '30', daysToKeepStr: '90'))
        disableConcurrentBuilds()
    }

    parameters {
        choice(name: 'TEST_SUITE', choices: ['client-live-demo', 'demo-smoke', 'smoke', 'sanity', 'regression', 'e2e', 'negative', 'master'], description: 'Test suite to execute')
        choice(name: 'ENVIRONMENT', choices: ['QA', 'UAT', 'Production'], description: 'Target environment')
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Browser for execution')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run browser in headless mode')
        booleanParam(name: 'PARALLEL_BROWSERS', defaultValue: false, description: 'Run suite on Chrome, Firefox, and Edge in parallel')
        choice(name: 'THREAD_COUNT', choices: ['1', '2', '3', '4'], description: 'TestNG thread count when parallel methods enabled')
        booleanParam(name: 'ENABLE_RETRY', defaultValue: true, description: 'Retry failed tests once')
        booleanParam(name: 'SEND_EMAIL', defaultValue: true, description: 'Send execution report email after build')
        string(name: 'GIT_BRANCH', defaultValue: 'master', description: 'Git branch to checkout')
        string(name: 'DEMO_BASE_URL', defaultValue: '', description: 'UAT demo HTML URL (optional override for demo-smoke suite)')
    }

    triggers {
        cron('0 8 * * *')
        pollSCM('H/2 * * * *')
    }

    environment {
        PROJECT_ROOT = "${WORKSPACE}"
        REPORT_EMAIL = 'softeware.sameer@gmail.com'
        QA_TEAM_EMAIL = 'softeware.sameer@gmail.com'
        AUTOMATION_TEAM_EMAIL = 'softeware.sameer@gmail.com'
        PM_EMAIL = 'softeware.sameer@gmail.com'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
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

        stage('Build') {
            steps {
                dir('Automation_Framework/Source_Code') {
                    script {
                        if (isUnix()) {
                            sh 'mvn clean compile -DskipTests'
                        } else {
                            bat 'mvn clean compile -DskipTests'
                        }
                    }
                }
            }
        }

        stage('Execute Tests') {
            steps {
                script {
                    def utils = load "${WORKSPACE}/Jenkins/scripts/pipeline-utils.groovy"
                    def retryCount = params.ENABLE_RETRY ? '1' : '0'
                    def demoUrl = params.DEMO_BASE_URL?.trim()

                    if (params.TEST_SUITE == 'demo-smoke') {
                        utils.verifyUatDemoPage(demoUrl)
                    }

                    if (params.PARALLEL_BROWSERS) {
                        def browsers = ['chrome', 'firefox', 'edge']
                        def parallelStages = [:]
                        browsers.each { browserName ->
                            parallelStages["${browserName}"] = {
                                utils.runMavenTests(
                                    suite: params.TEST_SUITE,
                                    environment: params.ENVIRONMENT,
                                    browser: browserName,
                                    headless: params.HEADLESS,
                                    retryCount: retryCount,
                                    demoBaseUrl: demoUrl
                                )
                            }
                        }
                        parallel parallelStages
                    } else {
                        utils.runMavenTests(
                            suite: params.TEST_SUITE,
                            environment: params.ENVIRONMENT,
                            browser: params.BROWSER,
                            headless: params.HEADLESS,
                            retryCount: retryCount,
                            demoBaseUrl: demoUrl
                        )
                    }
                }
            }
        }

        stage('Generate Summary') {
            steps {
                script {
                    def utils = load "${WORKSPACE}/Jenkins/scripts/pipeline-utils.groovy"
                    utils.generateExecutionSummary()
                }
            }
        }

        stage('Publish Reports') {
            steps {
                script {
                    def utils = load "${WORKSPACE}/Jenkins/scripts/pipeline-utils.groovy"
                    utils.publishReports()
                }
            }
        }
    }

    post {
        success {
            script {
                if (params.SEND_EMAIL) {
                    def utils = load "${WORKSPACE}/Jenkins/scripts/pipeline-utils.groovy"
                    utils.sendExecutionEmail('SUCCESS')
                }
            }
        }
        failure {
            script {
                if (params.SEND_EMAIL) {
                    def utils = load "${WORKSPACE}/Jenkins/scripts/pipeline-utils.groovy"
                    utils.sendExecutionEmail('FAILED')
                }
            }
        }
        unstable {
            script {
                if (params.SEND_EMAIL) {
                    def utils = load "${WORKSPACE}/Jenkins/scripts/pipeline-utils.groovy"
                    utils.sendExecutionEmail('UNSTABLE')
                }
            }
        }
        always {
            cleanWs(cleanWhenNotBuilt: false, deleteDirs: true, patterns: [
                [pattern: 'Automation_Framework/Source_Code/target/**', type: 'INCLUDE']
            ])
        }
    }
}
