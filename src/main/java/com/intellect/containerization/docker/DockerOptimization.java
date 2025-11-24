package com.intellect.containerization.docker;

/**
 * DOCKER OPTIMIZATION
 * 
 * Memory Aid: "Efficient Factory" - Optimize every step for speed and size
 * 
 * Key Areas:
 * 1. Layer Caching - Maximize cache hits
 * 2. Image Size - Minimize final image size
 * 3. Build Context - Reduce build context size
 * 4. Build Speed - Faster builds
 * 5. .dockerignore - Exclude unnecessary files
 * 
 * Benefits:
 * - Faster builds
 * - Smaller images
 * - Faster deployments
 * - Lower storage costs
 */
public class DockerOptimization {
    
    /**
     * ✅ GOOD: Optimize Layer Caching
     * 
     * Order instructions for maximum cache hits
     */
    static class LayerCachingExample {
        
        public void optimizeLayerCaching() {
            // ✅ GOOD: Optimized order
            /*
            # Base image (cached)
            FROM openjdk:17-jdk-slim
            
            # Install dependencies (cached if unchanged)
            RUN apt-get update && apt-get install -y curl && \
                rm -rf /var/lib/apt/lists/*
            
            # Copy dependency files (cached if unchanged)
            COPY pom.xml .
            COPY mvnw .
            COPY .mvn .mvn
            
            # Download dependencies (cached if pom.xml unchanged)
            RUN ./mvnw dependency:go-offline
            
            # Copy source code (changes frequently)
            COPY src ./src
            
            # Build (only runs if source changed)
            RUN ./mvnw package -DskipTests
            */
            
            // ✅ Benefits:
            // - Dependencies cached separately
            // - Only rebuilds when source changes
            // - Faster incremental builds
        }
    }
    
    /**
     * ✅ GOOD: Minimize Image Size
     * 
     * Use minimal base images and clean up
     */
    static class MinimizeImageSizeExample {
        
        public void minimizeImageSize() {
            // ✅ GOOD: Minimal image
            /*
            # Use slim/alpine base images
            FROM openjdk:17-jdk-slim  # Instead of openjdk:17-jdk
            
            # Clean up in same layer
            RUN apt-get update && apt-get install -y curl && \
                rm -rf /var/lib/apt/lists/* && \
                apt-get clean
            
            # Remove unnecessary files
            RUN rm -rf /tmp/* /var/tmp/*
            
            # Use multi-stage builds
            FROM maven:3.8-openjdk-17 AS builder
            # ... build ...
            
            FROM openjdk:17-jdk-slim
            COPY --from=builder /app/target/myapp.jar app.jar
            */
            
            // ✅ Image size reduction:
            // - Use alpine/slim images
            // - Multi-stage builds
            // - Remove package caches
            // - Remove build tools
        }
    }
    
    /**
     * ✅ GOOD: Optimize .dockerignore
     * 
     * Exclude unnecessary files from build context
     */
    static class DockerignoreOptimizationExample {
        
        public void optimizeDockerignore() {
            // ✅ GOOD: Comprehensive .dockerignore
            /*
            # Git
            .git
            .gitignore
            .gitattributes
            
            # IDE
            .idea
            .vscode
            *.iml
            .project
            .classpath
            .settings
            
            # Build artifacts
            target/
            build/
            out/
            *.class
            *.jar
            *.war
            *.ear
            
            # Dependencies
            node_modules/
            .m2/
            
            # Documentation
            README.md
            docs/
            *.md
            
            # Test files
            *.test
            test/
            tests/
            __tests__/
            
            # Environment files
            .env
            .env.local
            .env.*.local
            
            # Logs
            *.log
            logs/
            
            # Temporary files
            *.tmp
            *.temp
            .DS_Store
            Thumbs.db
            */
            
            // ✅ Benefits:
            // - Smaller build context
            // - Faster upload to Docker daemon
            // - No sensitive files included
        }
    }
    
    /**
     * ✅ GOOD: Combine RUN Commands
     * 
     * Reduce number of layers
     */
    static class CombineRunCommandsExample {
        
        public void combineRunCommands() {
            // ✅ GOOD: Combined RUN commands
            /*
            RUN apt-get update && \
                apt-get install -y \
                    curl \
                    wget \
                    git && \
                rm -rf /var/lib/apt/lists/* && \
                apt-get clean && \
                apt-get autoremove -y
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
            // - Smaller image
            // - Atomic operations
        }
    }
    
    /**
     * ✅ GOOD: Use BuildKit Cache
     * 
     * Leverage BuildKit for better caching
     */
    static class BuildKitCacheExample {
        
        public void buildKitCache() {
            // ✅ GOOD: BuildKit cache mounts
            /*
            # syntax=docker/dockerfile:1.4
            FROM maven:3.8-openjdk-17
            
            # Cache Maven dependencies
            RUN --mount=type=cache,target=/root/.m2 \
                mvn dependency:go-offline
            
            # Cache npm dependencies
            RUN --mount=type=cache,target=/root/.npm \
                npm ci
            */
            
            // ✅ Benefits:
            // - Persistent cache across builds
            // - Faster dependency downloads
            // - Better cache utilization
        }
    }
    
    /**
     * ✅ GOOD: Use Specific Base Image Versions
     * 
     * Avoid latest tag for better caching
     */
    static class SpecificBaseImageExample {
        
        public void specificBaseImage() {
            // ✅ GOOD: Specific version
            /*
            FROM openjdk:17.0.2-jdk-slim
            */
            
            // ❌ BAD: Latest tag
            /*
            FROM openjdk:latest
            */
            
            // ✅ Benefits:
            // - Predictable builds
            // - Better layer caching
            // - Reproducible images
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Large Build Context
     */
    static class LargeBuildContextAntiPattern {
        
        public void largeBuildContext() {
            // ❌ BAD: No .dockerignore, large context
            // docker build .
            // # Includes everything in directory
            
            // ❌ PROBLEM:
            // - Slow upload to Docker daemon
            // - Includes unnecessary files
            // - May include sensitive data
            
            // ✅ GOOD: Use .dockerignore
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Not Cleaning Up
     */
    static class NotCleaningUpAntiPattern {
        
        public void notCleaningUp() {
            // ❌ BAD: Not cleaning package cache
            /*
            RUN apt-get update && apt-get install -y curl
            # Package cache remains in image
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
     * ❌ BAD: Anti-Pattern - Copying Everything
     */
    static class CopyEverythingAntiPattern {
        
        public void copyEverything() {
            // ❌ BAD: Copy entire directory
            /*
            COPY . /app
            */
            
            // ❌ PROBLEM:
            // - Includes unnecessary files
            // - Invalidates cache frequently
            // - Larger build context
            
            // ✅ GOOD: Copy specific files
            /*
            COPY pom.xml .
            COPY src ./src
            */
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Docker Optimization ===\n");
        System.out.println("1. Optimize layer caching");
        System.out.println("2. Minimize image size");
        System.out.println("3. Use .dockerignore");
        System.out.println("4. Combine RUN commands");
        System.out.println("5. Use BuildKit cache");
        System.out.println("6. Use specific base image versions");
    }
}

/**
 * KEY OPTIMIZATION TECHNIQUES:
 * 
 * LAYER CACHING:
 * - Order instructions from least to most frequently changing
 * - Copy dependency files before source code
 * - Cache expensive operations
 * 
 * IMAGE SIZE:
 * - Use slim/alpine base images
 * - Multi-stage builds
 * - Remove package caches
 * - Remove build tools
 * 
 * BUILD CONTEXT:
 * - Use .dockerignore
 * - Copy specific files
 * - Minimize context size
 * 
 * BUILD SPEED:
 * - Combine RUN commands
 * - Use BuildKit cache
 * - Parallel builds when possible
 * 
 * BEST PRACTICES:
 * 1. Order for caching
 * 2. Use minimal base images
 * 3. Use .dockerignore
 * 4. Combine RUN commands
 * 5. Clean up in same layer
 * 6. Use multi-stage builds
 */

