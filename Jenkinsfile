pipeline {
    agent any
    environment {
        BACK_IMAGE  = 'saidhoussem/saidhoussem-4ssa1-gestionprojets'
        FRONT_IMAGE = 'saidhoussem/saidhoussem-4ssa1-gestionprojets-front'
        KUBECONFIG  = '/var/lib/jenkins/.kube/config'
    }
    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Build & Test') {
            steps {
                dir('backend') { sh 'mvn clean verify' }
            }
        }
        stage('SonarQube') {
            steps {
                dir('backend') {
                    withSonarQubeEnv('SonarQube') {
                        sh '''mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.9.0.7382:sonar \
                              -Dsonar.projectKey=gestion-projets'''
                    }
                }
            }
        }
        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }
        stage('Docker Build') {
            steps {
                dir('backend') {
                    sh 'docker build -t $BACK_IMAGE:$BUILD_NUMBER -t $BACK_IMAGE:latest .'
                }
                dir('frontend') {
                    sh 'docker build -t $FRONT_IMAGE:$BUILD_NUMBER -t $FRONT_IMAGE:latest .'
                }
            }
        }
        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                        usernameVariable: 'DH_USER', passwordVariable: 'DH_PASS')]) {
                    sh 'echo $DH_PASS | docker login -u $DH_USER --password-stdin'
                    sh 'docker push $BACK_IMAGE:$BUILD_NUMBER'
                    sh 'docker push $BACK_IMAGE:latest'
                    sh 'docker push $FRONT_IMAGE:$BUILD_NUMBER'
                    sh 'docker push $FRONT_IMAGE:latest'
                }
            }
        }
        stage('Deploy Kubernetes') {
            steps {
                sh 'kubectl apply -f k8s/'
                sh 'kubectl -n gestion-projets set image deployment/backend backend=$BACK_IMAGE:$BUILD_NUMBER'
                sh 'kubectl -n gestion-projets set image deployment/frontend frontend=$FRONT_IMAGE:$BUILD_NUMBER'
                sh 'kubectl -n gestion-projets rollout status deployment/backend --timeout=300s'
                sh 'kubectl -n gestion-projets rollout status deployment/frontend --timeout=120s'
            }
        }
    }
}
