package com.intellect.cicd.scenarios;

/**
 * SPRING BOOT DOCKER EXAMPLE
 * 
 * Containerizing Spring Boot application with best practices
 */
public class SpringBootDockerExample {
    
    /**
     * ✅ GOOD: Production-Ready Spring Boot Dockerfile
     */
    static class SpringBootDockerfileExample {
        
        public void springBootDockerfile() {
            // ✅ GOOD: Multi-stage Dockerfile for Spring Boot
            /*
            # Build stage
            FROM maven:3.8-openjdk-17-slim AS builder
            WORKDIR /app
            
            # Copy dependency files first (for better caching)
            COPY pom.xml .
            COPY .mvn .mvn
            COPY mvnw .
            
            # Download dependencies (cached if pom.xml unchanged)
            RUN ./mvnw dependency:go-offline -B
            
            # Copy source code
            COPY src ./src
            
            # Build application
            RUN ./mvnw clean package -DskipTests -B
            
            # Runtime stage
            FROM openjdk:17-jdk-slim
            
            # Install curl for health checks
            RUN apt-get update && \
                apt-get install -y curl && \
                rm -rf /var/lib/apt/lists/*
            
            # Create non-root user
            RUN groupadd -r spring && useradd -r -g spring spring
            
            # Set working directory
            WORKDIR /app
            
            # Copy jar from builder
            COPY --from=builder /app/target/*.jar app.jar
            
            # Set ownership
            RUN chown spring:spring app.jar
            
            # Switch to non-root user
            USER spring:spring
            
            # Expose port
            EXPOSE 8080
            
            # Health check
            HEALTHCHECK --interval=30s --timeout=3s --start-period=40s --retries=3 \
                CMD curl -f http://localhost:8080/actuator/health || exit 1
            
            # JVM options for container
            ENV JAVA_OPTS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0"
            
            # Run application
            ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
            */
        }
    }
    
    /**
     * ✅ GOOD: Docker Compose for Spring Boot
     */
    static class DockerComposeExample {
        
        public void dockerCompose() {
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
                  - SPRING_DATASOURCE_URL=jdbc:mysql://db:3306/myapp
                  - SPRING_DATASOURCE_USERNAME=myapp
                  - SPRING_DATASOURCE_PASSWORD=${DB_PASSWORD}
                depends_on:
                  db:
                    condition: service_healthy
                networks:
                  - app-network
                healthcheck:
                  test: ["CMD", "curl", "-f", "http://localhost:8080/actuator/health"]
                  interval: 30s
                  timeout: 3s
                  retries: 3
                  start_period: 40s
              
              db:
                image: mysql:8.0
                environment:
                  - MYSQL_ROOT_PASSWORD=${DB_ROOT_PASSWORD}
                  - MYSQL_DATABASE=myapp
                  - MYSQL_USER=myapp
                  - MYSQL_PASSWORD=${DB_PASSWORD}
                volumes:
                  - db-data:/var/lib/mysql
                networks:
                  - app-network
                healthcheck:
                  test: ["CMD", "mysqladmin", "ping", "-h", "localhost"]
                  interval: 10s
                  timeout: 5s
                  retries: 5
            
            volumes:
              db-data:
            
            networks:
              app-network:
                driver: bridge
            */
        }
    }
    
    /**
     * ✅ GOOD: Spring Boot Docker Build with CI/CD
     */
    static class CICDBuildExample {
        
        public void cicdBuild() {
            // ✅ GOOD: Build and push in CI/CD
            /*
            # GitHub Actions example
            - name: Build Docker image
              run: |
                docker build -t myapp:${{ github.sha }} .
                docker tag myapp:${{ github.sha }} myapp:latest
            
            - name: Push to registry
              run: |
                echo "${{ secrets.DOCKER_PASSWORD }}" | docker login -u "${{ secrets.DOCKER_USERNAME }}" --password-stdin
                docker push myapp:${{ github.sha }}
                docker push myapp:latest
            */
        }
    }
    
    /**
     * ✅ GOOD: Spring Boot with JVM Tuning
     */
    static class JVMTuningExample {
        
        public void jvmTuning() {
            // ✅ GOOD: JVM options for containers
            /*
            ENV JAVA_OPTS="-XX:+UseContainerSupport \
                -XX:MaxRAMPercentage=75.0 \
                -XX:+UseG1GC \
                -XX:MaxGCPauseMillis=200 \
                -Djava.security.egd=file:/dev/./urandom"
            */
            
            // ✅ Key options:
            // - UseContainerSupport: Respect container memory limits
            // - MaxRAMPercentage: Use 75% of container memory
            // - UseG1GC: G1 garbage collector
            // - MaxGCPauseMillis: Target GC pause time
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Fat JAR with All Dependencies
     */
    static class FatJarAntiPattern {
        
        public void fatJar() {
            // ❌ BAD: Including all dependencies
            /*
            # Builds fat JAR with all dependencies
            # Large image size
            # Slow startup
            */
            
            // ✅ GOOD: Use Spring Boot layered JAR
            /*
            # Enable layered JAR
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
                <configuration>
                    <layers>
                        <enabled>true</enabled>
                    </layers>
                </configuration>
            </plugin>
            
            # Copy layers separately in Dockerfile
            COPY --from=builder /app/target/dependencies/ ./
            COPY --from=builder /app/target/spring-boot-loader/ ./
            COPY --from=builder /app/target/snapshot-dependencies/ ./
            COPY --from=builder /app/target/application/ ./
            */
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Spring Boot Docker Example ===\n");
        System.out.println("1. Multi-stage Dockerfile");
        System.out.println("2. Non-root user");
        System.out.println("3. Health checks");
        System.out.println("4. JVM tuning for containers");
        System.out.println("5. Docker Compose setup");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * SPRING BOOT DOCKER:
 * - Multi-stage builds
 * - Non-root user
 * - Health checks
 * - JVM tuning
 * 
 * BEST PRACTICES:
 * 1. Use multi-stage builds
 * 2. Run as non-root user
 * 3. Add health checks
 * 4. Tune JVM for containers
 * 5. Use layered JARs
 * 6. Set appropriate memory limits
 */

