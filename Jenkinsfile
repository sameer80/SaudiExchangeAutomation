pipeline {
    agent any

    tools {
        jdk 'jdk-17'
        maven 'Maven-3.9'
    }

    parameters {
        choice(name: 'TEST_SUITE', choices: ['master', 'smoke', 'regression'], description: 'Test suite to execute')
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Browser for execution')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run browser in headless mode')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                dir('Automation_Framework/Source_Code') {
                    sh 'mvn clean compile -DskipTests'
                }
            }
        }

        stage('Test') {
            steps {
                dir('Automation_Framework/Source_Code') {
                    script {
                        def suiteFile = 'src/test/resources/testng-master.xml'
                        if (params.TEST_SUITE == 'smoke') {
                            suiteFile = '../../Config/testng-smoke.xml'
                        } else if (params.TEST_SUITE == 'regression') {
                            suiteFile = '../../Config/testng-regression.xml'
                        }
                        sh """
                            mvn test \
                              -DsuiteXmlFile=${suiteFile} \
                              -Dbrowser=${params.BROWSER} \
                              -Dheadless=${params.HEADLESS} \
                              -DprojectRoot=${WORKSPACE}
                        """
                    }
                }
            }
        }

        stage('Publish Reports') {
            steps {
                publishHTML(target: [
                    allowMissing: true,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: 'Automation_Framework/Reports',
                    reportFiles: '*.html',
                    reportName: 'Extent HTML Report'
                ])
                archiveArtifacts artifacts: 'Automation_Framework/Reports/*.html, Screenshots/*.png', allowEmptyArchive: true
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'Automation_Framework/Source_Code/target/surefire-reports/*.xml'
        }
    }
}
