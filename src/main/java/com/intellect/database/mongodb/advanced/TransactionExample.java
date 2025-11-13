package com.intellect.database.mongodb.advanced;

import com.mongodb.client.ClientSession;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

/**
 * MONGODB TRANSACTIONS
 * 
 * Demonstrates multi-document transactions in MongoDB
 * 
 * Note: Transactions require replica set (not standalone)
 * 
 * Use Cases:
 * - Multi-document operations
 * - Financial transactions
 * - Data consistency requirements
 */
public class TransactionExample {
    
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "testdb";
    
    /**
     * Simple transaction example
     */
    public static void simpleTransaction() {
        try (MongoClient client = MongoClients.create(CONNECTION_STRING)) {
            MongoDatabase database = client.getDatabase(DATABASE_NAME);
            MongoCollection<Document> accounts = database.getCollection("accounts");
            
            try (ClientSession session = client.startSession()) {
                session.startTransaction();
                
                try {
                    // Operation 1: Debit account
                    accounts.updateOne(
                        session,
                        new Document("accountId", 1),
                        new Document("$inc", new Document("balance", -100))
                    );
                    
                    // Operation 2: Credit account
                    accounts.updateOne(
                        session,
                        new Document("accountId", 2),
                        new Document("$inc", new Document("balance", 100))
                    );
                    
                    // Commit transaction
                    session.commitTransaction();
                    System.out.println("Transaction committed successfully");
                    
                } catch (Exception e) {
                    // Rollback on error
                    session.abortTransaction();
                    System.out.println("Transaction aborted: " + e.getMessage());
                    throw e;
                }
            }
        }
    }
    
    /**
     * Transaction with multiple collections
     */
    public static void multiCollectionTransaction() {
        try (MongoClient client = MongoClients.create(CONNECTION_STRING)) {
            MongoDatabase database = client.getDatabase(DATABASE_NAME);
            MongoCollection<Document> orders = database.getCollection("orders");
            MongoCollection<Document> inventory = database.getCollection("inventory");
            
            try (ClientSession session = client.startSession()) {
                session.startTransaction();
                
                try {
                    // Create order
                    Document order = new Document("orderId", 123)
                        .append("productId", 456)
                        .append("quantity", 5)
                        .append("status", "pending");
                    orders.insertOne(session, order);
                    
                    // Update inventory
                    inventory.updateOne(
                        session,
                        new Document("productId", 456),
                        new Document("$inc", new Document("stock", -5))
                    );
                    
                    session.commitTransaction();
                    System.out.println("Multi-collection transaction committed");
                    
                } catch (Exception e) {
                    session.abortTransaction();
                    System.out.println("Transaction aborted: " + e.getMessage());
                    throw e;
                }
            }
        }
    }
    
    /**
     * Transaction with retry logic
     */
    public static void transactionWithRetry() {
        int maxRetries = 3;
        int retryCount = 0;
        
        while (retryCount < maxRetries) {
            try (MongoClient client = MongoClients.create(CONNECTION_STRING)) {
                MongoDatabase database = client.getDatabase(DATABASE_NAME);
                MongoCollection<Document> accounts = database.getCollection("accounts");
                
                try (ClientSession session = client.startSession()) {
                    session.startTransaction();
                    
                    try {
                        // Perform operations
                        accounts.updateOne(
                            session,
                            new Document("accountId", 1),
                            new Document("$inc", new Document("balance", -100))
                        );
                        
                        session.commitTransaction();
                        System.out.println("Transaction successful");
                        return;  // Success, exit retry loop
                        
                    } catch (Exception e) {
                        session.abortTransaction();
                        
                        if (e.getMessage().contains("WriteConflict")) {
                            retryCount++;
                            System.out.println("Write conflict, retrying... (" + retryCount + "/" + maxRetries + ")");
                            Thread.sleep(100);  // Brief delay before retry
                            continue;
                        } else {
                            throw e;  // Non-retryable error
                        }
                    }
                }
            } catch (Exception e) {
                if (retryCount >= maxRetries) {
                    System.out.println("Transaction failed after " + maxRetries + " retries");
                    throw new RuntimeException(e);
                }
            }
        }
    }
    
    /**
     * Read concern and write concern in transactions
     */
    public static void transactionWithConcerns() {
        try (MongoClient client = MongoClients.create(CONNECTION_STRING)) {
            MongoDatabase database = client.getDatabase(DATABASE_NAME);
            MongoCollection<Document> accounts = database.getCollection("accounts");
            
            // Configure read and write concerns
            com.mongodb.ReadConcern readConcern = com.mongodb.ReadConcern.MAJORITY;
            com.mongodb.WriteConcern writeConcern = com.mongodb.WriteConcern.MAJORITY;
            
            try (ClientSession session = client.startSession()) {
                session.startTransaction(
                    com.mongodb.TransactionOptions.builder()
                        .readConcern(readConcern)
                        .writeConcern(writeConcern)
                        .build()
                );
                
                try {
                    // Operations with specified concerns
                    accounts.updateOne(
                        session,
                        new Document("accountId", 1),
                        new Document("$inc", new Document("balance", -100))
                    );
                    
                    session.commitTransaction();
                    
                } catch (Exception e) {
                    session.abortTransaction();
                    throw e;
                }
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== MongoDB Transactions ===\n");
        System.out.println("Note: Transactions require replica set configuration");
        System.out.println("For standalone MongoDB, transactions are not supported");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * TRANSACTION REQUIREMENTS:
 * 
 * 1. Replica set (not standalone)
 * 2. WiredTiger storage engine
 * 3. MongoDB 4.0+ for replica sets
 * 4. MongoDB 4.2+ for sharded clusters
 * 
 * TRANSACTION LIMITATIONS:
 * 
 * 1. 16MB document size limit
 * 2. 60-second timeout (configurable)
 * 3. Cannot create collections/databases
 * 4. Cannot create indexes
 * 5. Cannot use certain operations (listCollections, etc.)
 * 
 * READ CONCERNS:
 * 
 * - local: Read from primary (fastest)
 * - majority: Read from majority of nodes (consistent)
 * - snapshot: Read from snapshot (highest consistency)
 * 
 * WRITE CONCERNS:
 * 
 * - w:1: Acknowledge write to primary
 * - w:majority: Acknowledge write to majority
 * - w:"all": Acknowledge write to all nodes
 * 
 * BEST PRACTICES:
 * 
 * 1. Keep transactions short (< 1 second)
 * 2. Use appropriate read/write concerns
 * 3. Handle write conflicts with retry logic
 * 4. Monitor transaction performance
 * 5. Use transactions only when necessary
 * 6. Consider using change streams for event-driven updates
 */

