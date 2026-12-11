pipeline {
    agent any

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

        stage('Build Success') {
            steps {
                echo 'Calculator Pipeline Completed Successfully!'
            }
        }
    }
}