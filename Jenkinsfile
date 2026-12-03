pipeline {
    agent any
    environment {
        IMAGE = 'saidhoussem/saidhoussem-4ssa1-gestionprojets'
    }
    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Maven Build') {
            steps {
                dir('backend') { sh 'mvn clean package -DskipTests' }
            }
        }
        stage('Maven Test') {
            steps {
                dir('backend') { sh 'mvn test' }
            }
        }
        stage('SonarQube') {
            steps {
                withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
                    dir('backend') {
                        sh '''mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.9.0.7382:sonar \
                              -DskipTests \
                              -Dsonar.projectKey=gestion-projets \
                              -Dsonar.host.url=http://localhost:9000 \
                              -Dsonar.token=$SONAR_TOKEN'''
                    }
                }
            }
        }
        stage('Docker Build') {
            steps {
                dir('backend') { sh 'docker build -t $IMAGE:latest .' }
            }
        }
        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                        usernameVariable: 'DH_USER', passwordVariable: 'DH_PASS')]) {
                    sh 'echo $DH_PASS | docker login -u $DH_USER --password-stdin'
                    sh 'docker push $IMAGE:latest'
                }
            }
        }
        stage('Deploy') {
            steps { sh 'docker compose up -d' }
        }
    }
}
