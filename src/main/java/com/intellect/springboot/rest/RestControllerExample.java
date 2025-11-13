package com.intellect.springboot.rest;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * REST CONTROLLER EXAMPLE
 * 
 * Demonstrates Spring Boot REST API development
 * 
 * Analogy: REST = HTTP methods as verbs (GET=read, POST=create, PUT=update, DELETE=delete)
 */
@RestController
@RequestMapping("/api/users")
public class RestControllerExample {
    
    private List<User> users = new ArrayList<>();
    
    // GET - Read all users
    @GetMapping
    public List<User> getAllUsers() {
        return users;
    }
    
    // GET - Read one user by ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id) {
        return users.stream()
            .filter(u -> u.getId() == id)
            .findFirst()
            .orElseThrow(() -> new RuntimeException("User not found"));
    }
    
    // POST - Create new user
    @PostMapping
    public User createUser(@RequestBody User user) {
        user.setId(users.size() + 1);
        users.add(user);
        return user;
    }
    
    // PUT - Update existing user
    @PutMapping("/{id}")
    public User updateUser(@PathVariable int id, @RequestBody User user) {
        User existing = getUserById(id);
        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        return existing;
    }
    
    // DELETE - Delete user
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable int id) {
        users.removeIf(u -> u.getId() == id);
    }
    
    // User DTO
    static class User {
        private int id;
        private String name;
        private String email;
        
        // Getters and setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }
}

/**
 * KEY ANNOTATIONS:
 * 
 * @RestController - Combines @Controller + @ResponseBody
 * @RequestMapping - Base URL path
 * @GetMapping - HTTP GET request
 * @PostMapping - HTTP POST request
 * @PutMapping - HTTP PUT request
 * @DeleteMapping - HTTP DELETE request
 * @PathVariable - URL path variable
 * @RequestBody - Request body (JSON)
 */

