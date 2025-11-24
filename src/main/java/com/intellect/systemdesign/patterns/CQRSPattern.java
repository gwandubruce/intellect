package com.intellect.systemdesign.patterns;

/**
 * CQRS PATTERN (Command Query Responsibility Segregation)
 * 
 * Memory Aid: "Separate Doors" - Different doors for entering (write) and exiting (read)
 * 
 * Pattern: Separate read and write operations into different models
 * 
 * Key Concepts:
 * - Commands: Write operations (mutations)
 * - Queries: Read operations (no mutations)
 * - Separate models for read and write
 * - Can have separate databases
 */
public class CQRSPattern {
    
    /**
     * ✅ GOOD: CQRS Implementation
     */
    static class GoodCQRSImplementation {
        
        // Command Side (Write Model)
        public class UserCommandService {
            private final UserWriteRepository writeRepository;
            private final EventPublisher eventPublisher;
            
            // ✅ Commands: Mutations only
            public void createUser(CreateUserCommand command) {
                User user = new User(command.getName(), command.getEmail());
                writeRepository.save(user);
                
                // Publish event for read model update
                eventPublisher.publish(new UserCreatedEvent(user.getId(), user.getName()));
            }
            
            public void updateUser(UpdateUserCommand command) {
                User user = writeRepository.findById(command.getUserId());
                user.update(command.getName(), command.getEmail());
                writeRepository.save(user);
                
                eventPublisher.publish(new UserUpdatedEvent(user.getId()));
            }
        }
        
        // Query Side (Read Model)
        public class UserQueryService {
            private final UserReadRepository readRepository;
            
            // ✅ Queries: Read only, optimized for reading
            public UserView getUser(Long id) {
                return readRepository.findById(id);  // Optimized read model
            }
            
            public List<UserView> searchUsers(String query) {
                return readRepository.search(query);  // Optimized for search
            }
            
            public UserStatistics getUserStatistics() {
                return readRepository.getStatistics();  // Pre-computed statistics
            }
        }
        
        // ✅ BENEFITS:
        // - Optimize read and write independently
        // - Read model can be denormalized for performance
        // - Write model can be normalized for consistency
        // - Can scale read and write separately
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Same Model for Read and Write
     */
    static class SameModelAntiPattern {
        
        public class UserService {
            // ❌ BAD: Same model for read and write
            public User getUser(Long id) {
                // ❌ Read from normalized database (slow)
                return userRepository.findById(id);
            }
            
            public void updateUser(User user) {
                // ❌ Write to same normalized database
                userRepository.save(user);
            }
            
            // ❌ PROBLEM:
            // - Can't optimize read and write separately
            // - Read queries are slow (normalized)
            // - Write operations are complex (denormalized would be better)
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Commands Returning Data
     */
    static class CommandReturningDataAntiPattern {
        
        public class UserCommandService {
            // ❌ BAD: Command returning data
            public User createUser(CreateUserCommand command) {
                User user = new User(command.getName(), command.getEmail());
                userRepository.save(user);
                return user;  // ❌ BAD: Command shouldn't return data
            }
            
            // ❌ PROBLEM:
            // - Commands should be fire-and-forget
            // - Return value suggests synchronous operation
            // - Violates CQRS principle
        }
        
        // ✅ GOOD: Commands return void or command ID
        // public void createUser(CreateUserCommand command) { ... }
        // Or: public Long createUser(CreateUserCommand command) { return userId; }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Queries Modifying Data
     */
    static class QueryModifyingDataAntiPattern {
        
        public class UserQueryService {
            // ❌ BAD: Query that modifies data
            public User getUser(Long id) {
                User user = userRepository.findById(id);
                user.incrementViewCount();  // ❌ BAD: Mutation in query
                userRepository.save(user);
                return user;
            }
            
            // ❌ PROBLEM:
            // - Queries should be read-only
            // - Side effects in queries are unexpected
            // - Violates CQRS principle
        }
        
        // ✅ GOOD: Separate command for updating view count
        // public void incrementViewCount(Long userId) { ... }
    }
    
    // Helper classes
    static class User {
        User(String name, String email) {}
        void update(String name, String email) {}
        void incrementViewCount() {}
    }
    static class CreateUserCommand {
        String getName() { return null; }
        String getEmail() { return null; }
    }
    static class UpdateUserCommand {
        Long getUserId() { return null; }
        String getName() { return null; }
        String getEmail() { return null; }
    }
    static class UserView {}
    static class UserStatistics {}
    static class UserWriteRepository {
        void save(User u) {}
        User findById(Long id) { return null; }
    }
    static class UserReadRepository {
        UserView findById(Long id) { return null; }
        List<UserView> search(String q) { return null; }
        UserStatistics getStatistics() { return null; }
    }
    static class UserRepository {
        User findById(Long id) { return null; }
        void save(User u) {}
    }
    static class EventPublisher {
        void publish(Object event) {}
    }
    static class UserCreatedEvent {
        UserCreatedEvent(Long id, String name) {}
    }
    static class UserUpdatedEvent {
        UserUpdatedEvent(Long id) {}
    }
}

/**
 * KEY POINTS TO REMEMBER:
 * 
 * 1. Commands = Write operations (mutations)
 * 2. Queries = Read operations (no mutations)
 * 3. Separate models for read and write
 * 4. Commands don't return data (or return minimal data)
 * 5. Queries never modify data
 * 
 * WHEN TO USE:
 * - High read/write ratio
 * - Need to optimize reads and writes differently
 * - Complex read queries
 * - Event sourcing systems
 * - Need to scale read and write separately
 * 
 * WHEN NOT TO USE:
 * - Simple CRUD applications
 * - Read and write patterns are similar
 * - Can't handle eventual consistency
 * - Team not familiar with pattern
 * 
 * COMMON MISTAKES:
 * 1. Commands returning full objects
 * 2. Queries modifying data
 * 3. Not keeping read and write models in sync
 * 4. Over-engineering simple cases
 * 5. Ignoring eventual consistency issues
 */

