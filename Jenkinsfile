pipeline {
  agent any
  tools { maven 'Maven3' }
  stages {
    stage('Checkout') {
      steps {
        checkout scm
      }
    }
    stage('Build') {
      steps {
        sh 'mvn -B -DskipTests clean package'
      }
    }
    stage('Test') {
      steps {
        sh 'mvn -B test'
      }
      post {
        always {
          junit '**/target/surefire-reports/*.xml'
        }
      }
    }
    stage('Package') {
      steps {
        sh 'mvn -B -DskipTests package'
        archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
      }
    }
    stage('Docker Build (optional)') {
      when { expression { fileExists('Dockerfile') } }
      steps {
        sh "docker build -t jenkins-sample:${env.BUILD_ID} ."
      }
    }
  }
}