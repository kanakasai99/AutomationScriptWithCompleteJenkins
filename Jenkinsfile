pipeline {
    agent any

    triggers {
        cron('15 20 * * *')   // Every day at 8:15 PM
    }

    stages {

        stage('Workspace') {
            steps {
                echo "Starting Jenkins Pipeline..."
            }
        }

        stage('Navigate to Project') {
            steps {
                dir('C:\\Users\\Sai\\AutpmationForEverything') {
                    echo "Project Directory Found"
                }
            }
        }

        stage('Clean Project') {
            steps {
                dir('C:\\Users\\Sai\\AutpmationForEverything') {
                    bat 'mvn clean'
                }
            }
        }

        stage('Compile Project') {
            steps {
                dir('C:\\Users\\Sai\\AutpmationForEverything') {
                    bat 'mvn compile'
                }
            }
        }

        stage('Execute Automation Tests') {
            steps {
                dir('C:\\Users\\Sai\\AutpmationForEverything') {
                    bat 'mvn test'
                }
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
                to: 'kanakasai.mereddy03@gmail.com'
            )
        }
    }
}