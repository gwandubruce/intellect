package com.intellect.cicd.jenkins;

/**
 * JENKINS DOCKER INTEGRATION
 */
public class JenkinsDockerIntegration {
    
    /**
     * ✅ GOOD: Docker Agent
     */
    static class DockerAgentExample {
        
        public void dockerAgent() {
            // ✅ GOOD: Use Docker agent
            /*
            pipeline {
                agent {
                    docker {
                        image 'maven:3.8-openjdk-17'
                    }
                }
                stages {
                    stage('Build') {
                        steps {
                            sh 'mvn clean package'
                        }
                    }
                }
            }
            */
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Jenkins Docker Integration ===");
    }
}

