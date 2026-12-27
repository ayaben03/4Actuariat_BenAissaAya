pipeline {
    agent any

    options {
        skipDefaultCheckout(true)
    }

    environment {
        DOCKER_USER = 'ayabe03'
        BACKEND_IMAGE = 'ayabe03/devops-backend'
        FRONTEND_IMAGE = 'ayabe03/devops-frontend'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Backend Build & Test') {
            steps {
                dir('backend') {
                    sh 'chmod +x mvnw'
                    sh './mvnw -B clean verify'
                }
            }
        }

        stage('Frontend Build & Test') {
            steps {
                dir('frontend') {
                    sh 'npm ci'
                    sh 'npm test -- --watch=false'
                    sh 'npm run build'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                script {
                    def scannerHome = tool 'SonarScanner'

                    withSonarQubeEnv('SonarQube') {
                        sh """
                            ${scannerHome}/bin/sonar-scanner \
                            -Dsonar.projectKey=devops-project \
                            -Dsonar.projectName=DevOps-Project \
                            -Dsonar.sources=backend/src/main/java,frontend/src \
                            -Dsonar.java.binaries=backend/target/classes \
                            -Dsonar.coverage.jacoco.xmlReportPaths=backend/target/site/jacoco/jacoco.xml \
                            -Dsonar.exclusions=**/node_modules/**,**/dist/**,**/target/**
                        """
                    }
                }
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t ${BACKEND_IMAGE}:latest ./backend'
                sh 'docker build -t ${FRONTEND_IMAGE}:latest ./frontend'
            }
        }

        stage('Docker Hub Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USERNAME',
                    passwordVariable: 'DOCKER_PASSWORD'
                )]) {
                    sh '''
                        echo "$DOCKER_PASSWORD" | docker login -u "$DOCKER_USERNAME" --password-stdin
                        docker push ${BACKEND_IMAGE}:latest
                        docker push ${FRONTEND_IMAGE}:latest
                        docker logout
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'CI/CD Pipeline completed successfully!'

            emailext(
                to: 'ayabenaissa03@gmail.com',
		from: 'ayabenaissa03@gmail.com',
    replyTo: 'ayabenaissa03@gmail.com',
                subject: "SUCCESS: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: """
Hello,

Your Jenkins pipeline completed successfully!

Project: ${env.JOB_NAME}
Build: #${env.BUILD_NUMBER}
Status: SUCCESS

Check the build:
${env.BUILD_URL}
"""
            )
        }

        failure {
            echo 'Pipeline failed. Check the stage logs.'

            emailext(
                to: 'ayabenaissa03@gmail.com',
		from: 'ayabenaissa03@gmail.com',
    replyTo: 'ayabenaissa03@gmail.com',
                subject: "FAILURE: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: """
Hello,

Your Jenkins pipeline has failed.

Project: ${env.JOB_NAME}
Build: #${env.BUILD_NUMBER}
Status: FAILURE

Check the build logs:
${env.BUILD_URL}
"""
            )
        }
    }
}

