package com.intellect.springboot.monitoring;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.boot.actuate.metrics.MetricsEndpoint;
import org.springframework.stereotype.Component;

/**
 * SPRING BOOT ACTUATOR - Production Monitoring
 * 
 * Demonstrates Spring Boot Actuator for monitoring and management
 * 
 * Actuator provides:
 * - Health checks
 * - Metrics
 * - Application info
 * - Environment details
 * 
 * Endpoints (when enabled):
 * - /actuator/health - Application health
 * - /actuator/metrics - Application metrics
 * - /actuator/info - Application information
 * - /actuator/env - Environment variables
 * - /actuator/loggers - Logger configuration
 */
@Component
public class ActuatorExample {
    
    /**
     * Custom Health Indicator
     */
    @Component
    static class CustomHealthIndicator implements HealthIndicator {
        
        @Override
        public Health health() {
            // Check external dependencies
            boolean databaseUp = checkDatabase();
            boolean externalServiceUp = checkExternalService();
            
            if (databaseUp && externalServiceUp) {
                return Health.up()
                    .withDetail("database", "Available")
                    .withDetail("externalService", "Available")
                    .build();
            } else {
                return Health.down()
                    .withDetail("database", databaseUp ? "Available" : "Unavailable")
                    .withDetail("externalService", externalServiceUp ? "Available" : "Unavailable")
                    .build();
            }
        }
        
        private boolean checkDatabase() {
            // Check database connection
            return true;  // Simplified
        }
        
        private boolean checkExternalService() {
            // Check external service
            return true;  // Simplified
        }
    }
    
    /**
     * Custom Metrics
     */
    @Component
    static class CustomMetrics {
        
        private final org.springframework.boot.actuate.metrics.MeterRegistry meterRegistry;
        
        public CustomMetrics(org.springframework.boot.actuate.metrics.MeterRegistry meterRegistry) {
            this.meterRegistry = meterRegistry;
        }
        
        public void recordCustomMetric(String name, double value) {
            meterRegistry.counter(name).increment(value);
        }
        
        public void recordTimer(String name, long duration) {
            meterRegistry.timer(name).record(duration, java.util.concurrent.TimeUnit.MILLISECONDS);
        }
    }
}

/**
 * APPLICATION.PROPERTIES CONFIGURATION:
 * 
 * # Enable actuator endpoints
 * management.endpoints.web.exposure.include=health,info,metrics,env
 * 
 * # Health endpoint details
 * management.endpoint.health.show-details=always
 * 
 * # Custom health check groups
 * management.endpoint.health.group.custom.include=db,diskSpace
 * 
 * # Metrics configuration
 * management.metrics.export.prometheus.enabled=true
 * 
 * # Info endpoint
 * info.app.name=MyApplication
 * info.app.version=1.0.0
 * info.app.description=Spring Boot Application
 * 
 * KEY ENDPOINTS:
 * 
 * /actuator/health - Health status
 * /actuator/health/{component} - Component health
 * /actuator/metrics - List all metrics
 * /actuator/metrics/{metric} - Specific metric
 * /actuator/info - Application info
 * /actuator/env - Environment properties
 * /actuator/loggers - Logger levels
 * /actuator/threaddump - Thread dump
 * /actuator/heapdump - Heap dump
 * 
 * DEPENDENCY:
 * 
 * <dependency>
 *     <groupId>org.springframework.boot</groupId>
 *     <artifactId>spring-boot-starter-actuator</artifactId>
 * </dependency>
 * 
 * SECURITY:
 * 
 * - Secure sensitive endpoints
 * - Use Spring Security
 * - Expose only necessary endpoints
 * - Use management.server.port for separate port
 */

