package com.intellect.oop.antipatterns;

/**
 * ANEMIC DOMAIN MODEL ANTI-PATTERN
 * 
 * Problem: Classes with only getters/setters, no behavior
 * 
 * Analogy: Empty shells with no behavior - just data holders
 */
public class AnemicDomainModelExample {
    
    // ❌ BAD: Anemic Domain Model - no behavior!
    static class User {
        private String name;
        private String email;
        private double balance;
        
        // Only getters and setters - no behavior!
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        
        public double getBalance() { return balance; }
        public void setBalance(double balance) { this.balance = balance; }
        
        // ❌ PROBLEM: Business logic is elsewhere!
        // Should have methods like:
        // - deposit(double amount)
        // - withdraw(double amount)
        // - transfer(User to, double amount)
    }
    
    // ❌ PROBLEM: Business logic in service class instead of domain model
    static class UserService {
        public void deposit(User user, double amount) {
            // Business logic should be in User class!
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
            user.setBalance(user.getBalance() + amount);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("❌ Anemic Domain Model Problems:");
        System.out.println("1. Classes are just data holders");
        System.out.println("2. Business logic is in service classes");
        System.out.println("3. Violates encapsulation");
        System.out.println("4. Domain model has no behavior");
        System.out.println("\nSolution: Put behavior in domain model");
    }
}

/**
 * SOLUTION:
 * 
 * Rich Domain Model:
 * class User {
 *     private double balance;
 *     
 *     public void deposit(double amount) {
 *         validateAmount(amount);
 *         this.balance += amount;
 *     }
 *     
 *     public void withdraw(double amount) {
 *         validateAmount(amount);
 *         if (balance < amount) throw new InsufficientFundsException();
 *         this.balance -= amount;
 *     }
 * }
 */

