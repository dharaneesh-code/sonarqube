pipeline {
    agent any

    environment {
        SCANNER_HOME = tool 'SonarScanner'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                // Compiles plain Java files from src into bin
                sh 'mkdir -p bin && find src -name "*.java" > sources.txt && javac -d bin @sources.txt && rm sources.txt'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    // Reads settings directly from your sonar-project.properties
                    sh '${SCANNER_HOME}/bin/sonar-scanner -Dsonar.java.binaries=bin'
                }
            }
        }

        stage('Verify Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }
    }
}

