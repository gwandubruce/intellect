package com.intellect.springboot.advanced;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * TRANSACTION MANAGEMENT
 * 
 * Demonstrates Spring's declarative transaction management
 * 
 * Analogy: Transaction = All-or-nothing operation (like bank transfer)
 * 
 * ACID Properties:
 * - Atomicity: All or nothing
 * - Consistency: Valid state transitions
 * - Isolation: Concurrent transactions don't interfere
 * - Durability: Committed changes persist
 */
@Service
public class TransactionManagementExample {
    
    /**
     * @Transactional - Declarative transaction management
     * 
     * Default: Propagation.REQUIRED, Isolation.DEFAULT
     */
    @Transactional
    public void transferMoney(Long fromAccount, Long toAccount, Double amount) {
        // Both operations succeed or both fail
        debitAccount(fromAccount, amount);
        creditAccount(toAccount, amount);
    }
    
    /**
     * @Transactional with rollback rules
     */
    @Transactional(rollbackFor = Exception.class)
    public void transferWithRollback(Long fromAccount, Long toAccount, Double amount) {
        debitAccount(fromAccount, amount);
        creditAccount(toAccount, amount);
        // Will rollback on any exception
    }
    
    /**
     * @Transactional with no rollback
     */
    @Transactional(noRollbackFor = IllegalArgumentException.class)
    public void transferNoRollback(Long fromAccount, Long toAccount, Double amount) {
        // Won't rollback on IllegalArgumentException
        debitAccount(fromAccount, amount);
        creditAccount(toAccount, amount);
    }
    
    /**
     * @Transactional with isolation level
     * 
     * Isolation Levels:
     * - READ_UNCOMMITTED: Dirty reads allowed
     * - READ_COMMITTED: Prevents dirty reads (default for most DBs)
     * - REPEATABLE_READ: Prevents non-repeatable reads
     * - SERIALIZABLE: Highest isolation, prevents phantom reads
     */
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void readCommittedOperation() {
        // Read committed data only
    }
    
    /**
     * @Transactional with propagation
     * 
     * Propagation Types:
     * - REQUIRED: Use existing or create new (default)
     * - REQUIRES_NEW: Always create new transaction
     * - SUPPORTS: Use existing if available, else non-transactional
     * - NOT_SUPPORTED: Suspend current transaction if exists
     * - MANDATORY: Must have existing transaction
     * - NEVER: Must not have transaction
     * - NESTED: Nested transaction (savepoint)
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void requiresNewTransaction() {
        // Always creates new transaction
    }
    
    /**
     * @Transactional with timeout
     */
    @Transactional(timeout = 30)  // 30 seconds
    public void longRunningOperation() {
        // Transaction times out after 30 seconds
    }
    
    /**
     * @Transactional read-only
     */
    @Transactional(readOnly = true)
    public void readOnlyOperation() {
        // Optimized for read operations
        // No write operations allowed
    }
    
    /**
     * Nested transactions
     */
    @Transactional(propagation = Propagation.NESTED)
    public void nestedTransaction() {
        // Creates savepoint
        // Can rollback independently
    }
    
    /**
     * Programmatic transaction management
     */
    @Service
    static class ProgrammaticTransactionExample {
        
        private final org.springframework.transaction.PlatformTransactionManager transactionManager;
        
        public ProgrammaticTransactionExample(
                org.springframework.transaction.PlatformTransactionManager transactionManager) {
            this.transactionManager = transactionManager;
        }
        
        public void programmaticTransaction() {
            org.springframework.transaction.support.TransactionTemplate transactionTemplate = 
                new org.springframework.transaction.support.TransactionTemplate(transactionManager);
            
            transactionTemplate.execute(status -> {
                // Transactional code here
                return null;
            });
        }
    }
    
    // Helper methods
    private void debitAccount(Long accountId, Double amount) {
        // Debit logic
    }
    
    private void creditAccount(Long accountId, Double amount) {
        // Credit logic
    }
}

/**
 * TRANSACTION CONFIGURATION
 * 
 * @Configuration
 * @EnableTransactionManagement
 * public class TransactionConfig {
 *     
 *     @Bean
 *     public PlatformTransactionManager transactionManager(EntityManagerFactory emf) {
 *         JpaTransactionManager transactionManager = new JpaTransactionManager();
 *         transactionManager.setEntityManagerFactory(emf);
 *         return transactionManager;
 *     }
 * }
 * 
 * KEY ANNOTATIONS:
 * 
 * @EnableTransactionManagement - Enable transaction management
 * @Transactional - Declare transaction boundaries
 * 
 * TRANSACTION ISOLATION LEVELS:
 * 
 * 1. READ_UNCOMMITTED: Lowest isolation, dirty reads possible
 * 2. READ_COMMITTED: Prevents dirty reads (default)
 * 3. REPEATABLE_READ: Prevents non-repeatable reads
 * 4. SERIALIZABLE: Highest isolation, prevents all anomalies
 * 
 * PROPAGATION BEHAVIORS:
 * 
 * - REQUIRED: Join existing or create new
 * - REQUIRES_NEW: Always create new (suspends existing)
 * - NESTED: Create savepoint (can rollback independently)
 * - SUPPORTS: Use if exists, else non-transactional
 * - NOT_SUPPORTED: Suspend if exists
 * - MANDATORY: Must have transaction
 * - NEVER: Must not have transaction
 * 
 * BEST PRACTICES:
 * 
 * 1. Keep transactions short
 * 2. Use appropriate isolation level
 * 3. Handle exceptions properly
 * 4. Use read-only for queries
 * 5. Avoid long-running operations in transactions
 * 6. Use REQUIRES_NEW for independent operations
 */

