pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    environment {
        DOCKER_USER = 'sakshisunil1/rakshi'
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
                    usernameVariable: 'DH_USER',
                    passwordVariable: 'DH_PASS'
                )]) {
                    powershell '''
                        Write-Host "Username: [$env:DH_USER]"
                        Write-Host "Password length: $($env:DH_PASS.Length)"
                        $env:DH_PASS.Trim() | docker login -u $env:DH_USER.Trim() --password-stdin
                    '''
                }
            }
        }

        stage('Docker Push') {
            steps {
                bat 'docker push %DOCKER_USER%/%IMAGE_NAME%:latest'
            }
        }
    }

    post {
        always {
            bat 'docker logout'
        }
        success {
            echo 'BUILD SUCCESSFUL! Docker image pushed to Docker Hub.'
        }
        failure {
            echo 'BUILD FAILED! Check the Jenkins console output.'
        }
    }
}
