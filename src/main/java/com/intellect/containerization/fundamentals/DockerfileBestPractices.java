package com.intellect.containerization.fundamentals;

/**
 * DOCKERFILE BEST PRACTICES
 * 
 * Memory Aid: "Efficient Recipe" - Optimize each step for speed and quality
 * 
 * Key Principles:
 * 1. Layer Caching - Order instructions for maximum cache hits
 * 2. Minimize Layers - Combine RUN commands
 * 3. Use .dockerignore - Exclude unnecessary files
 * 4. Multi-stage Builds - Reduce final image size
 * 5. Security - Run as non-root, scan for vulnerabilities
 */
public class DockerfileBestPractices {
    
    /**
     * ✅ GOOD: Optimized Layer Ordering
     * 
     * Order instructions from least to most frequently changing
     */
    static class LayerOrderingExample {
        
        public void optimizedDockerfile() {
            // ✅ GOOD: Optimized order
            /*
            # Base image (rarely changes)
            FROM openjdk:17-jdk-slim
            
            # Install dependencies (changes less frequently)
            RUN apt-get update && apt-get install -y \
                curl \
                && rm -rf /var/lib/apt/lists/*
            
            # Set working directory
            WORKDIR /app
            
            # Copy dependency files first (changes less frequently)
            COPY pom.xml .
            COPY mvnw .
            COPY .mvn .mvn
            
            # Download dependencies (cached if pom.xml unchanged)
            RUN ./mvnw dependency:go-offline
            
            # Copy source code last (changes most frequently)
            COPY src ./src
            
            # Build application
            RUN ./mvnw package -DskipTests
            
            # Expose port
            EXPOSE 8080
            
            # Run as non-root user
            RUN useradd -m appuser && chown -R appuser:appuser /app
            USER appuser
            
            # Start application
            CMD ["java", "-jar", "target/myapp.jar"]
            */
            
            // ✅ Benefits:
            // - Dependencies cached if source changes
            // - Base layers cached across builds
            // - Faster rebuilds
        }
    }
    
    /**
     * ✅ GOOD: Minimize Layers
     * 
     * Combine RUN commands to reduce layers
     */
    static class MinimizeLayersExample {
        
        public void minimizeLayers() {
            // ✅ GOOD: Combine RUN commands
            /*
            RUN apt-get update && \
                apt-get install -y \
                    curl \
                    wget \
                    git && \
                rm -rf /var/lib/apt/lists/* && \
                apt-get clean
            */
            
            // ❌ BAD: Multiple RUN commands
            /*
            RUN apt-get update
            RUN apt-get install -y curl
            RUN apt-get install -y wget
            RUN apt-get install -y git
            RUN rm -rf /var/lib/apt/lists/*
            */
            
            // ✅ Benefits:
            // - Fewer layers
            // - Smaller image size
            // - Faster builds
        }
    }
    
    /**
     * ✅ GOOD: Use .dockerignore
     * 
     * Exclude unnecessary files from build context
     */
    static class DockerignoreExample {
        
        public void dockerignoreFile() {
            // ✅ GOOD: .dockerignore file
            /*
            # Git
            .git
            .gitignore
            
            # IDE
            .idea
            .vscode
            *.iml
            
            # Build artifacts
            target/
            build/
            *.class
            *.jar
            *.war
            
            # Documentation
            README.md
            docs/
            
            # Test files
            *.test
            test/
            
            # Environment files
            .env
            .env.local
            */
            
            // ✅ Benefits:
            // - Smaller build context
            // - Faster builds
            // - No sensitive files in image
        }
    }
    
    /**
     * ✅ GOOD: Security Best Practices
     */
    static class SecurityBestPractices {
        
        public void secureDockerfile() {
            // ✅ GOOD: Secure Dockerfile
            /*
            # Use specific base image version
            FROM openjdk:17-jdk-slim@sha256:abc123...
            
            # Create non-root user
            RUN groupadd -r appuser && useradd -r -g appuser appuser
            
            # Set working directory
            WORKDIR /app
            
            # Copy files with correct ownership
            COPY --chown=appuser:appuser target/myapp.jar app.jar
            
            # Switch to non-root user
            USER appuser
            
            # Don't expose unnecessary ports
            EXPOSE 8080
            
            # Use exec form for CMD
            CMD ["java", "-jar", "app.jar"]
            */
            
            // ✅ Security practices:
            // - Use specific image versions
            // - Run as non-root user
            // - Use .dockerignore
            // - Scan for vulnerabilities
            // - Don't include secrets
        }
    }
    
    /**
     * ✅ GOOD: Health Checks
     * 
     * Add health checks to Dockerfile
     */
    static class HealthCheckExample {
        
        public void healthCheck() {
            // ✅ GOOD: Health check
            /*
            HEALTHCHECK --interval=30s --timeout=3s --start-period=40s --retries=3 \
                CMD curl -f http://localhost:8080/actuator/health || exit 1
            */
            
            // ✅ Benefits:
            // - Container health monitoring
            // - Automatic restart on failure
            // - Integration with orchestration
        }
    }
    
    /**
     * ✅ GOOD: Environment Variables
     * 
     * Use ENV for configuration
     */
    static class EnvironmentVariablesExample {
        
        public void environmentVariables() {
            // ✅ GOOD: Environment variables
            /*
            # Build-time variables
            ARG JAVA_OPTS="-Xmx512m"
            
            # Runtime variables
            ENV JAVA_OPTS=${JAVA_OPTS}
            ENV APP_ENV=production
            ENV LOG_LEVEL=INFO
            
            # Use in CMD
            CMD ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
            */
            
            // ✅ Benefits:
            // - Configurable without rebuild
            // - Environment-specific values
            // - No hardcoded values
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Copy Everything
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
            // - May include secrets
            // - Slow builds
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Installing Unnecessary Packages
     */
    static class UnnecessaryPackagesAntiPattern {
        
        public void unnecessaryPackages() {
            // ❌ BAD: Installing unnecessary packages
            /*
            RUN apt-get update && apt-get install -y \
                curl \
                wget \
                git \
                vim \
                nano \
                htop \
                net-tools
            */
            
            // ❌ PROBLEM:
            // - Larger image size
            // - More attack surface
            // - Slower builds
            // - Unnecessary dependencies
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Not Cleaning Up
     */
    static class NotCleaningUpAntiPattern {
        
        public void notCleaningUp() {
            // ❌ BAD: Not cleaning up package cache
            /*
            RUN apt-get update && apt-get install -y curl
            */
            
            // ❌ PROBLEM:
            // - Package cache remains
            // - Larger image size
            // - Wasted space
            
            // ✅ GOOD: Clean up
            /*
            RUN apt-get update && apt-get install -y curl && \
                rm -rf /var/lib/apt/lists/* && \
                apt-get clean
            */
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Dockerfile Best Practices ===\n");
        System.out.println("1. Optimize layer ordering for caching");
        System.out.println("2. Minimize layers by combining commands");
        System.out.println("3. Use .dockerignore to exclude files");
        System.out.println("4. Run as non-root user");
        System.out.println("5. Add health checks");
        System.out.println("6. Use environment variables");
        System.out.println("7. Clean up package caches");
    }
}

/**
 * KEY BEST PRACTICES:
 * 
 * LAYER ORDERING:
 * - Order from least to most frequently changing
 * - Copy dependency files before source code
 * - Cache expensive operations
 * 
 * MINIMIZE LAYERS:
 * - Combine RUN commands
 * - Use && to chain commands
 * - Clean up in same layer
 * 
 * SECURITY:
 * - Use specific image versions
 * - Run as non-root user
 * - Don't include secrets
 * - Scan for vulnerabilities
 * 
 * OPTIMIZATION:
 * - Use .dockerignore
 * - Multi-stage builds
 * - Clean up package caches
 * - Minimize installed packages
 * 
 * BEST PRACTICES:
 * 1. Order instructions for caching
 * 2. Minimize layers
 * 3. Use .dockerignore
 * 4. Run as non-root
 * 5. Add health checks
 * 6. Use environment variables
 * 7. Clean up after installs
 */

