package com.intellect.oop.concepts.encapsulation;

import java.util.ArrayList;
import java.util.List;

/**
 * BAD EXAMPLE: Violating Encapsulation
 * 
 * This demonstrates ANTI-PATTERNS and common mistakes:
 * 
 * ❌ Public fields (no data hiding)
 * ❌ No validation
 * ❌ Direct access to internal state
 * ❌ Mutable collections exposed directly
 * ❌ No control over how data is modified
 * 
 * Analogy: A bank vault with no locks, anyone can walk in and take money!
 */
public class BadExample {
    
    // ❌ ANTI-PATTERN 1: Public fields - anyone can modify directly!
    public double balance;
    public String accountNumber;
    public String accountHolderName;
    public List<String> transactions;  // ❌ Exposed mutable collection!
    
    // ❌ ANTI-PATTERN 2: No validation in constructor
    public BadExample(double balance, String accountNumber, String accountHolderName) {
        this.balance = balance;  // Could be negative!
        this.accountNumber = accountNumber;  // Could be null or empty!
        this.accountHolderName = accountHolderName;  // Could be null!
        this.transactions = new ArrayList<>();  // Mutable list exposed!
    }
    
    // ❌ ANTI-PATTERN 3: Methods that don't add value (just expose fields)
    public double getBalance() {
        return balance;  // Pointless - field is already public!
    }
    
    // ❌ ANTI-PATTERN 4: No validation in methods
    public void deposit(double amount) {
        balance += amount;  // What if amount is negative? Or zero?
        transactions.add("Deposited " + amount);  // Can modify list directly!
    }
    
    public void withdraw(double amount) {
        balance -= amount;  // What if amount > balance? Negative balance allowed!
        transactions.add("Withdrew " + amount);
    }
    
    // ❌ ANTI-PATTERN 5: Returning mutable internal state
    public List<String> getTransactions() {
        return transactions;  // Caller can modify the list directly!
    }
    
    // ❌ ANTI-PATTERN 6: No immutability for important fields
    // accountNumber should be final and private!
    
    public static void main(String[] args) {
        BadExample account = new BadExample(1000.0, "ACC-001", "John Doe");
        
        System.out.println("Initial balance: " + account.balance);
        
        // ❌ PROBLEM 1: Direct field access - bypasses any logic
        account.balance = 1000000.0;  // Just set it to a million! No validation!
        System.out.println("After direct modification: " + account.balance);
        
        // ❌ PROBLEM 2: Negative balance allowed
        account.balance = -500.0;  // Negative balance? That's not right!
        System.out.println("Negative balance: " + account.balance);
        
        // ❌ PROBLEM 3: Invalid deposits
        account.deposit(-100.0);  // Depositing negative amount?!
        account.deposit(0.0);  // Depositing zero?!
        System.out.println("After invalid deposit: " + account.balance);
        
        // ❌ PROBLEM 4: Overdraft allowed
        account.balance = 100.0;
        account.withdraw(500.0);  // Withdrawing more than balance!
        System.out.println("After overdraft: " + account.balance);
        
        // ❌ PROBLEM 5: Direct modification of internal list
        List<String> transactions = account.getTransactions();
        transactions.clear();  // Cleared all transactions!
        transactions.add("FAKE TRANSACTION");  // Added fake transaction!
        System.out.println("Transactions after tampering: " + account.transactions);
        
        // ❌ PROBLEM 6: Null/empty values allowed
        BadExample badAccount = new BadExample(-100.0, null, "");  // All invalid!
        System.out.println("Bad account created: " + badAccount.accountNumber);
        
        // ❌ PROBLEM 7: Account number can be changed
        account.accountNumber = "HACKED-001";  // Changed account number!
        System.out.println("Account number changed to: " + account.accountNumber);
    }
}

/**
 * SUMMARY OF PROBLEMS:
 * 
 * 1. Public fields = No data hiding = No encapsulation
 * 2. No validation = Invalid states possible
 * 3. Direct access = Can bypass business logic
 * 4. Mutable collections exposed = Internal state can be corrupted
 * 5. No immutability = Critical fields can be changed
 * 6. No thread safety = Race conditions possible
 * 7. No defensive copying = External code can modify internals
 * 
 * These problems lead to:
 * - Bugs that are hard to track
 * - Security vulnerabilities
 * - Data corruption
 * - Unpredictable behavior
 * - Difficult to maintain and test
 */

