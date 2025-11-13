package com.intellect.springboot.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

/**
 * SPRING DATA JPA EXAMPLE
 * 
 * Demonstrates Spring Data JPA usage
 * 
 * Analogy: JPA = Translator between Java objects and database tables
 */
@Repository
interface UserRepository extends JpaRepository<User, Long> {
    // Spring Data JPA automatically provides CRUD methods!
    // No need to implement: save(), findById(), findAll(), delete(), etc.
    
    // Custom query methods (Spring generates implementation)
    User findByEmail(String email);
    List<User> findByNameContaining(String name);
}

@Service
class UserService {
    private final UserRepository userRepository;
    
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    public User createUser(String name, String email) {
        User user = new User(name, email);
        return userRepository.save(user);  // Auto-generated method!
    }
    
    public User findByEmail(String email) {
        return userRepository.findByEmail(email);  // Custom method!
    }
}

// Entity class
@Entity
@Table(name = "users")
class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String email;
    
    // Constructors, getters, setters
}

/**
 * KEY ANNOTATIONS:
 * 
 * @Repository - Spring Data repository
 * @Entity - JPA entity
 * @Id - Primary key
 * @GeneratedValue - Auto-generate ID
 * @Service - Business logic service
 */

