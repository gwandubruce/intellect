package com.intellect.principles.dry;

/**
 * BAD EXAMPLE: Violating DRY Principle
 * 
 * Story: Same code repeated in multiple places
 * 
 * Validation logic duplicated - change in one place requires changes everywhere!
 */
public class BadExample {
    
    // ❌ BAD: Validation logic duplicated
    static class UserService {
        public void createUser(String email, int age) {
            // ❌ PROBLEM: Validation logic duplicated
            if (email == null || !email.contains("@") || !email.contains(".")) {
                throw new IllegalArgumentException("Invalid email");
            }
            if (age <= 0 || age >= 150) {
                throw new IllegalArgumentException("Invalid age");
            }
            // Create user
        }
    }
    
    // ❌ BAD: Same validation logic repeated!
    static class AdminService {
        public void createAdmin(String email, int age) {
            // ❌ PROBLEM: Same validation logic copied!
            if (email == null || !email.contains("@") || !email.contains(".")) {
                throw new IllegalArgumentException("Invalid email");
            }
            if (age <= 0 || age >= 150) {
                throw new IllegalArgumentException("Invalid age");
            }
            // Create admin
        }
    }
    
    // ❌ BAD: Validation logic repeated again!
    static class CustomerService {
        public void createCustomer(String email, int age) {
            // ❌ PROBLEM: Same validation logic copied again!
            if (email == null || !email.contains("@") || !email.contains(".")) {
                throw new IllegalArgumentException("Invalid email");
            }
            if (age <= 0 || age >= 150) {
                throw new IllegalArgumentException("Invalid age");
            }
            // Create customer
        }
    }
    
    public static void main(String[] args) {
        System.out.println("❌ DRY Violation:");
        System.out.println("Validation logic duplicated in 3 places!");
        System.out.println("To change validation, must update 3 places");
        System.out.println("\nSolution: Extract to common method");
    }
}

/**
 * PROBLEM:
 * Code duplication - same logic in multiple places
 * Violates DRY principle
 */

