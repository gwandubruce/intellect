package com.intellect.database.mongodb.examples;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.Arrays;

/**
 * REAL-WORLD MONGODB EXAMPLE: Blog System
 * 
 * Demonstrates realistic MongoDB usage with embedded documents
 */
public class RealWorldExample {
    
    public static void main(String[] args) {
        try (MongoClient client = MongoClients.create("mongodb://localhost:27017")) {
            MongoDatabase db = client.getDatabase("blogdb");
            MongoCollection<Document> posts = db.getCollection("posts");
            
            // Create blog post with embedded comments
            createBlogPost(posts);
            
            // Query posts
            queryPosts(posts);
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
    
    private static void createBlogPost(MongoCollection<Document> collection) {
        // Blog post with embedded comments (flexible structure!)
        Document post = new Document("title", "Introduction to MongoDB")
            .append("author", "John Doe")
            .append("content", "MongoDB is a NoSQL database...")
            .append("tags", Arrays.asList("database", "nosql", "mongodb"))
            .append("published", true)
            .append("comments", Arrays.asList(
                new Document("author", "Alice")
                    .append("text", "Great article!")
                    .append("date", new java.util.Date()),
                new Document("author", "Bob")
                    .append("text", "Very helpful")
                    .append("date", new java.util.Date())
            ));
        
        collection.insertOne(post);
        System.out.println("Blog post created");
    }
    
    private static void queryPosts(MongoCollection<Document> collection) {
        // Find published posts
        System.out.println("\nPublished posts:");
        for (Document post : collection.find(new Document("published", true))) {
            System.out.println("Title: " + post.getString("title"));
            System.out.println("Author: " + post.getString("author"));
            System.out.println("Tags: " + post.getList("tags", String.class));
            System.out.println("Comments: " + post.getList("comments", Document.class).size());
            System.out.println();
        }
    }
}

/**
 * KEY CONCEPTS:
 * 
 * 1. Embedded documents (comments in post)
 * 2. Arrays in documents (tags, comments)
 * 3. Flexible schema (can add fields easily)
 * 4. Querying with filters
 */

