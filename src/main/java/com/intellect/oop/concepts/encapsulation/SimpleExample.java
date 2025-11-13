package com.intellect.oop.concepts.encapsulation;

/**
 * SIMPLE EXAMPLE: Encapsulation Basics
 * 
 * This demonstrates the fundamental concept of encapsulation:
 * - Private fields (data hiding)
 * - Public methods (controlled access)
 * 
 * Analogy: A simple bank account where balance is protected
 */
public class SimpleExample {
    
    // PRIVATE FIELD - The "safe deposit box"
    // This is hidden from outside - can't be accessed directly
    private double balance;
    
    // CONSTRUCTOR - Initialize the account
    public SimpleExample(double initialBalance) {
        // We can validate here
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        this.balance = initialBalance;
    }
    
    // GETTER - Controlled way to READ the balance
    // Like asking the bank teller for your balance
    public double getBalance() {
        return balance;
    }
    
    // SETTER - Controlled way to MODIFY the balance
    // Like depositing money through proper channels
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        this.balance += amount;
    }
    
    // Another setter with validation
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        this.balance -= amount;
    }
    
    // Main method to demonstrate usage
    public static void main(String[] args) {
        // Create an account
        SimpleExample account = new SimpleExample(1000.0);
        
        // ✅ GOOD: Access through public methods
        System.out.println("Initial balance: " + account.getBalance());
        
        account.deposit(500.0);
        System.out.println("After deposit: " + account.getBalance());
        
        account.withdraw(200.0);
        System.out.println("After withdrawal: " + account.getBalance());
        
        // ❌ BAD: This won't compile - balance is private!
        // account.balance = 10000;  // Compilation error!
        // System.out.println(account.balance);  // Compilation error!
        
        // ✅ GOOD: Validation works
        try {
            account.withdraw(2000.0); // Should fail - insufficient funds
        } catch (IllegalArgumentException e) {
            System.out.println("Validation worked: " + e.getMessage());
        }
    }
}

