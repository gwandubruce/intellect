package com.intellect.cicd.fundamentals;

/**
 * PIPELINE STAGES
 * 
 * Memory Aid: "Production Line" - Each stage adds value
 * 
 * Key Stages:
 * 1. Build - Compile and package
 * 2. Test - Run tests
 * 3. Deploy - Deploy to environments
 * 4. Verify - Post-deployment checks
 */
public class PipelineStages {
    
    /**
     * ✅ GOOD: Build Stage
     */
    static class BuildStageExample {
        
        public void buildStage() {
            // ✅ GOOD: Build stage
            /*
            stage('Build') {
                steps {
                    sh 'mvn clean package -DskipTests'
                    archiveArtifacts artifacts: 'target/*.jar'
                }
            }
            */
            
            // ✅ Build activities:
            // - Compile code
            // - Run linters
            // - Package artifacts
            // - Store artifacts
        }
    }
    
    /**
     * ✅ GOOD: Test Stage
     */
    static class TestStageExample {
        
        public void testStage() {
            // ✅ GOOD: Test stage
            /*
            stage('Test') {
                steps {
                    sh 'mvn test'
                    junit 'target/surefire-reports/*.xml'
                }
            }
            */
            
            // ✅ Test types:
            // - Unit tests
            // - Integration tests
            // - Code coverage
            // - Quality gates
        }
    }
    
    /**
     * ✅ GOOD: Deploy Stage
     */
    static class DeployStageExample {
        
        public void deployStage() {
            // ✅ GOOD: Deploy stage
            /*
            stage('Deploy to Staging') {
                steps {
                    sh 'kubectl apply -f k8s/'
                    sh 'kubectl set image deployment/myapp myapp=myapp:$BUILD_NUMBER'
                }
            }
            */
        }
    }
    
    /**
     * ✅ GOOD: Parallel Stages
     */
    static class ParallelStagesExample {
        
        public void parallelStages() {
            // ✅ GOOD: Run tests in parallel
            /*
            parallel {
                stage('Unit Tests') {
                    steps {
                        sh 'mvn test'
                    }
                }
                stage('Integration Tests') {
                    steps {
                        sh 'mvn verify'
                    }
                }
            }
            */
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Pipeline Stages ===\n");
        System.out.println("1. Build stage");
        System.out.println("2. Test stage");
        System.out.println("3. Deploy stage");
        System.out.println("4. Parallel execution");
    }
}

