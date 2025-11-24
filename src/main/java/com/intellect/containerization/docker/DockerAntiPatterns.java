package com.intellect.containerization.docker;

/**
 * DOCKER ANTI-PATTERNS
 * 
 * Common mistakes when using Docker
 * 
 * These patterns work in small scale but fail at production scale
 */
public class DockerAntiPatterns {
    
    /**
     * ANTI-PATTERN 1: Running as Root
     * 
     * Problem: Security risk, container escape vulnerability
     */
    static class RootUserAntiPattern {
        
        public void rootUser() {
            // ❌ BAD: Running as root
            /*
            FROM openjdk:17-jdk-slim
            # No USER instruction
            CMD ["java", "-jar", "app.jar"]
            */
            
            // ❌ PROBLEM:
            // - Security risk
            // - Container escape vulnerability
            // - File permission issues
            // - Compliance violations
        }
    }
    
    /**
     * ANTI-PATTERN 2: Using Latest Tag
     * 
     * Problem: Unpredictable behavior, breaking changes
     */
    static class LatestTagAntiPattern {
        
        public void latestTag() {
            // ❌ BAD: Using latest tag
            /*
            FROM openjdk:latest
            FROM node:latest
            */
            
            // ❌ PROBLEM:
            // - Unpredictable builds
            // - Breaking changes
            // - Can't reproduce issues
            // - No version control
        }
    }
    
    /**
     * ANTI-PATTERN 3: Large Images
     * 
     * Problem: Slow deployments, high storage costs
     */
    static class LargeImagesAntiPattern {
        
        public void largeImages() {
            // ❌ BAD: Large base image with unnecessary tools
            /*
            FROM ubuntu:latest
            RUN apt-get update && apt-get install -y \
                curl wget git vim nano htop net-tools \
                build-essential python3 nodejs npm
            # Application only needs Java
            */
            
            // ❌ PROBLEM:
            // - Slow deployments
            // - High storage costs
            // - Larger attack surface
            // - Slower startup
            
            // ✅ GOOD: Minimal base image
            /*
            FROM openjdk:17-jdk-slim
            # Only what's needed
            */
        }
    }
    
    /**
     * ANTI-PATTERN 4: Secrets in Images
     * 
     * Problem: Security breach, secrets in image layers
     */
    static class SecretsInImageAntiPattern {
        
        public void secretsInImage() {
            // ❌ BAD: Secrets in Dockerfile
            /*
            ENV DB_PASSWORD=mysecretpassword
            ENV API_KEY=secretkey123
            COPY .env /app/.env
            */
            
            // ❌ PROBLEM:
            // - Secrets in image layers
            // - Visible in image history
            // - Security breach
            // - Can't rotate secrets
        }
    }
    
    /**
     * ANTI-PATTERN 5: No Health Checks
     * 
     * Problem: No automatic health monitoring
     */
    static class NoHealthCheckAntiPattern {
        
        public void noHealthCheck() {
            // ❌ BAD: No health check
            /*
            FROM openjdk:17-jdk-slim
            CMD ["java", "-jar", "app.jar"]
            # No HEALTHCHECK instruction
            */
            
            // ❌ PROBLEM:
            // - No automatic monitoring
            // - Orchestration can't detect failures
            // - Manual intervention required
        }
    }
    
    /**
     * ANTI-PATTERN 6: Copying Everything
     * 
     * Problem: Large build context, cache invalidation
     */
    static class CopyEverythingAntiPattern {
        
        public void copyEverything() {
            // ❌ BAD: Copy entire directory
            /*
            COPY . /app
            */
            
            // ❌ PROBLEM:
            // - Includes unnecessary files
            // - Large build context
            // - Cache invalidation
            // - May include secrets
            
            // ✅ GOOD: Copy specific files
            /*
            COPY pom.xml .
            COPY src ./src
            */
        }
    }
    
    /**
     * ANTI-PATTERN 7: Not Using .dockerignore
     * 
     * Problem: Large build context, includes sensitive files
     */
    static class NoDockerignoreAntiPattern {
        
        public void noDockerignore() {
            // ❌ BAD: No .dockerignore
            // # Everything in directory included in build context
            
            // ❌ PROBLEM:
            // - Large build context
            // - Slow upload to Docker daemon
            // - May include sensitive files
            // - Includes build artifacts
        }
    }
    
    /**
     * ANTI-PATTERN 8: Single Stage Builds
     * 
     * Problem: Build tools in production image
     */
    static class SingleStageBuildAntiPattern {
        
        public void singleStageBuild() {
            // ❌ BAD: Single stage with build tools
            /*
            FROM maven:3.8-openjdk-17
            COPY . .
            RUN mvn clean package
            CMD ["java", "-jar", "target/app.jar"]
            */
            
            // ❌ PROBLEM:
            // - Maven in production image
            // - Larger image size
            // - Security risk
            // - Unnecessary dependencies
        }
    }
    
    /**
     * ANTI-PATTERN 9: Not Cleaning Up
     * 
     * Problem: Large image size, wasted space
     */
    static class NotCleaningUpAntiPattern {
        
        public void notCleaningUp() {
            // ❌ BAD: Not cleaning package cache
            /*
            RUN apt-get update && apt-get install -y curl
            # Package cache remains
            */
            
            // ❌ PROBLEM:
            // - Larger image size
            // - Wasted space
            // - Slower deployments
            
            // ✅ GOOD: Clean up
            /*
            RUN apt-get update && apt-get install -y curl && \
                rm -rf /var/lib/apt/lists/* && \
                apt-get clean
            */
        }
    }
    
    /**
     * ANTI-PATTERN 10: Logging to Files
     * 
     * Problem: Logs lost, disk space issues
     */
    static class LoggingToFilesAntiPattern {
        
        public void loggingToFiles() {
            // ❌ BAD: Logging to files in container
            /*
            # Application writes to /app/logs/app.log
            # Logs lost when container removed
            */
            
            // ❌ PROBLEM:
            // - Logs lost on container removal
            // - Can't access logs easily
            // - Disk space issues
            // - No centralized collection
            
            // ✅ GOOD: Log to stdout/stderr
            // System.out.println("Log message");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Docker Anti-Patterns ===\n");
        System.out.println("1. Running as root");
        System.out.println("2. Using latest tag");
        System.out.println("3. Large images");
        System.out.println("4. Secrets in images");
        System.out.println("5. No health checks");
        System.out.println("6. Copying everything");
        System.out.println("7. Not using .dockerignore");
        System.out.println("8. Single stage builds");
        System.out.println("9. Not cleaning up");
        System.out.println("10. Logging to files");
    }
}

/**
 * COMMON ANTI-PATTERNS SUMMARY:
 * 
 * SECURITY:
 * - Running as root
 * - Secrets in images
 * - No security scanning
 * 
 * IMAGE SIZE:
 * - Large base images
 * - Build tools in production
 * - Not cleaning up
 * 
 * BUILD:
 * - Using latest tag
 * - Copying everything
 * - No .dockerignore
 * - Single stage builds
 * 
 * OPERATIONS:
 * - No health checks
 * - Logging to files
 * - No monitoring
 * 
 * HOW TO AVOID:
 * 1. Run as non-root user
 * 2. Use specific image versions
 * 3. Use multi-stage builds
 * 4. Use .dockerignore
 * 5. Clean up after installs
 * 6. Add health checks
 * 7. Log to stdout/stderr
 * 8. Never include secrets
 * 9. Use minimal base images
 * 10. Monitor containers
 */

