package com.intellect.cicd.githubactions;

/**
 * GITHUB ACTIONS ANTI-PATTERNS
 */
public class GitHubActionsAntiPatterns {
    
    /**
     * ANTI-PATTERN: Using @main for actions
     */
    static class MainBranchAntiPattern {
        // ❌ BAD: uses: actions/checkout@main
        // ✅ GOOD: uses: actions/checkout@v3
    }
    
    /**
     * ANTI-PATTERN: No caching
     */
    static class NoCachingAntiPattern {
        // ❌ BAD: No caching
        // ✅ GOOD: Use actions/cache
    }
    
    /**
     * ANTI-PATTERN: Secrets in workflow
     */
    static class SecretsInWorkflowAntiPattern {
        // ❌ BAD: Hardcoded secrets
        // ✅ GOOD: Use secrets context
    }
    
    public static void main(String[] args) {
        System.out.println("=== GitHub Actions Anti-Patterns ===");
    }
}

