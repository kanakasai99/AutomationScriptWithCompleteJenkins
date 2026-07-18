pipeline {
    agent any

    triggers {
        cron('15 20 * * *')
    }

    stages {

        stage('Workspace') {
            steps {
                echo "Starting Jenkins Pipeline..."
            }
        }

        stage('Clean Project') {
            steps {
                bat 'mvn clean'
            }
        }

        stage('Compile Project') {
            steps {
                bat 'mvn compile'
            }
        }

        stage('Execute Automation Tests') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Finished') {
            steps {
                echo "Automation Execution Completed Successfully."
            }
        }
    }

    post {
        always {
            emailext(
                subject: "Jenkins Build - ${currentBuild.currentResult}",
                body: """
                    <h2>Automation Execution Report</h2>

                    <b>Project:</b> AutomationForEverything <br>
                    <b>Status:</b> ${currentBuild.currentResult} <br>
                    <b>Build Number:</b> ${BUILD_NUMBER} <br>
                    <b>Build URL:</b> ${BUILD_URL}
                """,
                mimeType: 'text/html',
                attachmentsPattern: 'target/cucumber-report.html',
                to: 'kanakasai.mereddy03@gmail.com'
            )
        }
    }
}