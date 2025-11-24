package com.intellect.containerization.fundamentals;

/**
 * DOCKER COMPOSE
 * 
 * Memory Aid: "Orchestra Conductor" - Coordinates multiple containers
 * 
 * Key Concepts:
 * 1. Multi-container Applications - Define and run multiple containers
 * 2. Service Definition - Each service is a container
 * 3. Networking - Containers can communicate via service names
 * 4. Volumes - Shared data between containers and host
 * 5. Environment Variables - Configuration management
 * 
 * Benefits:
 * - Single command to start entire stack
 * - Service discovery via service names
 * - Isolated networks
 * - Volume management
 */
public class DockerComposeExample {
    
    /**
     * ✅ GOOD: Basic Docker Compose File
     */
    static class BasicComposeExample {
        
        public void basicComposeFile() {
            // ✅ GOOD: docker-compose.yml
            /*
            version: '3.8'
            
            services:
              app:
                build: .
                ports:
                  - "8080:8080"
                environment:
                  - SPRING_PROFILES_ACTIVE=production
                  - DB_HOST=db
                depends_on:
                  - db
                networks:
                  - app-network
              
              db:
                image: mysql:8.0
                environment:
                  - MYSQL_ROOT_PASSWORD=rootpassword
                  - MYSQL_DATABASE=myapp
                volumes:
                  - db-data:/var/lib/mysql
                networks:
                  - app-network
              
              redis:
                image: redis:7-alpine
                ports:
                  - "6379:6379"
                networks:
                  - app-network
            
            volumes:
              db-data:
            
            networks:
              app-network:
                driver: bridge
            */
        }
    }
    
    /**
     * ✅ GOOD: Service Dependencies
     * 
     * Define service startup order
     */
    static class ServiceDependenciesExample {
        
        public void serviceDependencies() {
            // ✅ GOOD: Using depends_on
            /*
            services:
              app:
                depends_on:
                  - db
                  - redis
                # App waits for db and redis to start
              
              db:
                image: mysql:8.0
              
              redis:
                image: redis:7-alpine
            */
            
            // ✅ Better: Health checks with depends_on
            /*
            services:
              app:
                depends_on:
                  db:
                    condition: service_healthy
                  redis:
                    condition: service_started
              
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
     * ✅ GOOD: Environment Variables
     * 
     * Externalize configuration
     */
    static class EnvironmentVariablesExample {
        
        public void environmentVariables() {
            // ✅ GOOD: Using .env file
            /*
            # .env file
            DB_PASSWORD=secretpassword
            REDIS_PASSWORD=redispassword
            APP_PORT=8080
            */
            
            // ✅ GOOD: docker-compose.yml
            /*
            services:
              app:
                build: .
                environment:
                  - DB_PASSWORD=${DB_PASSWORD}
                  - REDIS_PASSWORD=${REDIS_PASSWORD}
                env_file:
                  - .env
              
              db:
                image: mysql:8.0
                environment:
                  - MYSQL_ROOT_PASSWORD=${DB_PASSWORD}
            */
        }
    }
    
    /**
     * ✅ GOOD: Volume Management
     * 
     * Persistent data storage
     */
    static class VolumeManagementExample {
        
        public void volumeManagement() {
            // ✅ GOOD: Named volumes
            /*
            services:
              db:
                image: mysql:8.0
                volumes:
                  - db-data:/var/lib/mysql
                  - ./init.sql:/docker-entrypoint-initdb.d/init.sql:ro
              
              app:
                volumes:
                  - ./logs:/app/logs
                  - app-cache:/app/cache
            
            volumes:
              db-data:
                driver: local
              app-cache:
                driver: local
            */
            
            // ✅ Volume types:
            // - Named volumes: Managed by Docker
            // - Bind mounts: Host path
            // - tmpfs: In-memory (Linux only)
        }
    }
    
    /**
     * ✅ GOOD: Networking
     * 
     * Container communication
     */
    static class NetworkingExample {
        
        public void networking() {
            // ✅ GOOD: Custom networks
            /*
            services:
              app:
                networks:
                  - frontend
                  - backend
              
              db:
                networks:
                  - backend
              
              nginx:
                networks:
                  - frontend
            
            networks:
              frontend:
                driver: bridge
              backend:
                driver: bridge
            */
            
            // ✅ Service discovery:
            // - Containers can reach each other by service name
            // - app can connect to db using "db" as hostname
            // - Isolated network per stack
        }
    }
    
    /**
     * ✅ GOOD: Multi-Environment Compose
     * 
     * Different configurations for dev/prod
     */
    static class MultiEnvironmentExample {
        
        public void multiEnvironment() {
            // ✅ GOOD: docker-compose.override.yml for dev
            /*
            # docker-compose.yml (base)
            services:
              app:
                build: .
                environment:
                  - SPRING_PROFILES_ACTIVE=production
            
            # docker-compose.override.yml (dev - auto-loaded)
            services:
              app:
                volumes:
                  - ./src:/app/src  # Hot reload
                environment:
                  - SPRING_PROFILES_ACTIVE=dev
                  - DEBUG=true
            */
            
            // ✅ GOOD: Separate files
            /*
            # docker-compose.prod.yml
            services:
              app:
                restart: always
                deploy:
                  replicas: 3
            */
            
            // Usage:
            // docker-compose up                    # Uses override for dev
            // docker-compose -f docker-compose.yml -f docker-compose.prod.yml up
        }
    }
    
    /**
     * ✅ GOOD: Resource Limits
     * 
     * Control container resources
     */
    static class ResourceLimitsExample {
        
        public void resourceLimits() {
            // ✅ GOOD: Resource limits
            /*
            services:
              app:
                deploy:
                  resources:
                    limits:
                      cpus: '0.5'
                      memory: 512M
                    reservations:
                      cpus: '0.25'
                      memory: 256M
            */
            
            // ✅ Benefits:
            // - Prevent resource exhaustion
            // - Fair resource allocation
            // - Predictable performance
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Hardcoded Secrets
     */
    static class HardcodedSecretsAntiPattern {
        
        public void hardcodedSecrets() {
            // ❌ BAD: Secrets in compose file
            /*
            services:
              db:
                environment:
                  - MYSQL_ROOT_PASSWORD=mysecretpassword
            */
            
            // ❌ PROBLEM:
            // - Secrets in version control
            // - Security risk
            // - Not environment-specific
            
            // ✅ GOOD: Use .env file or secrets
            /*
            services:
              db:
                environment:
                  - MYSQL_ROOT_PASSWORD=${DB_PASSWORD}
                secrets:
                  - db_password
            secrets:
              db_password:
                file: ./secrets/db_password.txt
            */
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Health Checks
     */
    static class NoHealthChecksAntiPattern {
        
        public void noHealthChecks() {
            // ❌ BAD: No health checks
            /*
            services:
              app:
                depends_on:
                  - db
            */
            
            // ❌ PROBLEM:
            // - App may start before db is ready
            // - Connection failures
            // - Unreliable startup
            
            // ✅ GOOD: Health checks
            /*
            services:
              app:
                depends_on:
                  db:
                    condition: service_healthy
              db:
                healthcheck:
                  test: ["CMD", "mysqladmin", "ping"]
                  interval: 10s
            */
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Docker Compose ===\n");
        System.out.println("1. Multi-container orchestration");
        System.out.println("2. Service dependencies");
        System.out.println("3. Environment variables");
        System.out.println("4. Volume management");
        System.out.println("5. Networking");
        System.out.println("6. Multi-environment support");
        System.out.println("7. Resource limits");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * SERVICES:
 * - Each service = one container
 * - Defined in docker-compose.yml
 * - Can scale with docker-compose up --scale
 * 
 * DEPENDENCIES:
 * - depends_on: Startup order
 * - condition: service_healthy for readiness
 * 
 * NETWORKING:
 * - Default network created
 * - Service names = hostnames
 * - Custom networks for isolation
 * 
 * VOLUMES:
 * - Named volumes: Persistent
 * - Bind mounts: Host paths
 * - Shared between services
 * 
 * BEST PRACTICES:
 * 1. Use .env for secrets
 * 2. Add health checks
 * 3. Use depends_on with conditions
 * 4. Set resource limits
 * 5. Use named volumes for data
 * 6. Separate dev/prod configs
 */

