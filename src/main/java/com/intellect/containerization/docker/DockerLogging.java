package com.intellect.containerization.docker;

/**
 * DOCKER LOGGING
 * 
 * Memory Aid: "Event Recorder" - Capture and store application events
 * 
 * Key Concepts:
 * 1. Log Drivers - How logs are handled
 * 2. Log Format - JSON, text, etc.
 * 3. Log Rotation - Prevent log files from growing too large
 * 4. Centralized Logging - Aggregate logs from multiple containers
 * 5. Log Levels - Control verbosity
 * 
 * Benefits:
 * - Debugging and troubleshooting
 * - Monitoring and alerting
 * - Compliance and auditing
 * - Performance analysis
 */
public class DockerLogging {
    
    /**
     * ✅ GOOD: Default Logging
     * 
     * Docker's default JSON log driver
     */
    static class DefaultLoggingExample {
        
        public void defaultLogging() {
            // ✅ GOOD: Default JSON logging
            // docker run myapp
            // # Logs to stdout/stderr
            // # Stored in JSON format
            // # Accessible via docker logs
            
            // ✅ View logs:
            // docker logs <container-id>
            // docker logs -f <container-id>  # Follow
            // docker logs --tail 100 <container-id>  # Last 100 lines
            // docker logs --since 1h <container-id>  # Last hour
        }
    }
    
    /**
     * ✅ GOOD: JSON File Log Driver
     * 
     * Logs to JSON files on host
     */
    static class JsonFileLogDriverExample {
        
        public void jsonFileLogDriver() {
            // ✅ GOOD: JSON file log driver
            // docker run --log-driver json-file \
            //   --log-opt max-size=10m \
            //   --log-opt max-file=3 \
            //   myapp
            
            // ✅ Log options:
            // max-size: Maximum size per log file
            // max-file: Maximum number of log files
            // labels: Add labels to logs
            
            // ✅ Benefits:
            // - Automatic rotation
            // - Size limits
            // - Persistent logs
        }
    }
    
    /**
     * ✅ GOOD: Centralized Logging
     * 
     * Send logs to centralized system
     */
    static class CentralizedLoggingExample {
        
        public void centralizedLogging() {
            // ✅ GOOD: Syslog driver
            // docker run --log-driver syslog \
            //   --log-opt syslog-address=tcp://syslog-server:514 \
            //   myapp
            
            // ✅ GOOD: Fluentd driver
            // docker run --log-driver fluentd \
            //   --log-opt fluentd-address=fluentd-server:24224 \
            //   --log-opt tag=docker.myapp \
            //   myapp
            
            // ✅ GOOD: GELF driver (Graylog)
            // docker run --log-driver gelf \
            //   --log-opt gelf-address=udp://graylog-server:12201 \
            //   myapp
            
            // ✅ Benefits:
            // - Centralized collection
            // - Search and analysis
            // - Long-term storage
            // - Alerting
        }
    }
    
    /**
     * ✅ GOOD: Docker Compose Logging
     */
    static class ComposeLoggingExample {
        
        public void composeLogging() {
            // ✅ GOOD: docker-compose.yml
            /*
            services:
              app:
                build: .
                logging:
                  driver: "json-file"
                  options:
                    max-size: "10m"
                    max-file: "3"
                    labels: "production"
              
              db:
                image: mysql:8.0
                logging:
                  driver: "syslog"
                  options:
                    syslog-address: "tcp://syslog-server:514"
                    tag: "docker.db"
            */
        }
    }
    
    /**
     * ✅ GOOD: Structured Logging
     * 
     * Use structured log format (JSON)
     */
    static class StructuredLoggingExample {
        
        public void structuredLogging() {
            // ✅ GOOD: Application logs in JSON
            /*
            {
              "timestamp": "2024-01-15T10:30:00Z",
              "level": "INFO",
              "service": "myapp",
              "message": "Request processed",
              "requestId": "abc123",
              "duration": 150
            }
            */
            
            // ✅ Benefits:
            // - Easy parsing
            // - Better search
            // - Rich metadata
            // - Integration with log aggregators
        }
    }
    
    /**
     * ✅ GOOD: Log Rotation Configuration
     * 
     * Prevent log files from growing too large
     */
    static class LogRotationExample {
        
        public void logRotation() {
            // ✅ GOOD: Configure log rotation
            // docker run --log-driver json-file \
            //   --log-opt max-size=10m \
            //   --log-opt max-file=5 \
            //   myapp
            
            // ✅ Configuration:
            // max-size: 10m, 100m, 1g
            // max-file: Number of rotated files
            // compress: Compress rotated files
            
            // ✅ Benefits:
            // - Prevents disk full
            // - Automatic cleanup
            // - Configurable retention
        }
    }
    
    /**
     * ✅ GOOD: Application Logging Best Practices
     */
    static class ApplicationLoggingBestPractices {
        
        public void applicationLogging() {
            // ✅ GOOD: Log to stdout/stderr
            // - Docker captures stdout/stderr
            // - Use appropriate log levels
            // - Structured logging (JSON)
            // - Include context (request ID, user ID)
            
            // ✅ Log levels:
            // - ERROR: Errors that need attention
            // - WARN: Warnings
            // - INFO: Important events
            // - DEBUG: Debug information
            
            // ✅ Include in logs:
            // - Timestamp
            // - Log level
            // - Service name
            // - Request ID
            // - User ID
            // - Error stack traces
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Logging to Files in Container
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
            // logger.info("Log message");
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Log Rotation
     */
    static class NoLogRotationAntiPattern {
        
        public void noLogRotation() {
            // ❌ BAD: No log rotation
            // docker run myapp
            // # Logs grow indefinitely
            
            // ❌ PROBLEM:
            // - Disk space exhaustion
            // - Performance degradation
            // - Log files too large
            
            // ✅ GOOD: Configure rotation
            // docker run --log-opt max-size=10m --log-opt max-file=3 myapp
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Logging Sensitive Data
     */
    static class LoggingSensitiveDataAntiPattern {
        
        public void loggingSensitiveData() {
            // ❌ BAD: Logging sensitive data
            /*
            logger.info("User login: username={}, password={}", username, password);
            logger.info("Payment processed: creditCard={}", creditCard);
            */
            
            // ❌ PROBLEM:
            // - Security risk
            // - Compliance violation
            // - Data breach
            
            // ✅ GOOD: Don't log sensitive data
            /*
            logger.info("User login: username={}", username);
            logger.info("Payment processed: transactionId={}", transactionId);
            */
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Docker Logging ===\n");
        System.out.println("1. Default JSON logging");
        System.out.println("2. JSON file log driver");
        System.out.println("3. Centralized logging");
        System.out.println("4. Docker Compose logging");
        System.out.println("5. Structured logging");
        System.out.println("6. Log rotation");
        System.out.println("7. Application logging best practices");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * LOG DRIVERS:
 * - json-file: Default, JSON files
 * - syslog: Syslog protocol
 * - fluentd: Fluentd
 * - gelf: Graylog
 * - awslogs: CloudWatch
 * 
 * LOG ROTATION:
 * - max-size: Maximum file size
 * - max-file: Number of files
 * - compress: Compress old files
 * 
 * CENTRALIZED LOGGING:
 * - Aggregate from multiple containers
 * - Search and analysis
 * - Long-term storage
 * - Alerting
 * 
 * BEST PRACTICES:
 * 1. Log to stdout/stderr
 * 2. Use structured logging (JSON)
 * 3. Configure log rotation
 * 4. Use centralized logging
 * 5. Don't log sensitive data
 * 6. Use appropriate log levels
 */

