package com.intellect.springboot.testing;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * SPRING BOOT TESTING EXAMPLE
 * 
 * Demonstrates different types of Spring Boot tests
 * 
 * Analogy: Test drive before buying - verify everything works
 */
@SpringBootTest  // Loads full Spring context
@ActiveProfiles("test")  // Use test profile
public class SpringBootTestExample {
    
    @Autowired
    private UserService userService;  // Real bean from Spring context
    
    @MockBean  // Mock this bean for testing
    private UserRepository userRepository;
    
    @Test
    public void testCreateUser() {
        // Arrange
        User user = new User("John", "john@example.com");
        when(userRepository.save(any(User.class))).thenReturn(user);
        
        // Act
        User created = userService.createUser("John", "john@example.com");
        
        // Assert
        assertNotNull(created);
        assertEquals("John", created.getName());
        verify(userRepository, times(1)).save(any(User.class));
    }
}

// Example service and repository
class UserService {
    private final UserRepository repository;
    
    public UserService(UserRepository repository) {
        this.repository = repository;
    }
    
    public User createUser(String name, String email) {
        User user = new User(name, email);
        return repository.save(user);
    }
}

interface UserRepository {
    User save(User user);
}

class User {
    private String name;
    private String email;
    
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }
    
    public String getName() { return name; }
    public String getEmail() { return email; }
}

/**
 * KEY ANNOTATIONS:
 * 
 * @SpringBootTest - Loads full Spring context
 * @MockBean - Mock Spring bean
 * @ActiveProfiles - Use specific profile
 * @WebMvcTest - Test web layer only
 * @DataJpaTest - Test data layer only
 */

