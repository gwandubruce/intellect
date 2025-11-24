package com.intellect.containerization.fundamentals;

/**
 * DOCKER SECURITY
 * 
 * Memory Aid: "Fortress" - Multiple layers of security
 * 
 * Key Principles:
 * 1. Least Privilege - Run with minimum required permissions
 * 2. Image Security - Use trusted base images, scan for vulnerabilities
 * 3. Network Security - Isolate networks, limit exposure
 * 4. Secrets Management - Never hardcode secrets
 * 5. Resource Limits - Prevent resource exhaustion attacks
 * 
 * Benefits:
 * - Reduced attack surface
 * - Compliance
 * - Defense in depth
 * - Risk mitigation
 */
public class DockerSecurity {
    
    /**
     * ✅ GOOD: Run as Non-Root User
     * 
     * Least privilege principle
     */
    static class NonRootUserExample {
        
        public void nonRootUser() {
            // ✅ GOOD: Create and use non-root user
            /*
            FROM openjdk:17-jdk-slim
            
            # Create non-root user
            RUN groupadd -r appuser && \
                useradd -r -g appuser -u 1000 appuser
            
            # Set ownership
            COPY --chown=appuser:appuser app.jar /app/app.jar
            
            # Switch to non-root user
            USER appuser
            
            CMD ["java", "-jar", "/app/app.jar"]
            */
            
            // ✅ Benefits:
            // - Reduced attack surface
            // - Container escape mitigation
            // - File permission security
        }
    }
    
    /**
     * ✅ GOOD: Use Specific Image Versions
     * 
     * Avoid 'latest' tag
     */
    static class SpecificImageVersionsExample {
        
        public void specificImageVersions() {
            // ✅ GOOD: Specific version with digest
            /*
            FROM openjdk:17-jdk-slim@sha256:abc123...
            */
            
            // ✅ GOOD: Specific version tag
            /*
            FROM openjdk:17.0.2-jdk-slim
            */
            
            // ❌ BAD: Latest tag
            /*
            FROM openjdk:latest
            */
            
            // ✅ Benefits:
            // - Reproducible builds
            // - Known vulnerabilities
            // - Version control
        }
    }
    
    /**
     * ✅ GOOD: Scan Images for Vulnerabilities
     * 
     * Regular security scanning
     */
    static class ImageScanningExample {
        
        public void imageScanning() {
            // ✅ GOOD: Scan images
            // docker scan myapp:1.0.0
            // trivy image myapp:1.0.0
            // snyk test --docker myapp:1.0.0
            
            // ✅ Integrate in CI/CD:
            // - Scan on build
            // - Block vulnerable images
            // - Regular scans
            // - Update base images
            
            // ✅ Benefits:
            // - Early detection
            // - Compliance
            // - Risk mitigation
        }
    }
    
    /**
     * ✅ GOOD: Secrets Management
     * 
     * Never hardcode secrets
     */
    static class SecretsManagementExample {
        
        public void secretsManagement() {
            // ✅ GOOD: Use Docker secrets (Swarm)
            /*
            # docker-compose.yml
            services:
              app:
                secrets:
                  - db_password
            secrets:
              db_password:
                external: true
            */
            
            // ✅ GOOD: Use environment variables
            // docker run -e DB_PASSWORD=${DB_PASSWORD} myapp
            
            // ✅ GOOD: Use secret management tools
            // - HashiCorp Vault
            // - AWS Secrets Manager
            // - Azure Key Vault
            // - Kubernetes Secrets
            
            // ❌ BAD: Hardcoded secrets
            /*
            ENV DB_PASSWORD=mysecretpassword
            */
        }
    }
    
    /**
     * ✅ GOOD: Resource Limits
     * 
     * Prevent resource exhaustion
     */
    static class ResourceLimitsExample {
        
        public void resourceLimits() {
            // ✅ GOOD: Set resource limits
            // docker run --memory=512m --cpus=1.0 myapp
            
            // ✅ GOOD: Docker Compose
            /*
            services:
              app:
                deploy:
                  resources:
                    limits:
                      cpus: '1.0'
                      memory: 512M
                    reservations:
                      cpus: '0.5'
                      memory: 256M
            */
            
            // ✅ Benefits:
            // - Prevent DoS
            // - Fair resource allocation
            // - Predictable performance
        }
    }
    
    /**
     * ✅ GOOD: Read-Only Root Filesystem
     * 
     * Immutable container filesystem
     */
    static class ReadOnlyFilesystemExample {
        
        public void readOnlyFilesystem() {
            // ✅ GOOD: Read-only root filesystem
            // docker run --read-only myapp
            
            // ✅ GOOD: With tmpfs for writable directories
            // docker run --read-only --tmpfs /tmp --tmpfs /var/cache myapp
            
            // ✅ Benefits:
            // - Prevents file system attacks
            // - Immutability
            // - Security hardening
        }
    }
    
    /**
     * ✅ GOOD: Network Security
     * 
     * Isolate and limit network access
     */
    static class NetworkSecurityExample {
        
        public void networkSecurity() {
            // ✅ GOOD: Isolated networks
            // docker network create --internal secure-network
            // docker run --network secure-network myapp
            
            // ✅ GOOD: Limit exposed ports
            // docker run -p 127.0.0.1:8080:8080 myapp  # Only localhost
            
            // ✅ GOOD: Use firewall rules
            // - Limit container-to-container communication
            // - Restrict external access
            // - Use network policies (Kubernetes)
        }
    }
    
    /**
     * ✅ GOOD: Security Scanning in CI/CD
     */
    static class SecurityScanningCICDExample {
        
        public void securityScanningCICD() {
            // ✅ GOOD: Scan in pipeline
            /*
            # GitHub Actions example
            - name: Scan image
              run: |
                docker scan myapp:${{ github.sha }}
                trivy image myapp:${{ github.sha }}
            
            - name: Fail on high severity
              run: |
                trivy image --exit-code 1 --severity HIGH,CRITICAL myapp:${{ github.sha }}
            */
            
            // ✅ Benefits:
            // - Automated scanning
            // - Early detection
            // - Block vulnerable images
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Running as Root
     */
    static class RootUserSecurityAntiPattern {
        
        public void rootUserSecurity() {
            // ❌ BAD: Running as root
            /*
            FROM openjdk:17-jdk-slim
            # No USER instruction
            CMD ["java", "-jar", "app.jar"]
            */
            
            // ❌ PROBLEM:
            // - Full system access if escaped
            // - Security risk
            // - Compliance issues
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Including Secrets in Images
     */
    static class SecretsInImageAntiPattern {
        
        public void secretsInImage() {
            // ❌ BAD: Secrets in Dockerfile
            /*
            ENV DB_PASSWORD=mysecretpassword
            ENV API_KEY=secretkey123
            */
            
            // ❌ BAD: Secrets in code
            /*
            COPY .env /app/.env
            */
            
            // ❌ PROBLEM:
            // - Secrets in image layers
            // - Visible in image history
            // - Security breach
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Resource Limits
     */
    static class NoResourceLimitsAntiPattern {
        
        public void noResourceLimits() {
            // ❌ BAD: No resource limits
            // docker run myapp
            
            // ❌ PROBLEM:
            // - Resource exhaustion
            // - DoS vulnerability
            // - Affects other containers
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Docker Security ===\n");
        System.out.println("1. Run as non-root user");
        System.out.println("2. Use specific image versions");
        System.out.println("3. Scan images for vulnerabilities");
        System.out.println("4. Manage secrets properly");
        System.out.println("5. Set resource limits");
        System.out.println("6. Use read-only filesystem");
        System.out.println("7. Secure networking");
    }
}

/**
 * KEY SECURITY PRACTICES:
 * 
 * LEAST PRIVILEGE:
 * - Run as non-root user
 * - Minimal permissions
 * - Read-only filesystem
 * 
 * IMAGE SECURITY:
 * - Specific versions
 * - Scan for vulnerabilities
 * - Trusted base images
 * - Regular updates
 * 
 * SECRETS:
 * - Never hardcode
 * - Use secret management
 * - Environment variables
 * - External secret stores
 * 
 * RESOURCE LIMITS:
 * - CPU limits
 * - Memory limits
 * - Prevent exhaustion
 * 
 * NETWORK SECURITY:
 * - Isolated networks
 * - Limited port exposure
 * - Firewall rules
 * 
 * BEST PRACTICES:
 * 1. Run as non-root
 * 2. Use specific image versions
 * 3. Scan images regularly
 * 4. Never hardcode secrets
 * 5. Set resource limits
 * 6. Use read-only filesystem
 * 7. Isolate networks
 */

