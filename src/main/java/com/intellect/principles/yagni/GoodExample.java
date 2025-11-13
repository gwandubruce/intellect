package com.intellect.principles.yagni;

/**
 * GOOD EXAMPLE: YAGNI Principle Applied
 * 
 * Story: Build only what you need, not what you might need
 * 
 * Don't over-engineer for future requirements
 */
public class GoodExample {
    
    // ✅ GOOD: Simple user class - only what's needed now
    static class User {
        private String name;
        private String email;
        
        public User(String name, String email) {
            this.name = name;
            this.email = email;
        }
        
        // Only methods we actually need
        public String getName() { return name; }
        public String getEmail() { return email; }
    }
    
    // ✅ GOOD: Simple service - only current requirements
    static class UserService {
        public void createUser(String name, String email) {
            // Only implement what's needed now
            User user = new User(name, email);
            // Save user
            System.out.println("User created: " + name);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("✅ YAGNI Benefits:");
        System.out.println("1. Build only what's needed");
        System.out.println("2. Faster development");
        System.out.println("3. Less code to maintain");
        System.out.println("4. Add features when actually needed");
    }
}

