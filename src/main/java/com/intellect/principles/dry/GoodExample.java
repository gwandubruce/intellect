package com.intellect.principles.dry;

/**
 * GOOD EXAMPLE: DRY Principle Applied
 * 
 * Story: Write once, use many times - no code duplication
 * 
 * Common logic extracted to reusable methods
 */
public class GoodExample {
    
    // ✅ GOOD: Common validation logic extracted
    static class Validator {
        public static boolean isValidEmail(String email) {
            return email != null && email.contains("@") && email.contains(".");
        }
        
        public static boolean isValidAge(int age) {
            return age > 0 && age < 150;
        }
    }
    
    // ✅ GOOD: Uses common validation
    static class UserService {
        public void createUser(String email, int age) {
            if (!Validator.isValidEmail(email)) {
                throw new IllegalArgumentException("Invalid email");
            }
            if (!Validator.isValidAge(age)) {
                throw new IllegalArgumentException("Invalid age");
            }
            // Create user
        }
    }
    
    // ✅ GOOD: Reuses same validation
    static class AdminService {
        public void createAdmin(String email, int age) {
            if (!Validator.isValidEmail(email)) {
                throw new IllegalArgumentException("Invalid email");
            }
            if (!Validator.isValidAge(age)) {
                throw new IllegalArgumentException("Invalid age");
            }
            // Create admin
        }
    }
    
    public static void main(String[] args) {
        System.out.println("✅ DRY Benefits:");
        System.out.println("1. Code written once, used many times");
        System.out.println("2. Change validation logic in one place");
        System.out.println("3. No duplication");
        System.out.println("4. Easier maintenance");
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. No code duplication
 * 2. Single source of truth
 * 3. Easier maintenance
 * 4. Consistent behavior
 */

