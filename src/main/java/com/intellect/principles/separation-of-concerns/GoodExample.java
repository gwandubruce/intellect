package com.intellect.principles.separation.of.concerns;

/**
 * GOOD EXAMPLE: Separation of Concerns
 * 
 * Story: Different layers handle different concerns
 * - Controller: HTTP handling
 * - Service: Business logic
 * - Repository: Data access
 */
public class GoodExample {
    
    // ✅ GOOD: Controller - handles HTTP concerns only
    static class UserController {
        private UserService userService;
        
        public UserController(UserService userService) {
            this.userService = userService;
        }
        
        public void createUser(String name, String email) {
            // HTTP concern: validate input, call service
            userService.createUser(name, email);
        }
    }
    
    // ✅ GOOD: Service - handles business logic only
    static class UserService {
        private UserRepository repository;
        
        public UserService(UserRepository repository) {
            this.repository = repository;
        }
        
        public void createUser(String name, String email) {
            // Business logic: validation, business rules
            if (name == null || email == null) {
                throw new IllegalArgumentException("Invalid input");
            }
            repository.save(new User(name, email));
        }
    }
    
    // ✅ GOOD: Repository - handles data access only
    static class UserRepository {
        public void save(User user) {
            // Data access: database operations
            System.out.println("Saving to database: " + user);
        }
    }
    
    static class User {
        String name;
        String email;
        User(String name, String email) {
            this.name = name;
            this.email = email;
        }
    }
}

