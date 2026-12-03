
pipeline {
    agent any

    stages {

        stage('Code Checkout') {
            steps {
                echo 'Checking out source code'
                checkout scm
            }
        }

        stage('Build and Unit Test') {
            steps {
                sh 'mvn clean verify'
            }
        }

        stage('Artifact Packaging') {
            steps {
                echo 'Checking generated artifacts'
                sh 'ls -lh app-core/target/*.jar'
                sh 'ls -lh app-web/target/*.war'
            }
        }

        stage('Archive Artifacts') {
            steps {
                archiveArtifacts artifacts: 
                    'app-core/target/*.jar,app-web/target/*.war',
                    fingerprint: true
            }
        }

        stage('Test Results') {
            steps {
                junit '**/target/surefire-reports/*.xml'
            }
        }
    }

    post {
        success {
            echo 'CI pipeline completed successfully!'
        }

        failure {
            echo 'CI pipeline failed. Check the console output.'
        }
    }
}
