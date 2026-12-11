pipeline {
    agent any

    tools {
        jdk 'JDK 25'
        maven 'Maven-3.9.11'
    }

    stages {

        stage('Build') {
            steps {
                echo 'Building Calculator Project'
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Running JUnit Test Cases'
                bat 'mvn test'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    bat 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.5.0.6356:sonar -Dsonar.projectKey=secondassessment'
                }
            }
        }
    }

    post {
        success {
            echo 'Calculator Pipeline Completed Successfully!'
        }

        failure {
            echo 'Pipeline Failed!'
        }
    }
}
