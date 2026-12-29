pipeline {
    agent any

    parameters {
        choice(name: 'SUITE', choices: ['testng.xml', 'testng-smoke.xml', 'testng-parallel.xml'], description: 'TestNG suite to run')
        choice(name: 'BROWSER', choices: ['chrome', 'edge'], description: 'Browser to use')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run browser without UI')
    }

    options {
        timestamps()
        timeout(time: 30, unit: 'MINUTES')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'if exist allure-results rmdir /s /q allure-results'
                bat 'mvn clean test-compile'
            }
        }

        stage('Test') {
            steps {
                bat "mvn test \"-DsuiteXmlFile=${params.SUITE}\" \"-Dbrowser=${params.BROWSER}\" \"-Dheadless=${params.HEADLESS}\""
            }
        }

        stage('Report') {
            steps {
                allure includeProperties: false, jdk: '', results: [[path: 'allure-results']]
            }
        }
    }

    post {
        always {
            allure includeProperties: false, jdk: '', results: [[path: 'allure-results']]
        }
    }
}