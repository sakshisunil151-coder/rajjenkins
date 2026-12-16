pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    environment {
        DOCKER_USER = 'sakshisunil1'
        IMAGE_NAME = 'rakshi-calculator'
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
                    credentialsId: 'dockerhub1',
                    usernameVariable: 'DH_USER',
                    passwordVariable: 'DH_PASS'
                )]) {
                    powershell '''
                        $username = $env:DH_USER.Trim()
                        $password = $env:DH_PASS.Trim()

                        $password | docker login -u $username --password-stdin

                        if ($LASTEXITCODE -ne 0) {
                            exit 1
                        }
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
