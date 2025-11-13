package com.intellect.database.mongodb.basics;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;

import java.util.Arrays;

/**
 * MONGODB BASICS - The Flexible Filing Cabinet
 * 
 * Analogy: MongoDB = Flexible filing cabinet (no fixed structure)
 * - SQL = Rigid forms with fixed fields
 * - MongoDB = Flexible sticky notes (documents)
 * 
 * Key Concepts:
 * - Collection = Table (but no schema)
 * - Document = Row (but flexible structure)
 * - Field = Column (but can vary per document)
 */
public class MongoDBExample {
    
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "testdb";
    private static final String COLLECTION_NAME = "users";
    
    public static void main(String[] args) {
        // Connect to MongoDB
        try (MongoClient mongoClient = MongoClients.create(CONNECTION_STRING)) {
            MongoDatabase database = mongoClient.getDatabase(DATABASE_NAME);
            MongoCollection<Document> collection = database.getCollection(COLLECTION_NAME);
            
            // CRUD Operations
            createDocument(collection);
            readDocuments(collection);
            updateDocument(collection);
            deleteDocument(collection);
            
        } catch (Exception e) {
            System.err.println("MongoDB error: " + e.getMessage());
        }
    }
    
    /**
     * CREATE - Insert document
     * Analogy: Adding a new sticky note to the filing cabinet
     */
    public static void createDocument(MongoCollection<Document> collection) {
        // Create a document (like a flexible form)
        Document user = new Document("name", "John Doe")
                .append("email", "john@example.com")
                .append("age", 30)
                .append("hobbies", Arrays.asList("reading", "coding"));
        
        // Insert one document
        collection.insertOne(user);
        System.out.println("Document inserted!");
        
        // Insert multiple documents
        Document user2 = new Document("name", "Jane Smith")
                .append("email", "jane@example.com")
                .append("age", 25)
                .append("city", "New York");  // Different structure - that's OK!
        
        collection.insertOne(user2);
        System.out.println("Multiple documents inserted!");
    }
    
    /**
     * READ - Find documents
     * Analogy: Searching through sticky notes
     */
    public static void readDocuments(MongoCollection<Document> collection) {
        System.out.println("\n=== All Documents ===");
        // Find all documents
        for (Document doc : collection.find()) {
            System.out.println(doc.toJson());
        }
        
        System.out.println("\n=== Find by Name ===");
        // Find specific document
        Document user = collection.find(Filters.eq("name", "John Doe")).first();
        if (user != null) {
            System.out.println("Found: " + user.toJson());
        }
        
        System.out.println("\n=== Find with Conditions ===");
        // Find documents with age > 25
        for (Document doc : collection.find(Filters.gt("age", 25))) {
            System.out.println(doc.toJson());
        }
    }
    
    /**
     * UPDATE - Modify document
     * Analogy: Updating information on a sticky note
     */
    public static void updateDocument(MongoCollection<Document> collection) {
        // Update one document
        collection.updateOne(
            Filters.eq("name", "John Doe"),
            Updates.set("age", 31)
        );
        System.out.println("\nDocument updated!");
        
        // Update multiple fields
        collection.updateOne(
            Filters.eq("name", "Jane Smith"),
            Updates.combine(
                Updates.set("age", 26),
                Updates.set("status", "active")
            )
        );
        System.out.println("Multiple fields updated!");
    }
    
    /**
     * DELETE - Remove document
     * Analogy: Removing a sticky note from the filing cabinet
     */
    public static void deleteDocument(MongoCollection<Document> collection) {
        // Delete one document
        collection.deleteOne(Filters.eq("name", "John Doe"));
        System.out.println("\nDocument deleted!");
        
        // Delete multiple documents
        // collection.deleteMany(Filters.gt("age", 30));
    }
}

/**
 * KEY CONCEPTS:
 * 
 * 1. Document: Flexible JSON-like structure (no fixed schema)
 * 2. Collection: Group of documents (like table, but no schema)
 * 3. CRUD: Create, Read, Update, Delete operations
 * 4. Filters: Query conditions (eq, gt, lt, etc.)
 * 5. Updates: Modification operations (set, inc, push, etc.)
 * 
 * SQL vs MongoDB:
 * - Table → Collection
 * - Row → Document
 * - Column → Field
 * - JOIN → $lookup (aggregation)
 * - WHERE → Filters
 */

