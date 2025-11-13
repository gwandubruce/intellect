package com.intellect.springboot.basics;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

/**
 * SPRING BOOT BASICS - The Smart Assistant
 * 
 * Analogy: Spring Boot = Smart assistant that handles boilerplate
 * - You tell it what you need (annotations)
 * - It figures out how to set it up (auto-configuration)
 * - You focus on business logic, not configuration
 * 
 * Key Concepts:
 * 1. IoC (Inversion of Control): Spring creates objects, you just use them
 * 2. Dependency Injection: Spring injects dependencies automatically
 * 3. Auto-configuration: Spring sets up everything based on classpath
 */
@SpringBootApplication  // Main annotation - enables auto-configuration
public class SpringBootBasics {
    
    public static void main(String[] args) {
        // Spring Boot starts embedded server, loads configuration, etc.
        SpringApplication.run(SpringBootBasics.class, args);
    }
}

/**
 * COMPONENT - Spring-managed bean
 * Analogy: A service that Spring knows about and can inject
 */
@Component
class UserService {
    public String getUserName(int userId) {
        return "User " + userId;
    }
}

/**
 * SERVICE - Business logic component
 * Analogy: Business service that Spring manages
 */
@Service
class OrderService {
    private final UserService userService;  // Dependency injection
    
    // Constructor injection (recommended)
    public OrderService(UserService userService) {
        this.userService = userService;  // Spring injects UserService automatically
    }
    
    public void processOrder(int userId, String item) {
        String userName = userService.getUserName(userId);
        System.out.println("Processing order for " + userName + ": " + item);
    }
}

/**
 * CONFIGURATION - Define beans manually
 */
@org.springframework.context.annotation.Configuration
class AppConfig {
    
    // Define a bean
    @Bean
    public String appName() {
        return "My Spring Boot App";
    }
}

/**
 * KEY ANNOTATIONS:
 * 
 * @SpringBootApplication: Main application class
 * @Component: Generic Spring-managed component
 * @Service: Business logic component
 * @Repository: Data access component
 * @Controller: Web controller
 * @RestController: REST API controller
 * @Autowired: Inject dependency (can use constructor injection instead)
 * @Bean: Define a bean in configuration
 * 
 * DEPENDENCY INJECTION:
 * - Constructor injection (recommended)
 * - Field injection (@Autowired on field)
 * - Setter injection (@Autowired on setter)
 * 
 * AUTO-CONFIGURATION:
 * - Spring Boot detects what's on classpath
 * - Automatically configures components
 * - Example: spring-boot-starter-web → auto-configures web server
 */

