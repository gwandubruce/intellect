package com.intellect.containerization.fundamentals;

/**
 * DOCKER BASICS
 * 
 * Memory Aid: "Shipping Container" - Standardized container that works anywhere
 * 
 * Key Concepts:
 * 1. Image - Blueprint/template for containers
 * 2. Container - Running instance of an image
 * 3. Layer - Each instruction in Dockerfile creates a layer
 * 4. Registry - Repository for storing images (Docker Hub, ECR, GCR)
 * 5. Dockerfile - Instructions to build an image
 * 
 * Benefits:
 * - Consistency: Same environment everywhere
 * - Isolation: Containers don't interfere with each other
 * - Portability: Run anywhere Docker runs
 * - Efficiency: Share layers between images
 */
public class DockerBasics {
    
    /**
     * DOCKER IMAGE
     * 
     * Memory Aid: "Recipe" - Instructions to create something
     * 
     * An image is a read-only template used to create containers
     */
    static class DockerImage {
        
        /**
         * ✅ GOOD: Image Structure
         * 
         * Images are built from layers
         * Each layer represents a change
         * Layers are cached and shared
         */
        public void imageStructure() {
            // ✅ Image layers example:
            // Layer 1: Base OS (e.g., Ubuntu)
            // Layer 2: Java runtime
            // Layer 3: Application files
            // Layer 4: Configuration
            
            // ✅ Benefits:
            // - Layers are cached
            // - Only changed layers rebuild
            // - Multiple images share base layers
        }
        
        /**
         * ✅ GOOD: Image Tags
         * 
         * Tags identify image versions
         */
        public void imageTags() {
            // ✅ GOOD: Semantic versioning
            // myapp:1.0.0
            // myapp:latest
            // myapp:v1.0.0
            // myapp:1.0.0-alpine
            
            // ✅ Best practices:
            // - Use specific versions in production
            // - Avoid 'latest' in production
            // - Include metadata (OS, architecture)
        }
    }
    
    /**
     * DOCKER CONTAINER
     * 
     * Memory Aid: "Running Instance" - Active process from an image
     * 
     * A container is a running instance of an image
     */
    static class DockerContainer {
        
        /**
         * ✅ GOOD: Container Lifecycle
         */
        public void containerLifecycle() {
            // ✅ Container states:
            // 1. Created - Container created but not started
            // 2. Running - Container is active
            // 3. Paused - Container suspended
            // 4. Stopped - Container stopped
            // 5. Removed - Container deleted
            
            // Commands:
            // docker create - Create container
            // docker start - Start container
            // docker stop - Stop container
            // docker rm - Remove container
        }
        
        /**
         * ✅ GOOD: Container Isolation
         * 
         * Containers are isolated from host and each other
         */
        public void containerIsolation() {
            // ✅ Isolation features:
            // - Process isolation
            // - Network isolation
            // - File system isolation
            // - Resource limits (CPU, memory)
            
            // ✅ Benefits:
            // - Security
            // - No conflicts
            // - Predictable behavior
        }
    }
    
    /**
     * DOCKERFILE
     * 
     * Memory Aid: "Recipe Card" - Step-by-step instructions
     * 
     * Dockerfile contains instructions to build an image
     */
    static class DockerfileBasics {
        
        /**
         * ✅ GOOD: Basic Dockerfile Structure
         */
        public void basicDockerfile() {
            // ✅ GOOD: Basic Dockerfile
            /*
            # Base image
            FROM openjdk:17-jdk-slim
            
            # Working directory
            WORKDIR /app
            
            # Copy application files
            COPY target/myapp.jar app.jar
            
            # Expose port
            EXPOSE 8080
            
            # Run command
            CMD ["java", "-jar", "app.jar"]
            */
        }
        
        /**
         * ✅ GOOD: Dockerfile Instructions
         */
        public void dockerfileInstructions() {
            // ✅ Common instructions:
            // FROM - Base image
            // WORKDIR - Set working directory
            // COPY - Copy files from host
            // ADD - Copy files (with URL support)
            // RUN - Execute command during build
            // CMD - Default command when container starts
            // ENTRYPOINT - Command that always runs
            // ENV - Set environment variables
            // EXPOSE - Document port (doesn't publish)
            // VOLUME - Create mount point
            // USER - Set user for subsequent commands
        }
    }
    
    /**
     * DOCKER REGISTRY
     * 
     * Memory Aid: "App Store" - Repository for images
     * 
     * Registry stores and distributes Docker images
     */
    static class DockerRegistry {
        
        /**
         * ✅ GOOD: Registry Types
         */
        public void registryTypes() {
            // ✅ Public registries:
            // - Docker Hub (docker.io)
            // - Public cloud registries
            
            // ✅ Private registries:
            // - AWS ECR (Elastic Container Registry)
            // - Google GCR (Google Container Registry)
            // - Azure ACR (Azure Container Registry)
            // - Self-hosted (Harbor, Nexus)
            
            // ✅ Benefits of private registries:
            // - Security
            // - Control
            // - Compliance
            // - Performance (closer to deployment)
        }
        
        /**
         * ✅ GOOD: Image Naming Convention
         */
        public void imageNaming() {
            // ✅ Format: [registry/][namespace/]image[:tag]
            // 
            // Examples:
            // myapp:latest
            // docker.io/library/myapp:latest
            // myregistry.com/mycompany/myapp:1.0.0
            // 123456789012.dkr.ecr.us-east-1.amazonaws.com/myapp:latest
        }
    }
    
    /**
     * DOCKER COMMANDS
     * 
     * Essential Docker commands
     */
    static class DockerCommands {
        
        public void essentialCommands() {
            // ✅ Image commands:
            // docker build -t myapp:1.0.0 .  # Build image
            // docker images                  # List images
            // docker rmi myapp:1.0.0        # Remove image
            // docker pull myapp:1.0.0       # Pull from registry
            // docker push myapp:1.0.0       # Push to registry
            
            // ✅ Container commands:
            // docker run myapp:1.0.0        # Run container
            // docker ps                     # List running containers
            // docker ps -a                  # List all containers
            // docker stop <container-id>    # Stop container
            // docker start <container-id>   # Start container
            // docker logs <container-id>    # View logs
            // docker exec -it <container-id> /bin/bash  # Execute command
            
            // ✅ System commands:
            // docker system df              # Disk usage
            // docker system prune           # Clean up
            // docker info                   # System information
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Using Latest Tag in Production
     */
    static class LatestTagAntiPattern {
        
        public void latestTagInProduction() {
            // ❌ BAD: Using 'latest' in production
            // FROM openjdk:latest
            // docker run myapp:latest
            
            // ❌ PROBLEM:
            // - Unpredictable behavior
            // - Can't reproduce issues
            // - Breaking changes
            // - No version control
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Running as Root
     */
    static class RootUserAntiPattern {
        
        public void rootUser() {
            // ❌ BAD: Running as root
            // FROM openjdk:17-jdk-slim
            // # No USER instruction
            // CMD ["java", "-jar", "app.jar"]
            
            // ❌ PROBLEM:
            // - Security risk
            // - Container escape risk
            // - File permission issues
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Docker Basics ===\n");
        System.out.println("1. Image - Blueprint for containers");
        System.out.println("2. Container - Running instance");
        System.out.println("3. Dockerfile - Build instructions");
        System.out.println("4. Registry - Image repository");
        System.out.println("5. Layers - Cached build steps");
    }
}

/**
 * KEY CONCEPTS SUMMARY:
 * 
 * IMAGE:
 * - Read-only template
 * - Built from layers
 * - Tagged with versions
 * - Stored in registries
 * 
 * CONTAINER:
 * - Running instance of image
 * - Isolated environment
 * - Ephemeral (can be recreated)
 * - Has lifecycle states
 * 
 * DOCKERFILE:
 * - Instructions to build image
 * - Each instruction = layer
 * - Layers are cached
 * - Order matters for caching
 * 
 * REGISTRY:
 * - Stores images
 * - Public or private
 * - Push/pull images
 * - Version control
 * 
 * BEST PRACTICES:
 * 1. Use specific tags, not 'latest'
 * 2. Run as non-root user
 * 3. Minimize layers
 * 4. Use .dockerignore
 * 5. Keep images small
 */

