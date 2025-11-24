package com.intellect.containerization.antipatterns;

/**
 * CONTAINERIZATION ANTI-PATTERNS
 * 
 * Common mistakes in containerization
 */
public class ContainerizationAntiPatterns {
    
    /**
     * ANTI-PATTERN: Running as root
     */
    static class RootUserAntiPattern {
        // ❌ BAD: No USER instruction
        // ✅ GOOD: Run as non-root user
    }
    
    /**
     * ANTI-PATTERN: Using latest tag
     */
    static class LatestTagAntiPattern {
        // ❌ BAD: FROM openjdk:latest
        // ✅ GOOD: FROM openjdk:17.0.2-jdk-slim
    }
    
    /**
     * ANTI-PATTERN: Large images
     */
    static class LargeImagesAntiPattern {
        // ❌ BAD: Large base images with unnecessary tools
        // ✅ GOOD: Minimal base images, multi-stage builds
    }
    
    /**
     * ANTI-PATTERN: Secrets in images
     */
    static class SecretsInImageAntiPattern {
        // ❌ BAD: ENV DB_PASSWORD=secret
        // ✅ GOOD: Use secrets management
    }
    
    /**
     * ANTI-PATTERN: No health checks
     */
    static class NoHealthCheckAntiPattern {
        // ❌ BAD: No HEALTHCHECK
        // ✅ GOOD: Add health checks
    }
    
    public static void main(String[] args) {
        System.out.println("=== Containerization Anti-Patterns ===");
    }
}

