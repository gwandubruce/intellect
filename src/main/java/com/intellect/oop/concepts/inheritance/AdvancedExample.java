package com.intellect.oop.concepts.inheritance;

import java.util.ArrayList;
import java.util.List;

/**
 * ADVANCED EXAMPLE: Inheritance with Interfaces, Method Overloading, and Design Patterns
 * 
 * This demonstrates:
 * - Interface implementation alongside inheritance
 * - Method overloading vs overriding
 * - Template Method pattern
 * - Protected vs private access
 * - Final methods and classes
 * 
 * Analogy: Banking system with different account types
 */
public class AdvancedExample {
    
    // INTERFACE: Defines contract for accounts that can earn interest
    interface InterestBearing {
        double calculateInterest();
        void applyInterest();
    }
    
    // INTERFACE: Defines contract for accounts that can be locked
    interface Lockable {
        void lock();
        void unlock();
        boolean isLocked();
    }
    
    // BASE CLASS: Abstract account
    abstract static class BankAccount {
        protected final String accountNumber;  // final = immutable
        protected String accountHolderName;
        protected double balance;
        protected boolean active;
        
        public BankAccount(String accountNumber, String accountHolderName, double initialBalance) {
            this.accountNumber = accountNumber;
            this.accountHolderName = accountHolderName;
            this.balance = initialBalance;
            this.active = true;
        }
        
        // Template Method Pattern: Define algorithm structure
        // Subclasses can override individual steps
        public final void processTransaction(double amount, String type) {
            if (!active) {
                throw new IllegalStateException("Account is inactive");
            }
            
            validateTransaction(amount, type);
            double oldBalance = balance;
            executeTransaction(amount, type);
            logTransaction(amount, type, oldBalance, balance);
            notifyAccountHolder(amount, type);
        }
        
        // Hook methods - can be overridden by subclasses
        protected void validateTransaction(double amount, String type) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
        }
        
        // Abstract method - must be implemented by subclasses
        protected abstract void executeTransaction(double amount, String type);
        
        // Default implementation - can be overridden
        protected void logTransaction(double amount, String type, 
                                     double oldBalance, double newBalance) {
            System.out.printf("[LOG] %s: %s $%.2f | Balance: $%.2f → $%.2f%n",
                accountNumber, type, amount, oldBalance, newBalance);
        }
        
        // Default implementation - can be overridden
        protected void notifyAccountHolder(double amount, String type) {
            // Default: do nothing, subclasses can override
        }
        
        // Final method - cannot be overridden
        public final String getAccountNumber() {
            return accountNumber;
        }
        
        // Getters
        public String getAccountHolderName() { return accountHolderName; }
        public double getBalance() { return balance; }
        public boolean isActive() { return active; }
        
        public void setAccountHolderName(String name) {
            this.accountHolderName = name;
        }
        
        public void deactivate() {
            this.active = false;
        }
    }
    
    // SAVINGS ACCOUNT: Extends BankAccount, implements InterestBearing
    static class SavingsAccount extends BankAccount implements InterestBearing, Lockable {
        private static final double INTEREST_RATE = 0.02;  // 2% annual
        private boolean locked;
        
        public SavingsAccount(String accountNumber, String accountHolderName, double initialBalance) {
            super(accountNumber, accountHolderName, initialBalance);
            this.locked = false;
        }
        
        // Override to add minimum balance check
        @Override
        protected void validateTransaction(double amount, String type) {
            super.validateTransaction(amount, type);
            if (locked) {
                throw new IllegalStateException("Account is locked");
            }
            if ("WITHDRAWAL".equals(type) && balance - amount < 100) {
                throw new IllegalArgumentException("Minimum balance of $100 required");
            }
        }
        
        @Override
        protected void executeTransaction(double amount, String type) {
            if ("DEPOSIT".equals(type)) {
                balance += amount;
            } else if ("WITHDRAWAL".equals(type)) {
                balance -= amount;
            }
        }
        
        // Implement InterestBearing interface
        @Override
        public double calculateInterest() {
            return balance * INTEREST_RATE / 12;  // Monthly interest
        }
        
        @Override
        public void applyInterest() {
            double interest = calculateInterest();
            balance += interest;
            System.out.printf("Interest applied: $%.2f | New balance: $%.2f%n", interest, balance);
        }
        
        // Implement Lockable interface
        @Override
        public void lock() {
            locked = true;
            System.out.println("Savings account " + accountNumber + " is now locked");
        }
        
        @Override
        public void unlock() {
            locked = false;
            System.out.println("Savings account " + accountNumber + " is now unlocked");
        }
        
        @Override
        public boolean isLocked() {
            return locked;
        }
        
        // Method overloading: Same method name, different parameters
        public void deposit(double amount) {
            processTransaction(amount, "DEPOSIT");
        }
        
        public void deposit(double amount, String description) {
            processTransaction(amount, "DEPOSIT");
            System.out.println("Description: " + description);
        }
        
        public void withdraw(double amount) {
            processTransaction(amount, "WITHDRAWAL");
        }
    }
    
    // CHECKING ACCOUNT: Extends BankAccount, implements Lockable
    static class CheckingAccount extends BankAccount implements Lockable {
        private double overdraftLimit;
        private boolean locked;
        
        public CheckingAccount(String accountNumber, String accountHolderName, 
                              double initialBalance, double overdraftLimit) {
            super(accountNumber, accountHolderName, initialBalance);
            this.overdraftLimit = overdraftLimit;
            this.locked = false;
        }
        
        @Override
        protected void validateTransaction(double amount, String type) {
            super.validateTransaction(amount, type);
            if (locked) {
                throw new IllegalStateException("Account is locked");
            }
            if ("WITHDRAWAL".equals(type) && balance - amount < -overdraftLimit) {
                throw new IllegalArgumentException(
                    "Withdrawal exceeds overdraft limit of $" + overdraftLimit);
            }
        }
        
        @Override
        protected void executeTransaction(double amount, String type) {
            if ("DEPOSIT".equals(type)) {
                balance += amount;
            } else if ("WITHDRAWAL".equals(type)) {
                balance -= amount;
            }
        }
        
        @Override
        protected void notifyAccountHolder(double amount, String type) {
            if (balance < 0) {
                System.out.println("⚠️  WARNING: Account is overdrawn! Balance: $" + balance);
            }
        }
        
        // Implement Lockable interface
        @Override
        public void lock() {
            locked = true;
            System.out.println("Checking account " + accountNumber + " is now locked");
        }
        
        @Override
        public void unlock() {
            locked = false;
            System.out.println("Checking account " + accountNumber + " is now unlocked");
        }
        
        @Override
        public boolean isLocked() {
            return locked;
        }
        
        public void deposit(double amount) {
            processTransaction(amount, "DEPOSIT");
        }
        
        public void withdraw(double amount) {
            processTransaction(amount, "WITHDRAWAL");
        }
    }
    
    // FINAL CLASS: Cannot be extended
    public static final class BusinessAccount extends BankAccount {
        private String businessName;
        private String taxId;
        
        public BusinessAccount(String accountNumber, String businessName, 
                              String taxId, double initialBalance) {
            super(accountNumber, businessName, initialBalance);
            this.businessName = businessName;
            this.taxId = taxId;
        }
        
        @Override
        protected void executeTransaction(double amount, String type) {
            if ("DEPOSIT".equals(type)) {
                balance += amount;
            } else if ("WITHDRAWAL".equals(type)) {
                balance -= amount;
            }
        }
        
        // Business-specific method
        public void processPayroll(List<Employee> employees) {
            double totalPayroll = employees.stream()
                .mapToDouble(Employee::getSalary)
                .sum();
            
            if (balance < totalPayroll) {
                throw new IllegalArgumentException("Insufficient funds for payroll");
            }
            
            balance -= totalPayroll;
            System.out.println("Processed payroll: $" + totalPayroll + " for " + 
                             employees.size() + " employees");
        }
        
        public String getBusinessName() { return businessName; }
        public String getTaxId() { return taxId; }
    }
    
    // Helper class for BusinessAccount
    static class Employee {
        private String name;
        private double salary;
        
        public Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }
        
        public double getSalary() { return salary; }
        public String getName() { return name; }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Savings Account (Inheritance + Interfaces) ===");
        SavingsAccount savings = new SavingsAccount("SAV-001", "John Doe", 1000);
        savings.deposit(500);
        savings.deposit(200, "Salary deposit");
        savings.withdraw(100);
        savings.applyInterest();
        savings.lock();
        try {
            savings.withdraw(50);  // Should fail - account locked
        } catch (IllegalStateException e) {
            System.out.println("Expected error: " + e.getMessage());
        }
        savings.unlock();
        
        System.out.println("\n=== Checking Account (Overdraft) ===");
        CheckingAccount checking = new CheckingAccount("CHK-001", "Jane Smith", 500, 1000);
        checking.deposit(300);
        checking.withdraw(800);  // Goes into overdraft
        checking.withdraw(500);  // Still within overdraft limit
        try {
            checking.withdraw(200);  // Exceeds overdraft limit
        } catch (IllegalArgumentException e) {
            System.out.println("Expected error: " + e.getMessage());
        }
        
        System.out.println("\n=== Business Account (Final Class) ===");
        BusinessAccount business = new BusinessAccount("BUS-001", "Acme Corp", "TAX-123", 10000);
        List<Employee> employees = List.of(
            new Employee("Alice", 3000),
            new Employee("Bob", 2500)
        );
        business.processPayroll(employees);
        System.out.println("Remaining balance: $" + business.getBalance());
        
        // Polymorphism: Treat all as BankAccount
        System.out.println("\n=== Polymorphism ===");
        List<BankAccount> accounts = List.of(savings, checking, business);
        for (BankAccount account : accounts) {
            System.out.println(account.getAccountNumber() + ": $" + account.getBalance());
        }
    }
}

/**
 * KEY ADVANCED CONCEPTS:
 * 
 * 1. Interface Implementation: Classes can implement multiple interfaces
 * 2. Template Method Pattern: Define algorithm structure, let subclasses customize steps
 * 3. Final Methods: Cannot be overridden (getAccountNumber)
 * 4. Final Classes: Cannot be extended (BusinessAccount)
 * 5. Method Overloading: Same name, different parameters
 * 6. Protected Access: Accessible to subclasses
 * 7. Multiple Inheritance via Interfaces: Java allows multiple interface implementation
 */

