package com.intellect.cicd.deployment;

/**
 * DEPLOYMENT STRATEGIES
 * 
 * Memory Aid: "Deployment Methods" - Different ways to deploy applications
 */
public class DeploymentStrategies {
    
    /**
     * ✅ GOOD: Deployment Strategy Types
     */
    static class DeploymentStrategyTypes {
        
        public void deploymentStrategies() {
            // ✅ Deployment strategies:
            // 1. Blue-Green: Deploy new version alongside old, switch traffic
            // 2. Rolling: Gradually replace old with new
            // 3. Canary: Deploy to subset, gradually increase
            // 4. Recreate: Stop old, start new
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Deployment Strategies ===");
    }
}

