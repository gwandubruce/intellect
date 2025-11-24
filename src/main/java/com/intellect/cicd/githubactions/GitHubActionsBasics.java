package com.intellect.cicd.githubactions;

/**
 * GITHUB ACTIONS BASICS
 * 
 * Memory Aid: "Automated Workflows" - GitHub Actions run workflows on events
 * 
 * Key Concepts:
 * 1. Workflow - Automated process defined in YAML
 * 2. Job - Set of steps that run on same runner
 * 3. Step - Individual task in a job
 * 4. Action - Reusable unit of work
 * 5. Runner - Machine that executes jobs
 * 
 * Benefits:
 * - Integrated with GitHub
 * - Easy to use
 * - Large action marketplace
 * - Free for public repos
 */
public class GitHubActionsBasics {
    
    /**
     * ✅ GOOD: Basic Workflow
     */
    static class BasicWorkflowExample {
        
        public void basicWorkflow() {
            // ✅ GOOD: .github/workflows/ci.yml
            /*
            name: CI Pipeline
            
            on:
              push:
                branches: [ main, develop ]
              pull_request:
                branches: [ main ]
            
            jobs:
              build:
                runs-on: ubuntu-latest
                steps:
                - uses: actions/checkout@v3
                - name: Set up JDK
                  uses: actions/setup-java@v3
                  with:
                    java-version: '17'
                    distribution: 'temurin'
                - name: Build
                  run: mvn clean package
                - name: Test
                  run: mvn test
            */
        }
    }
    
    /**
     * ✅ GOOD: Workflow Triggers
     */
    static class WorkflowTriggersExample {
        
        public void workflowTriggers() {
            // ✅ GOOD: Multiple triggers
            /*
            on:
              push:
                branches: [ main ]
                paths:
                  - 'src/**'
              pull_request:
                branches: [ main ]
              schedule:
                - cron: '0 0 * * *'  # Daily
              workflow_dispatch:  # Manual trigger
            */
        }
    }
    
    /**
     * ✅ GOOD: Multiple Jobs
     */
    static class MultipleJobsExample {
        
        public void multipleJobs() {
            // ✅ GOOD: Multiple jobs
            /*
            jobs:
              build:
                runs-on: ubuntu-latest
                steps:
                - uses: actions/checkout@v3
                - run: mvn clean package
            
              test:
                runs-on: ubuntu-latest
                needs: build
                steps:
                - uses: actions/checkout@v3
                - run: mvn test
            */
        }
    }
    
    /**
     * ✅ GOOD: Matrix Builds
     */
    static class MatrixBuildsExample {
        
        public void matrixBuilds() {
            // ✅ GOOD: Test on multiple Java versions
            /*
            jobs:
              test:
                runs-on: ubuntu-latest
                strategy:
                  matrix:
                    java-version: [11, 17, 21]
                steps:
                - uses: actions/checkout@v3
                - uses: actions/setup-java@v3
                  with:
                    java-version: ${{ matrix.java-version }}
                - run: mvn test
            */
        }
    }
    
    /**
     * ✅ GOOD: Artifacts
     */
    static class ArtifactsExample {
        
        public void artifacts() {
            // ✅ GOOD: Upload and download artifacts
            /*
            jobs:
              build:
                steps:
                - run: mvn clean package
                - uses: actions/upload-artifact@v3
                  with:
                    name: jar-file
                    path: target/*.jar
            
              deploy:
                needs: build
                steps:
                - uses: actions/download-artifact@v3
                  with:
                    name: jar-file
            */
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Caching
     */
    static class NoCachingAntiPattern {
        
        public void noCaching() {
            // ❌ BAD: No caching
            /*
            steps:
            - run: mvn clean package
            # Downloads dependencies every time
            */
            
            // ❌ PROBLEM:
            // - Slow builds
            // - Wasted bandwidth
            // - Longer pipeline times
            
            // ✅ GOOD: Use caching
            /*
            - uses: actions/cache@v3
              with:
                path: ~/.m2
                key: ${{ runner.os }}-m2-${{ hashFiles('pom.xml') }}
            */
            // Note: In actual YAML, use quotes around the file pattern in hashFiles
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== GitHub Actions Basics ===\n");
        System.out.println("1. Basic workflow");
        System.out.println("2. Workflow triggers");
        System.out.println("3. Multiple jobs");
        System.out.println("4. Matrix builds");
        System.out.println("5. Artifacts");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * WORKFLOW:
 * - Defined in .github/workflows/*.yml
 * - Triggered by events
 * - Contains jobs
 * 
 * JOBS:
 * - Run on same runner
 * - Can depend on other jobs
 * - Run in parallel by default
 * 
 * STEPS:
 * - Individual tasks
 * - Can use actions
 * - Can run commands
 * 
 * BEST PRACTICES:
 * 1. Use caching
 * 2. Use matrix builds
 * 3. Upload artifacts
 * 4. Use secrets for sensitive data
 * 5. Pin action versions
 */

