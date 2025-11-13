package com.intellect.oop.concepts.encapsulation;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * ADVANCED EXAMPLE: Encapsulation with Thread Safety and Immutability
 * 
 * This demonstrates advanced encapsulation concepts:
 * - Thread-safe encapsulation (concurrent access)
 * - Immutable value objects
 * - Builder pattern for complex construction
 * - Defensive copying
 * - Encapsulation of complex state
 * 
 * Analogy: A high-security bank vault with multiple access points
 */
public class AdvancedExample { // ReentrantLock
    
    // Thread-safe encapsulation using locks
    private final Lock lock = new ReentrantLock();
    
    // Using BigDecimal for precise financial calculations (encapsulation of precision)
    private BigDecimal balance;
    private final String accountId;
    private final AccountMetadata metadata;
    
    // Immutable value object (encapsulated metadata)
    public static class AccountMetadata {
        private final String accountHolderName;
        private final String accountType;
        private final String branchCode;
        private final long createdAt;
        
        // Private constructor - use builder
        private AccountMetadata(Builder builder) {
            this.accountHolderName = builder.accountHolderName;
            this.accountType = builder.accountType;
            this.branchCode = builder.branchCode;
            this.createdAt = builder.createdAt;
        }
        
        // Getters (no setters - immutable)
        public String getAccountHolderName() { return accountHolderName; }
        public String getAccountType() { return accountType; }
        public String getBranchCode() { return branchCode; }
        public long getCreatedAt() { return createdAt; }
        
        // Builder pattern for complex construction
        public static class Builder {
            private String accountHolderName;
            private String accountType;
            private String branchCode;
            private long createdAt = System.currentTimeMillis();
            
            public Builder accountHolderName(String name) {
                this.accountHolderName = name;
                return this;
            }
            
            public Builder accountType(String type) {
                this.accountType = type;
                return this;
            }
            
            public Builder branchCode(String code) {
                this.branchCode = code;
                return this;
            }
            
            public Builder createdAt(long timestamp) {
                this.createdAt = timestamp;
                return this;
            }
            
            public AccountMetadata build() {
                // Validation in builder
                if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
                    throw new IllegalStateException("Account holder name is required");
                }
                if (accountType == null || accountType.trim().isEmpty()) {
                    throw new IllegalStateException("Account type is required");
                }
                return new AccountMetadata(this);
            }
        }
        
        public static Builder builder() {
            return new Builder();
        }
    }
    
    // Private constructor - use factory method
    private AdvancedExample(String accountId, BigDecimal initialBalance, AccountMetadata metadata) {
        if (accountId == null || accountId.trim().isEmpty()) {
            throw new IllegalArgumentException("Account ID cannot be null or empty");
        }
        if (initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance must be non-negative");
        }
        if (metadata == null) {
            throw new IllegalArgumentException("Metadata cannot be null");
        }
        
        this.accountId = accountId;
        this.balance = initialBalance.setScale(2, RoundingMode.HALF_UP);
        this.metadata = metadata;
    }
    
    // Factory method for controlled object creation
    public static AdvancedExample createAccount(String accountId, BigDecimal initialBalance, 
                                                AccountMetadata metadata) {
        return new AdvancedExample(accountId, initialBalance, metadata);
    }
    
    // Thread-safe getter with defensive copying
    public BigDecimal getBalance() {
        lock.lock();
        try {
            // Return a copy to prevent external modification
            return balance.setScale(2, RoundingMode.HALF_UP);
        } finally {
            lock.unlock();
        }
    }
    
    // Thread-safe deposit
    public void deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        
        lock.lock();
        try {
            balance = balance.add(amount).setScale(2, RoundingMode.HALF_UP);
        } finally {
            lock.unlock();
        }
    }
    
    // Thread-safe withdrawal
    public void withdraw(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        
        lock.lock();
        try {
            if (balance.compareTo(amount) < 0) {
                throw new IllegalArgumentException("Insufficient funds");
            }
            balance = balance.subtract(amount).setScale(2, RoundingMode.HALF_UP);
        } finally {
            lock.unlock();
        }
    }
    
    // Thread-safe transfer (encapsulates complex operation)
    public void transferTo(AdvancedExample targetAccount, BigDecimal amount) {
        if (targetAccount == null) {
            throw new IllegalArgumentException("Target account cannot be null");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }
        if (targetAccount == this) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }
        
        // Acquire locks in consistent order to avoid deadlock
        AdvancedExample first = this.accountId.compareTo(targetAccount.accountId) < 0 ? this : targetAccount;
        AdvancedExample second = first == this ? targetAccount : this;
        
        first.lock.lock();
        try {
            second.lock.lock();
            try {
                // Double-check balance after acquiring both locks
                if (this.balance.compareTo(amount) < 0) {
                    throw new IllegalArgumentException("Insufficient funds for transfer");
                }
                
                this.balance = this.balance.subtract(amount).setScale(2, RoundingMode.HALF_UP);
                targetAccount.balance = targetAccount.balance.add(amount).setScale(2, RoundingMode.HALF_UP);
            } finally {
                second.lock.unlock();
            }
        } finally {
            first.lock.unlock();
        }
    }
    
    // Getters for immutable fields
    public String getAccountId() {
        return accountId;
    }
    
    // Return defensive copy of metadata
    public AccountMetadata getMetadata() {
        // Since AccountMetadata is immutable, we can return it directly
        // But in general, return defensive copies of mutable objects
        return metadata;
    }
    
    // Encapsulated account summary
    public AccountSummary getAccountSummary() {
        lock.lock();
        try {
            return new AccountSummary(
                accountId,
                balance.setScale(2, RoundingMode.HALF_UP),
                metadata.getAccountHolderName(),
                metadata.getAccountType()
            );
        } finally {
            lock.unlock();
        }
    }
    
    // Immutable value object for account summary
    public static class AccountSummary {
        private final String accountId;
        private final BigDecimal balance;
        private final String accountHolderName;
        private final String accountType;
        
        public AccountSummary(String accountId, BigDecimal balance, 
                            String accountHolderName, String accountType) {
            this.accountId = accountId;
            this.balance = balance;
            this.accountHolderName = accountHolderName;
            this.accountType = accountType;
        }
        
        // Getters
        public String getAccountId() { return accountId; }
        public BigDecimal getBalance() { return balance; }
        public String getAccountHolderName() { return accountHolderName; }
        public String getAccountType() { return accountType; }
        
        @Override
        public String toString() {
            return String.format("Account[%s] %s (%s): $%s", 
                accountId, accountHolderName, accountType, balance);
        }
    }
    
    public static void main(String[] args) {
        // Create metadata using builder
        AccountMetadata metadata = AccountMetadata.builder()
            .accountHolderName("Jane Smith")
            .accountType("PREMIUM")
            .branchCode("NYC-001")
            .build();
        
        // Create account using factory method
        AdvancedExample account1 = AdvancedExample.createAccount(
            "ACC-001", 
            new BigDecimal("1000.00"), 
            metadata
        );
        
        AdvancedExample account2 = AdvancedExample.createAccount(
            "ACC-002",
            new BigDecimal("500.00"),
            AccountMetadata.builder()
                .accountHolderName("Bob Johnson")
                .accountType("STANDARD")
                .branchCode("NYC-001")
                .build()
        );
        
        System.out.println("Initial State:");
        System.out.println(account1.getAccountSummary());
        System.out.println(account2.getAccountSummary());
        
        // Thread-safe operations
        account1.deposit(new BigDecimal("250.50"));
        account1.withdraw(new BigDecimal("100.00"));
        
        System.out.println("\nAfter Operations:");
        System.out.println(account1.getAccountSummary());
        
        // Thread-safe transfer
        account1.transferTo(account2, new BigDecimal("200.00"));
        
        System.out.println("\nAfter Transfer:");
        System.out.println(account1.getAccountSummary());
        System.out.println(account2.getAccountSummary());
    }
}

