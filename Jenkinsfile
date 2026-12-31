// Day 4 | Slide 60 Notes | Declarative Jenkins Pipeline for DemoQA Cucumber BDD Tests
pipeline {
    agent any

    tools {
        maven 'Maven-3.9'
        jdk 'JDK-17'
    }

    stages {
        stage('Test') {
            steps {
                sh 'mvn test -Dtest=TestRunner -Dheadless=true -Ddataproviderthreadcount=2'
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'target/cucumber-report.html, target/surefire-reports/**, target/logs/automation.log', allowEmptyArchive: true
        }
    }
}
