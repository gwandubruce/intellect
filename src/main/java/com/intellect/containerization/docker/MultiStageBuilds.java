package com.intellect.containerization.docker;

/**
 * MULTI-STAGE BUILDS
 * 
 * Memory Aid: "Assembly Line" - Build in stages, keep only final product
 * 
 * Key Concepts:
 * 1. Build Stage - Compile and build application
 * 2. Runtime Stage - Minimal image with only runtime dependencies
 * 3. Intermediate Stages - Can have multiple build stages
 * 4. Stage Naming - Name stages for clarity
 * 
 * Benefits:
 * - Smaller final image size
 * - No build tools in production image
 * - Security (fewer dependencies)
 * - Faster deployments
 */
public class MultiStageBuilds {
    
    /**
     * ✅ GOOD: Basic Multi-Stage Build
     * 
     * Separate build and runtime stages
     */
    static class BasicMultiStageExample {
        
        public void basicMultiStage() {
            // ✅ GOOD: Multi-stage build
            /*
            # Build stage
            FROM maven:3.8-openjdk-17 AS builder
            WORKDIR /app
            COPY pom.xml .
            COPY src ./src
            RUN mvn clean package -DskipTests
            
            # Runtime stage
            FROM openjdk:17-jdk-slim
            WORKDIR /app
            COPY --from=builder /app/target/myapp.jar app.jar
            EXPOSE 8080
            CMD ["java", "-jar", "app.jar"]
            */
            
            // ✅ Benefits:
            // - Final image doesn't include Maven
            // - Smaller image size
            // - Only runtime dependencies
        }
    }
    
    /**
     * ✅ GOOD: Multi-Stage with Dependencies
     * 
     * Separate dependency download stage
     */
    static class DependencyStageExample {
        
        public void dependencyStage() {
            // ✅ GOOD: Dependency stage
            /*
            # Dependency stage
            FROM maven:3.8-openjdk-17 AS dependencies
            WORKDIR /app
            COPY pom.xml .
            RUN mvn dependency:go-offline
            
            # Build stage
            FROM maven:3.8-openjdk-17 AS builder
            WORKDIR /app
            COPY --from=dependencies /root/.m2 /root/.m2
            COPY pom.xml .
            COPY src ./src
            RUN mvn clean package -DskipTests
            
            # Runtime stage
            FROM openjdk:17-jdk-slim
            WORKDIR /app
            COPY --from=builder /app/target/myapp.jar app.jar
            EXPOSE 8080
            CMD ["java", "-jar", "app.jar"]
            */
            
            // ✅ Benefits:
            // - Dependencies cached separately
            // - Faster rebuilds when source changes
            // - Better layer caching
        }
    }
    
    /**
     * ✅ GOOD: Multi-Stage with Tests
     * 
     * Run tests in separate stage
     */
    static class TestStageExample {
        
        public void testStage() {
            // ✅ GOOD: Test stage
            /*
            # Build stage
            FROM maven:3.8-openjdk-17 AS builder
            WORKDIR /app
            COPY pom.xml .
            COPY src ./src
            RUN mvn clean package
            
            # Test stage
            FROM builder AS tester
            RUN mvn test
            
            # Runtime stage
            FROM openjdk:17-jdk-slim
            WORKDIR /app
            COPY --from=builder /app/target/myapp.jar app.jar
            EXPOSE 8080
            CMD ["java", "-jar", "app.jar"]
            */
            
            // ✅ Benefits:
            // - Tests run but don't affect final image
            // - Can fail build if tests fail
            // - Clean separation
        }
    }
    
    /**
     * ✅ GOOD: Multi-Stage for Frontend + Backend
     * 
     * Build frontend and backend separately
     */
    static class FrontendBackendExample {
        
        public void frontendBackend() {
            // ✅ GOOD: Frontend + Backend
            /*
            # Frontend build stage
            FROM node:18-alpine AS frontend-builder
            WORKDIR /app
            COPY frontend/package*.json ./
            RUN npm ci
            COPY frontend/ .
            RUN npm run build
            
            # Backend build stage
            FROM maven:3.8-openjdk-17 AS backend-builder
            WORKDIR /app
            COPY backend/pom.xml .
            COPY backend/src ./src
            RUN mvn clean package -DskipTests
            
            # Runtime stage
            FROM openjdk:17-jdk-slim
            WORKDIR /app
            COPY --from=backend-builder /app/target/myapp.jar app.jar
            COPY --from=frontend-builder /app/dist /app/static
            EXPOSE 8080
            CMD ["java", "-jar", "app.jar"]
            */
        }
    }
    
    /**
     * ✅ GOOD: Multi-Stage with Security Scanning
     * 
     * Scan in separate stage
     */
    static class SecurityScanStageExample {
        
        public void securityScanStage() {
            // ✅ GOOD: Security scan stage
            /*
            # Build stage
            FROM maven:3.8-openjdk-17 AS builder
            WORKDIR /app
            COPY pom.xml .
            COPY src ./src
            RUN mvn clean package -DskipTests
            
            # Security scan stage
            FROM aquasec/trivy:latest AS scanner
            COPY --from=builder /app/target/myapp.jar /app.jar
            RUN trivy fs --exit-code 1 --severity HIGH,CRITICAL /
            
            # Runtime stage
            FROM openjdk:17-jdk-slim
            WORKDIR /app
            COPY --from=builder /app/target/myapp.jar app.jar
            EXPOSE 8080
            CMD ["java", "-jar", "app.jar"]
            */
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Single Stage Build
     */
    static class SingleStageAntiPattern {
        
        public void singleStage() {
            // ❌ BAD: Single stage with build tools
            /*
            FROM maven:3.8-openjdk-17
            WORKDIR /app
            COPY . .
            RUN mvn clean package
            EXPOSE 8080
            CMD ["java", "-jar", "target/myapp.jar"]
            */
            
            // ❌ PROBLEM:
            // - Maven included in final image
            // - Larger image size
            // - Security risk (more dependencies)
            // - Slower deployments
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Copying Build Tools to Runtime
     */
    static class CopyBuildToolsAntiPattern {
        
        public void copyBuildTools() {
            // ❌ BAD: Copying build tools
            /*
            FROM maven:3.8-openjdk-17 AS builder
            WORKDIR /app
            COPY . .
            RUN mvn clean package
            
            FROM openjdk:17-jdk-slim
            COPY --from=builder /usr/bin/mvn /usr/bin/mvn  # ❌ Unnecessary
            COPY --from=builder /app/target/myapp.jar app.jar
            */
            
            // ❌ PROBLEM:
            // - Build tools in production
            // - Larger image
            // - Security risk
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Multi-Stage Builds ===\n");
        System.out.println("1. Separate build and runtime stages");
        System.out.println("2. Dependency caching stage");
        System.out.println("3. Test stage");
        System.out.println("4. Frontend + Backend builds");
        System.out.println("5. Security scanning stage");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * MULTI-STAGE BUILDS:
 * - Multiple FROM statements
 * - Each stage is independent
 * - Copy artifacts between stages
 * - Final stage is the image
 * 
 * STAGE NAMING:
 * - Use AS to name stages
 * - Makes Dockerfile readable
 * - Easy to reference stages
 * 
 * BENEFITS:
 * - Smaller final image
 * - No build tools in production
 * - Better security
 * - Faster deployments
 * 
 * BEST PRACTICES:
 * 1. Separate build and runtime
 * 2. Name stages clearly
 * 3. Only copy what's needed
 * 4. Don't copy build tools
 * 5. Use minimal base images
 */

