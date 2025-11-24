package com.intellect.systemdesign.patterns;

/**
 * LAYERED ARCHITECTURE PATTERN
 * 
 * Memory Aid: "Building Floors" - Each floor has a specific purpose
 * 
 * Pattern: Organize system into layers with clear responsibilities
 * 
 * Layers (from top to bottom):
 * 1. Presentation Layer (UI/API) - What users see
 * 2. Business/Service Layer - Business logic
 * 3. Data Access Layer - Database operations
 * 4. Database Layer - Data storage
 */
public class LayeredArchitecturePattern {
    
    /**
     * ✅ GOOD: Proper Layered Architecture
     */
    static class GoodLayeredArchitecture {
        
        // Layer 1: Presentation Layer (Controller)
        @org.springframework.web.bind.annotation.RestController
        public class UserController {
            private final UserService userService;  // Depends on service layer
            
            public UserController(UserService userService) {
                this.userService = userService;
            }
            
            @org.springframework.web.bind.annotation.GetMapping("/users/{id}")
            public UserDTO getUser(@org.springframework.web.bind.annotation.PathVariable Long id) {
                User user = userService.getUserById(id);  // Delegates to service
                return convertToDTO(user);  // Only handles presentation concerns
            }
            
            private UserDTO convertToDTO(User user) {
                return new UserDTO(user.getId(), user.getName(), user.getEmail());
            }
        }
        
        // Layer 2: Business/Service Layer
        public class UserService {
            private final UserRepository userRepository;  // Depends on data access layer
            
            public UserService(UserRepository userRepository) {
                this.userRepository = userRepository;
            }
            
            public User getUserById(Long id) {
                // Business logic here
                if (id == null || id <= 0) {
                    throw new IllegalArgumentException("Invalid user ID");
                }
                
                User user = userRepository.findById(id);  // Delegates to repository
                
                if (user == null) {
                    throw new UserNotFoundException("User not found");
                }
                
                return user;
            }
        }
        
        // Layer 3: Data Access Layer (Repository)
        public class UserRepository {
            private final DataSource dataSource;
            
            public UserRepository(DataSource dataSource) {
                this.dataSource = dataSource;
            }
            
            public User findById(Long id) {
                // Only database operations
                // No business logic
                return dataSource.query("SELECT * FROM users WHERE id = ?", id);
            }
        }
        
        // ✅ BENEFITS:
        // - Clear separation of concerns
        // - Easy to test each layer independently
        // - Changes in one layer don't affect others
        // - Easy to understand and maintain
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Skipping Layers
     */
    static class SkippingLayersAntiPattern {
        
        // ❌ BAD: Controller directly accessing database
        @org.springframework.web.bind.annotation.RestController
        public class UserController {
            private final DataSource dataSource;  // ❌ Bypassing service and repository layers
            
            @org.springframework.web.bind.annotation.GetMapping("/users/{id}")
            public User getUser(@org.springframework.web.bind.annotation.PathVariable Long id) {
                // ❌ BAD: Business logic in controller
                if (id == null || id <= 0) {
                    throw new IllegalArgumentException("Invalid user ID");
                }
                
                // ❌ BAD: Direct database access in controller
                return dataSource.query("SELECT * FROM users WHERE id = ?", id);
            }
            
            // ❌ PROBLEMS:
            // - No separation of concerns
            // - Business logic mixed with presentation
            // - Hard to test
            // - Can't reuse business logic
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Circular Dependencies Between Layers
     */
    static class CircularDependencyAntiPattern {
        
        public class UserService {
            private final UserRepository userRepository;
            private final UserController userController;  // ❌ BAD: Service depends on controller
            
            // ❌ PROBLEM: Circular dependency
            // Controller -> Service -> Controller
        }
    }
    
    // Helper classes
    static class User {
        Long getId() { return null; }
        String getName() { return null; }
        String getEmail() { return null; }
    }
    static class UserDTO {
        UserDTO(Long id, String name, String email) {}
    }
    static class DataSource {
        User query(String sql, Long id) { return null; }
    }
    static class UserNotFoundException extends RuntimeException {
        UserNotFoundException(String msg) { super(msg); }
    }
}

/**
 * KEY POINTS TO REMEMBER:
 * 
 * 1. Each layer has ONE responsibility
 * 2. Layers communicate only with adjacent layers
 * 3. Upper layers depend on lower layers (not vice versa)
 * 4. Business logic goes in service layer, NOT controller or repository
 * 5. Database operations go in repository layer ONLY
 * 
 * WHEN TO USE:
 * - Traditional web applications
 * - CRUD applications
 * - When you need clear separation of concerns
 * 
 * WHEN NOT TO USE:
 * - Microservices (use service-oriented architecture)
 * - Event-driven systems (use event-driven architecture)
 * - High-performance systems (layers add overhead)
 */

