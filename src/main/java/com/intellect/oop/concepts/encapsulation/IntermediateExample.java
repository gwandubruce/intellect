package com.intellect.oop.concepts.encapsulation;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * INTERMEDIATE EXAMPLE: Encapsulation with Business Logic
 * 
 * This shows encapsulation in a more realistic scenario:
 * - Multiple private fields
 * - Complex validation logic
 * - Immutability patterns
 * - Audit trail (logging access)
 * 
 * Analogy: A sophisticated bank account with transaction history
 */
public class IntermediateExample {
    
    // Multiple private fields - all protected
    private final String accountNumber;  // final = immutable after creation
    private String accountHolderName;
    private double balance;
    private AccountType accountType;
    private final List<Transaction> transactionHistory;  // Encapsulated list
    
    // Enum for account type
    public enum AccountType {
        SAVINGS, CHECKING, BUSINESS
    }
    
    // Inner class for transaction records
    public static class Transaction {
        private final LocalDateTime timestamp;
        private final String type;
        private final double amount;
        private final double balanceAfter;
        
        public Transaction(String type, double amount, double balanceAfter) {
            this.timestamp = LocalDateTime.now();
            this.type = type;
            this.amount = amount;
            this.balanceAfter = balanceAfter;
        }
        
        // Getters for transaction data
        public LocalDateTime getTimestamp() { return timestamp; }
        public String getType() { return type; }
        public double getAmount() { return amount; }
        public double getBalanceAfter() { return balanceAfter; }
        
        @Override
        public String toString() {
            return String.format("%s: %s $%.2f (Balance: $%.2f)", 
                timestamp, type, amount, balanceAfter);
        }
    }
    
    // Constructor with validation
    public IntermediateExample(String accountNumber, String accountHolderName, 
                              double initialBalance, AccountType accountType) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty");
        }
        if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name cannot be empty");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        if (accountType == null) {
            throw new IllegalArgumentException("Account type is required");
        }
        
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        this.accountType = accountType;
        this.transactionHistory = new ArrayList<>();
        
        // Record initial deposit
        recordTransaction("INITIAL_DEPOSIT", initialBalance);
    }
    
    // Getter for account number (read-only, no setter)
    public String getAccountNumber() {
        return accountNumber;
    }
    
    // Getter and setter for account holder name
    public String getAccountHolderName() {
        return accountHolderName;
    }
    
    public void setAccountHolderName(String accountHolderName) {
        if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name cannot be empty");
        }
        this.accountHolderName = accountHolderName;
    }
    
    // Getter for balance (read-only, modified only through deposit/withdraw)
    public double getBalance() {
        return balance;
    }
    
    // Getter and setter for account type
    public AccountType getAccountType() {
        return accountType;
    }
    
    public void setAccountType(AccountType accountType) {
        if (accountType == null) {
            throw new IllegalArgumentException("Account type cannot be null");
        }
        this.accountType = accountType;
    }
    
    // Encapsulated access to transaction history (defensive copy)
    public List<Transaction> getTransactionHistory() {
        // Return a copy to prevent external modification
        return new ArrayList<>(transactionHistory);
    }
    
    // Business logic methods with validation
    public void deposit(double amount) {
        validateAmount(amount);
        
        // Business rule: Different limits for different account types
        double maxDeposit = getMaxDepositLimit();
        if (amount > maxDeposit) {
            throw new IllegalArgumentException(
                String.format("Deposit exceeds maximum limit of $%.2f for %s accounts", 
                    maxDeposit, accountType));
        }
        
        balance += amount;
        recordTransaction("DEPOSIT", amount);
    }
    
    public void withdraw(double amount) {
        validateAmount(amount);
        
        // Business rule: Minimum balance requirement
        double minBalance = getMinimumBalance();
        if (balance - amount < minBalance) {
            throw new IllegalArgumentException(
                String.format("Withdrawal would violate minimum balance of $%.2f", 
                    minBalance));
        }
        
        balance -= amount;
        recordTransaction("WITHDRAWAL", amount);
    }
    
    // Private helper methods (encapsulated implementation details)
    private void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }
    
    private double getMaxDepositLimit() {
        return switch (accountType) {
            case SAVINGS -> 10000.0;
            case CHECKING -> 50000.0;
            case BUSINESS -> 100000.0;
        };
    }
    
    private double getMinimumBalance() {
        return switch (accountType) {
            case SAVINGS -> 100.0;
            case CHECKING -> 0.0;
            case BUSINESS -> 1000.0;
        };
    }
    
    private void recordTransaction(String type, double amount) {
        transactionHistory.add(new Transaction(type, amount, balance));
    }
    
    // Public method to get account summary
    public String getAccountSummary() {
        return String.format(
            "Account: %s | Holder: %s | Type: %s | Balance: $%.2f | Transactions: %d",
            accountNumber, accountHolderName, accountType, balance, transactionHistory.size());
    }
    
    public static void main(String[] args) {
        // Create a savings account
        IntermediateExample account = new IntermediateExample(
            "ACC-001", "John Doe", 1000.0, AccountType.SAVINGS);
        
        System.out.println(account.getAccountSummary());
        
        // Perform transactions
        account.deposit(500.0);
        account.withdraw(200.0);
        account.deposit(1000.0);
        
        System.out.println("\nTransaction History:");
        account.getTransactionHistory().forEach(System.out::println);
        
        System.out.println("\nCurrent Balance: $" + account.getBalance());
        
        // Try to violate business rules
        try {
            account.withdraw(2000.0); // Would violate minimum balance
        } catch (IllegalArgumentException e) {
            System.out.println("\nValidation: " + e.getMessage());
        }
    }
}

