package com.intellect.cicd.deployment;

/**
 * FEATURE FLAGS
 * 
 * Memory Aid: "Feature Toggle" - Enable/disable features without deployment
 */
public class FeatureFlags {
    
    /**
     * ✅ GOOD: Feature Flag Implementation
     */
    static class FeatureFlagExample {
        
        public void featureFlags() {
            // ✅ GOOD: Feature flags
            /*
            - Deploy code with feature disabled
            - Enable feature via configuration
            - Gradual rollout
            - Instant rollback
            */
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Feature Flags ===");
    }
}

