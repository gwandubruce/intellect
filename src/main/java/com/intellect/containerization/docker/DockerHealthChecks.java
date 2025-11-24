package com.intellect.containerization.docker;

/**
 * DOCKER HEALTH CHECKS
 * 
 * Memory Aid: "Health Monitor" - Regular checkups to ensure container is healthy
 * 
 * Key Concepts:
 * 1. Health Check Command - Command to check health
 * 2. Interval - How often to check
 * 3. Timeout - Maximum time for check
 * 4. Retries - Number of failures before unhealthy
 * 5. Start Period - Grace period on startup
 * 
 * Benefits:
 * - Automatic health monitoring
 * - Integration with orchestration
 * - Automatic restart on failure
 * - Better reliability
 */
public class DockerHealthChecks {
    
    /**
     * ✅ GOOD: Basic Health Check
     * 
     * Simple HTTP health check
     */
    static class BasicHealthCheckExample {
        
        public void basicHealthCheck() {
            // ✅ GOOD: HTTP health check
            /*
            HEALTHCHECK --interval=30s --timeout=3s --start-period=40s --retries=3 \
                CMD curl -f http://localhost:8080/actuator/health || exit 1
            */
            
            // ✅ Parameters:
            // --interval: Check every 30 seconds
            // --timeout: 3 seconds max per check
            // --start-period: 40 seconds grace period on startup
            // --retries: 3 consecutive failures = unhealthy
        }
    }
    
    /**
     * ✅ GOOD: Application-Specific Health Check
     * 
     * Custom health check for your application
     */
    static class ApplicationHealthCheckExample {
        
        public void applicationHealthCheck() {
            // ✅ GOOD: Custom health check script
            /*
            HEALTHCHECK --interval=30s --timeout=5s --start-period=60s --retries=3 \
                CMD /app/healthcheck.sh || exit 1
            */
            
            // ✅ Health check script (healthcheck.sh):
            /*
            #!/bin/sh
            # Check if application is responding
            if curl -f http://localhost:8080/actuator/health; then
                # Check if database is accessible
                if nc -z db 3306; then
                    exit 0
                fi
            fi
            exit 1
            */
        }
    }
    
    /**
     * ✅ GOOD: Database Health Check
     * 
     * Check database connectivity
     */
    static class DatabaseHealthCheckExample {
        
        public void databaseHealthCheck() {
            // ✅ GOOD: Database health check
            /*
            HEALTHCHECK --interval=30s --timeout=5s --retries=3 \
                CMD mysqladmin ping -h localhost -u root -p$MYSQL_ROOT_PASSWORD || exit 1
            */
            
            // ✅ For PostgreSQL:
            /*
            HEALTHCHECK --interval=30s --timeout=5s --retries=3 \
                CMD pg_isready -U postgres || exit 1
            */
        }
    }
    
    /**
     * ✅ GOOD: Health Check with Dependencies
     * 
     * Check application and dependencies
     */
    static class DependencyHealthCheckExample {
        
        public void dependencyHealthCheck() {
            // ✅ GOOD: Check multiple dependencies
            /*
            HEALTHCHECK --interval=30s --timeout=10s --start-period=60s --retries=3 \
                CMD /app/healthcheck.sh || exit 1
            */
            
            // ✅ Health check script:
            /*
            #!/bin/sh
            # Check application
            if ! curl -f http://localhost:8080/actuator/health; then
                exit 1
            fi
            
            # Check database
            if ! nc -z db 3306; then
                exit 1
            fi
            
            # Check Redis
            if ! redis-cli -h redis ping; then
                exit 1
            fi
            
            exit 0
            */
        }
    }
    
    /**
     * ✅ GOOD: Health Check in Docker Compose
     */
    static class ComposeHealthCheckExample {
        
        public void composeHealthCheck() {
            // ✅ GOOD: docker-compose.yml
            /*
            services:
              app:
                build: .
                healthcheck:
                  test: ["CMD", "curl", "-f", "http://localhost:8080/actuator/health"]
                  interval: 30s
                  timeout: 3s
                  start_period: 40s
                  retries: 3
                depends_on:
                  db:
                    condition: service_healthy
              
              db:
                image: mysql:8.0
                healthcheck:
                  test: ["CMD", "mysqladmin", "ping", "-h", "localhost"]
                  interval: 10s
                  timeout: 5s
                  retries: 5
            */
        }
    }
    
    /**
     * ✅ GOOD: Liveness vs Readiness
     * 
     * Different checks for different purposes
     */
    static class LivenessReadinessExample {
        
        public void livenessReadiness() {
            // ✅ Liveness: Is container alive?
            // - Should restart if fails
            // - Checks if process is running
            /*
            HEALTHCHECK --interval=30s --timeout=3s --retries=3 \
                CMD curl -f http://localhost:8080/actuator/health/liveness || exit 1
            */
            
            // ✅ Readiness: Is container ready?
            // - Should not receive traffic if fails
            // - Checks if ready to serve
            /*
            HEALTHCHECK --interval=10s --timeout=2s --retries=3 \
                CMD curl -f http://localhost:8080/actuator/health/readiness || exit 1
            */
            
            // Note: Docker has one health check
            // Kubernetes has separate liveness/readiness probes
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Health Check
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
            // - No automatic health monitoring
            // - Orchestration can't detect failures
            // - Manual intervention required
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Health Check Too Frequent
     */
    static class HealthCheckTooFrequentAntiPattern {
        
        public void healthCheckTooFrequent() {
            // ❌ BAD: Too frequent health checks
            /*
            HEALTHCHECK --interval=1s --timeout=1s \
                CMD curl -f http://localhost:8080/health || exit 1
            */
            
            // ❌ PROBLEM:
            // - High CPU usage
            // - Network overhead
            // - Unnecessary load
            
            // ✅ GOOD: Reasonable interval
            /*
            HEALTHCHECK --interval=30s --timeout=3s \
                CMD curl -f http://localhost:8080/health || exit 1
            */
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Health Check Too Slow
     */
    static class HealthCheckTooSlowAntiPattern {
        
        public void healthCheckTooSlow() {
            // ❌ BAD: Slow health check
            /*
            HEALTHCHECK --interval=5m --timeout=60s \
                CMD curl -f http://localhost:8080/health || exit 1
            */
            
            // ❌ PROBLEM:
            // - Slow failure detection
            // - Poor user experience
            // - Delayed recovery
            
            // ✅ GOOD: Fast health check
            /*
            HEALTHCHECK --interval=30s --timeout=3s \
                CMD curl -f http://localhost:8080/health || exit 1
            */
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Docker Health Checks ===\n");
        System.out.println("1. Basic HTTP health check");
        System.out.println("2. Application-specific health check");
        System.out.println("3. Database health check");
        System.out.println("4. Health check with dependencies");
        System.out.println("5. Health check in Docker Compose");
        System.out.println("6. Liveness vs Readiness");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * HEALTH CHECK PARAMETERS:
 * - interval: How often to check
 * - timeout: Max time per check
 * - start-period: Grace period on startup
 * - retries: Failures before unhealthy
 * 
 * HEALTH CHECK COMMANDS:
 * - HTTP endpoint check
 * - Database connectivity
 * - Custom scripts
 * - Process checks
 * 
 * INTEGRATION:
 * - Docker Compose depends_on
 * - Kubernetes liveness/readiness probes
 * - Orchestration auto-restart
 * 
 * BEST PRACTICES:
 * 1. Always add health checks
 * 2. Use appropriate intervals (30s)
 * 3. Fast timeout (3-5s)
 * 4. Grace period on startup
 * 5. Check dependencies
 */

