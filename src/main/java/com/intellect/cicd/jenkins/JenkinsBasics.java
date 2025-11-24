package com.intellect.cicd.jenkins;

/**
 * JENKINS BASICS
 * 
 * Memory Aid: "CI/CD Server" - Jenkins orchestrates build and deployment pipelines
 * 
 * Key Concepts:
 * 1. Job - Automated task
 * 2. Pipeline - Defined in Jenkinsfile (declarative or scripted)
 * 3. Node - Agent that executes jobs
 * 4. Stage - Logical division of pipeline
 * 5. Step - Individual command
 * 6. Agent - Machine that runs pipeline
 * 7. Workspace - Directory where pipeline runs
 * 
 * Benefits:
 * - Open source
 * - Extensive plugin ecosystem
 * - Flexible pipelines
 * - Self-hosted or cloud
 */
public class JenkinsBasics {
    
    /**
     * ✅ GOOD: Declarative Pipeline
     * 
     * Recommended approach - structured and easy to read
     */
    static class DeclarativePipelineExample {
        
        public void declarativePipeline() {
            // ✅ GOOD: Jenkinsfile (declarative)
            /*
            pipeline {
                agent any
                
                options {
                    timeout(time: 1, unit: 'HOURS')
                    retry(3)
                }
                
                environment {
                    JAVA_HOME = '/usr/lib/jvm/java-17'
                    MAVEN_OPTS = '-Xmx1024m'
                }
                
                stages {
                    stage('Checkout') {
                        steps {
                            checkout scm
                        }
                    }
                    
                    stage('Build') {
                        steps {
                            sh 'mvn clean package -DskipTests'
                        }
                    }
                    
                    stage('Test') {
                        steps {
                            sh 'mvn test'
                        }
                        post {
                            always {
                                junit 'target/surefire-reports/*.xml'
                            }
                        }
                    }
                    
                    stage('Deploy') {
                        when {
                            branch 'main'
                        }
                        steps {
                            sh 'kubectl apply -f k8s/'
                        }
                    }
                }
                
                post {
                    success {
                        echo 'Pipeline succeeded'
                    }
                    failure {
                        echo 'Pipeline failed'
                    }
                    always {
                        cleanWs()
                    }
                }
            }
            */
            
            // ✅ Benefits:
            // - Structured syntax
            // - Easy to read
            // - Validation
            // - Best practices enforced
        }
    }
    
    /**
     * ✅ GOOD: Scripted Pipeline
     * 
     * More flexible but less structured
     */
    static class ScriptedPipelineExample {
        
        public void scriptedPipeline() {
            // ✅ GOOD: Jenkinsfile (scripted)
            /*
            node {
                stage('Checkout') {
                    checkout scm
                }
                
                stage('Build') {
                    sh 'mvn clean package'
                }
                
                stage('Test') {
                    try {
                        sh 'mvn test'
                    } catch (Exception e) {
                        echo "Tests failed: ${e.message}"
                        throw e
                    } finally {
                        junit 'target/surefire-reports/*.xml'
                    }
                }
            }
            */
            
            // ✅ Use when:
            // - Need complex logic
            // - Dynamic pipeline generation
            // - Advanced control flow
        }
    }
    
    /**
     * ✅ GOOD: Pipeline Triggers
     */
    static class PipelineTriggersExample {
        
        public void pipelineTriggers() {
            // ✅ GOOD: Multiple triggers
            /*
            pipeline {
                agent any
                
                triggers {
                    cron('H 2 * * *')  // Daily at 2 AM
                    pollSCM('H * * * *')  // Poll SCM every hour
                }
                
                stages {
                    // ...
                }
            }
            */
            
            // ✅ Trigger types:
            // - cron: Scheduled builds
            // - pollSCM: Poll SCM for changes
            // - upstream: Triggered by other jobs
        }
    }
    
    /**
     * ✅ GOOD: Pipeline Parameters
     */
    static class PipelineParametersExample {
        
        public void pipelineParameters() {
            // ✅ GOOD: Parameterized pipeline
            /*
            pipeline {
                agent any
                
                parameters {
                    string(name: 'VERSION', defaultValue: '1.0.0', description: 'Version to deploy')
                    choice(name: 'ENVIRONMENT', choices: ['dev', 'staging', 'prod'], description: 'Environment')
                    booleanParam(name: 'SKIP_TESTS', defaultValue: false, description: 'Skip tests')
                }
                
                stages {
                    stage('Build') {
                        steps {
                            echo "Building version ${params.VERSION}"
                            sh "mvn clean package -Dversion=${params.VERSION}"
                        }
                    }
                    
                    stage('Deploy') {
                        steps {
                            echo "Deploying to ${params.ENVIRONMENT}"
                            sh "kubectl apply -f k8s/${params.ENVIRONMENT}/"
                        }
                    }
                }
            }
            */
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Error Handling
     */
    static class NoErrorHandlingAntiPattern {
        
        public void noErrorHandling() {
            // ❌ BAD: No error handling
            /*
            pipeline {
                stages {
                    stage('Build') {
                        steps {
                            sh 'mvn clean package'  // ❌ Fails silently
                        }
                    }
                }
            }
            */
            
            // ❌ PROBLEM:
            // - No error handling
            // - Pipeline continues on failure
            // - Unclear failure points
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Hardcoded Credentials
     */
    static class HardcodedCredentialsAntiPattern {
        
        public void hardcodedCredentials() {
            // ❌ BAD: Hardcoded credentials
            /*
            steps {
                sh 'docker login -u myuser -p mypassword'  // ❌ Insecure
            }
            */
            
            // ❌ PROBLEM:
            // - Credentials in code
            // - Security risk
            // - Can't rotate
            
            // ✅ GOOD: Use Jenkins credentials
            /*
            steps {
                withCredentials([usernamePassword(credentialsId: 'docker-creds', 
                    usernameVariable: 'USER', passwordVariable: 'PASS')]) {
                    sh 'docker login -u $USER -p $PASS'
                }
            }
            */
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Jenkins Basics ===\n");
        System.out.println("1. Declarative pipeline (recommended)");
        System.out.println("2. Scripted pipeline (flexible)");
        System.out.println("3. Pipeline triggers");
        System.out.println("4. Pipeline parameters");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * DECLARATIVE PIPELINE:
 * - Structured syntax
 * - Easy to read
 * - Validation
 * - Recommended approach
 * 
 * SCRIPTED PIPELINE:
 * - Groovy-based
 * - More flexible
 * - Complex logic
 * - Less structured
 * 
 * AGENTS:
 * - any: Any available agent
 * - none: No agent (define per stage)
 * - label: Specific agent label
 * - docker: Docker container agent
 * 
 * BEST PRACTICES:
 * 1. Use declarative pipelines
 * 2. Use credentials plugin
 * 3. Add error handling
 * 4. Use post actions
 * 5. Clean workspace
 */

