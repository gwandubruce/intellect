package com.intellect.database.mongodb.aggregation;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.Arrays;

/**
 * MONGODB AGGREGATION PIPELINE EXAMPLE
 * 
 * Demonstrates aggregation pipeline stages
 * 
 * Analogy: Assembly line - data flows through stages, each transforms it
 */
public class AggregationExample {
    
    public static void main(String[] args) {
        try (MongoClient client = MongoClients.create("mongodb://localhost:27017")) {
            MongoDatabase db = client.getDatabase("testdb");
            MongoCollection<Document> orders = db.getCollection("orders");
            
            // Example aggregation pipeline
            aggregateOrders(orders);
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
    
    public static void aggregateOrders(MongoCollection<Document> collection) {
        // Aggregation pipeline: $match → $group → $sort
        var pipeline = Arrays.asList(
            // Stage 1: $match - Filter documents (like WHERE in SQL)
            new Document("$match", 
                new Document("status", "completed")
            ),
            
            // Stage 2: $group - Group and aggregate (like GROUP BY in SQL)
            new Document("$group",
                new Document("_id", "$customerId")
                    .append("totalAmount", new Document("$sum", "$amount"))
                    .append("orderCount", new Document("$sum", 1))
            ),
            
            // Stage 3: $sort - Sort results (like ORDER BY in SQL)
            new Document("$sort", 
                new Document("totalAmount", -1)  // -1 = descending
            ),
            
            // Stage 4: $limit - Limit results (like LIMIT in SQL)
            new Document("$limit", 10)
        );
        
        System.out.println("Aggregation Pipeline:");
        System.out.println("1. $match: Filter completed orders");
        System.out.println("2. $group: Group by customer, sum amounts");
        System.out.println("3. $sort: Sort by total amount descending");
        System.out.println("4. $limit: Top 10 customers");
        
        // Execute aggregation
        for (Document doc : collection.aggregate(pipeline)) {
            System.out.println(doc.toJson());
        }
    }
}

/**
 * KEY STAGES:
 * 
 * $match: Filter documents (WHERE)
 * $group: Group and aggregate (GROUP BY)
 * $sort: Sort results (ORDER BY)
 * $project: Reshape documents (SELECT)
 * $lookup: Join collections (JOIN)
 * $unwind: Deconstruct arrays
 */

