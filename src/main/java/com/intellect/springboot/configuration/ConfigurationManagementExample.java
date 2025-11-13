package com.intellect.springboot.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.env.Environment;

import java.util.List;
import java.util.Map;

/**
 * CONFIGURATION MANAGEMENT
 * 
 * Demonstrates various ways to manage configuration in Spring Boot
 * 
 * Configuration Sources (priority order):
 * 1. Command line arguments
 * 2. Java system properties
 * 3. OS environment variables
 * 4. application-{profile}.properties/yml
 * 5. application.properties/yml
 */
@Configuration
public class ConfigurationManagementExample {
    
    private final Environment environment;
    
    public ConfigurationManagementExample(Environment environment) {
        this.environment = environment;
    }
    
    /**
     * @Value - Inject property value
     */
    @Value("${app.name:DefaultApp}")
    private String appName;
    
    @Value("${app.version}")
    private String appVersion;
    
    @Value("${app.features.enabled:false}")
    private boolean featuresEnabled;
    
    @Value("${app.servers}")
    private List<String> servers;
    
    /**
     * @ConfigurationProperties - Bind properties to object
     */
    @Bean
    @ConfigurationProperties(prefix = "app.database")
    public DatabaseProperties databaseProperties() {
        return new DatabaseProperties();
    }
    
    /**
     * Environment-based configuration
     */
    @Bean
    @Profile("dev")
    public String devConfiguration() {
        return "Development configuration active";
    }
    
    @Bean
    @Profile("prod")
    public String prodConfiguration() {
        return "Production configuration active";
    }
    
    /**
     * Access properties via Environment
     */
    public String getProperty(String key) {
        return environment.getProperty(key);
    }
    
    /**
     * Configuration Properties Class
     */
    public static class DatabaseProperties {
        private String url;
        private String username;
        private String password;
        private int maxConnections;
        private Map<String, String> settings;
        
        // Getters and setters
        public String getUrl() { return url; }
        public void setUrl(String url) { this.url = url; }
        
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        
        public int getMaxConnections() { return maxConnections; }
        public void setMaxConnections(int maxConnections) { 
            this.maxConnections = maxConnections; 
        }
        
        public Map<String, String> getSettings() { return settings; }
        public void setSettings(Map<String, String> settings) { 
            this.settings = settings; 
        }
    }
}

/**
 * APPLICATION.PROPERTIES EXAMPLE:
 * 
 * # Application properties
 * app.name=MyApplication
 * app.version=1.0.0
 * app.features.enabled=true
 * app.servers=server1,server2,server3
 * 
 * # Database configuration
 * app.database.url=jdbc:mysql://localhost:3306/mydb
 * app.database.username=root
 * app.database.password=password
 * app.database.max-connections=10
 * app.database.settings.pool-size=5
 * app.database.settings.timeout=30
 * 
 * # Profile-specific (application-dev.properties)
 * spring.profiles.active=dev
 * 
 * APPLICATION.YML EXAMPLE:
 * 
 * app:
 *   name: MyApplication
 *   version: 1.0.0
 *   features:
 *     enabled: true
 *   servers:
 *     - server1
 *     - server2
 *     - server3
 *   database:
 *     url: jdbc:mysql://localhost:3306/mydb
 *     username: root
 *     password: password
 *     max-connections: 10
 *     settings:
 *       pool-size: 5
 *       timeout: 30
 * 
 * KEY ANNOTATIONS:
 * 
 * @Value - Inject single property
 * @ConfigurationProperties - Bind multiple properties to object
 * @Profile - Activate configuration based on profile
 * @PropertySource - Load properties from external file
 * 
 * PROFILES:
 * 
 * - Development: spring.profiles.active=dev
 * - Production: spring.profiles.active=prod
 * - Testing: spring.profiles.active=test
 * 
 * Activate via:
 * - application.properties: spring.profiles.active=dev
 * - Command line: --spring.profiles.active=dev
 * - Environment variable: SPRING_PROFILES_ACTIVE=dev
 * 
 * EXTERNAL CONFIGURATION:
 * 
 * 1. application.properties in classpath
 * 2. application-{profile}.properties
 * 3. /config/application.properties (external)
 * 4. Environment variables
 * 5. Command line arguments
 */

