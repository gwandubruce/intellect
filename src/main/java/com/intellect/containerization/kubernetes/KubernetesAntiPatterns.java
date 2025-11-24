package com.intellect.containerization.kubernetes;

/**
 * KUBERNETES ANTI-PATTERNS
 * 
 * Common mistakes when using Kubernetes
 */
public class KubernetesAntiPatterns {
    
    /**
     * ANTI-PATTERN 1: Creating Pods Directly
     */
    static class DirectPodCreationAntiPattern {
        // ❌ BAD: kubectl run myapp --image=myapp:1.0.0
        // ✅ GOOD: Use Deployment
    }
    
    /**
     * ANTI-PATTERN 2: No Resource Limits
     */
    static class NoResourceLimitsAntiPattern {
        // ❌ BAD: No resources specified
        // ✅ GOOD: Set requests and limits
    }
    
    /**
     * ANTI-PATTERN 3: No Health Checks
     */
    static class NoHealthChecksAntiPattern {
        // ❌ BAD: No liveness/readiness probes
        // ✅ GOOD: Add probes
    }
    
    /**
     * ANTI-PATTERN 4: Secrets in ConfigMap
     */
    static class SecretsInConfigMapAntiPattern {
        // ❌ BAD: Secrets in ConfigMap
        // ✅ GOOD: Use Secrets
    }
    
    /**
     * ANTI-PATTERN 5: Using Latest Tag
     */
    static class LatestTagAntiPattern {
        // ❌ BAD: image: myapp:latest
        // ✅ GOOD: image: myapp:1.0.0
    }
    
    /**
     * ANTI-PATTERN 6: No Namespace Strategy
     */
    static class NoNamespaceStrategyAntiPattern {
        // ❌ BAD: Everything in default namespace
        // ✅ GOOD: Use namespaces for separation
    }
    
    /**
     * ANTI-PATTERN 7: Hardcoded Values
     */
    static class HardcodedValuesAntiPattern {
        // ❌ BAD: Hardcoded config in YAML
        // ✅ GOOD: Use ConfigMaps and Secrets
    }
    
    /**
     * ANTI-PATTERN 8: No Autoscaling
     */
    static class NoAutoscalingAntiPattern {
        // ❌ BAD: Fixed replica count
        // ✅ GOOD: Use HPA
    }
    
    public static void main(String[] args) {
        System.out.println("=== Kubernetes Anti-Patterns ===\n");
        System.out.println("1. Creating pods directly");
        System.out.println("2. No resource limits");
        System.out.println("3. No health checks");
        System.out.println("4. Secrets in ConfigMap");
        System.out.println("5. Using latest tag");
        System.out.println("6. No namespace strategy");
        System.out.println("7. Hardcoded values");
        System.out.println("8. No autoscaling");
    }
}

