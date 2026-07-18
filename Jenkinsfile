pipeline {
    agent any

    triggers {
        cron('15 20 * * *')      // Every day at 8:15 PM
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

            echo "Archiving Reports..."

            // Archive report as Jenkins artifact
            archiveArtifacts artifacts: 'target/cucumber-report.html', fingerprint: true

            // Publish HTML Report (Requires HTML Publisher Plugin)
            publishHTML([
                allowMissing: false,
                alwaysLinkToLastBuild: true,
                keepAll: true,
                reportDir: 'target',
                reportFiles: 'cucumber-report.html',
                reportName: 'Cucumber HTML Report'
            ])

            // Email Notification
            emailext(
                subject: "Automation Report - ${currentBuild.currentResult}",
                body: """
                    <h2>Automation Execution Report</h2>

                    <b>Project:</b> AutomationForEverything <br>
                    <b>Status:</b> ${currentBuild.currentResult} <br>
                    <b>Build Number:</b> ${BUILD_NUMBER} <br>
                    <b>Build URL:</b> ${BUILD_URL} <br>
                """,
                mimeType: 'text/html',
                attachmentsPattern: 'target/cucumber-report.html',
                to: 'kanakasai.mereddy03@gmail.com'
            )

            echo "Pipeline Completed Successfully."
        }
    }
}