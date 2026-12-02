pipeline {
    agent any

    tools {
        // Ensure Maven or JDK is configured in Jenkins Tools if needed
        jdk 'JDK-17'
    }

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
                // Compiles Java classes required by sonar.java.binaries
                sh 'mvn clean compile'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    sh '''
                        ${SCANNER_HOME}/bin/sonar-scanner \
                          -Dsonar.projectKey=sample-java-app \
                          -Dsonar.sources=src \
                          -Dsonar.java.binaries=target/classes
                    '''
                }
            }
        }

        stage('Verify Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    // Waits for SonarQube webhook callback and fails pipeline if Quality Gate fails
                    waitForQualityGate abortPipeline: true
                }
            }
        }
    }
}

