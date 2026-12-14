

pipeline {
    agent any

    tools {
        jdk 'JDK 25'
        maven 'Maven-3.9'
    }

    environment {
    DOCKER_USER = 'sakshisunil1'
    IMAGE_NAME = 'calculator'
    PATH = "C:\\Users\\Student-A\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin;${env.PATH}"
}

    stages {

        stage('Tools and Environment') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
                bat 'docker --version'
                bat 'git --version'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean package'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Docker Build') {
            steps {
                bat 'docker build -t %DOCKER_USER%/%IMAGE_NAME%:latest .'
            }
        }

        stage('Docker Login') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub',
                    usernameVariable: 'USER',
                    passwordVariable: 'PASS'
                )]) {
                    bat 'docker login -u %USER% --password-stdin < nul'
                }
            }
        }

        stage('Docker Push') {
            steps {
                bat 'docker push %DOCKER_USER%/%IMAGE_NAME%:latest'
            }
        }
    }
}

