package com.intellect.datastructures.hashmaps;

import java.util.HashMap;
import java.util.Map;

/**
 * SIMPLE EXAMPLE: HashMap Basics
 * 
 * Analogy: Library catalog - book title (key) → shelf location (value)
 * 
 * Demonstrates:
 * - Key-value storage
 * - Fast O(1) average access
 * - Common operations
 */
public class SimpleExample {
    
    public static void main(String[] args) {
        // Create HashMap: Key (String) → Value (Integer)
        // Like: Book title → Shelf number
        Map<String, Integer> studentScores = new HashMap<>();
        
        // PUT: O(1) average - Add key-value pair
        studentScores.put("Alice", 95);
        studentScores.put("Bob", 87);
        studentScores.put("Charlie", 92);
        studentScores.put("Diana", 88);
        
        System.out.println("Student Scores: " + studentScores);
        
        // GET: O(1) average - Fast lookup by key
        // Like looking up a book in catalog
        Integer aliceScore = studentScores.get("Alice");
        System.out.println("Alice's score: " + aliceScore);
        
        // ContainsKey: O(1) average - Check if key exists
        if (studentScores.containsKey("Bob")) {
            System.out.println("Bob is in the map");
        }
        
        // ContainsValue: O(n) - Must check all values
        if (studentScores.containsValue(95)) {
            System.out.println("Someone scored 95");
        }
        
        // Size
        System.out.println("Number of students: " + studentScores.size());
        
        // Remove: O(1) average
        studentScores.remove("Charlie");
        System.out.println("After removing Charlie: " + studentScores);
        
        // Iteration
        System.out.println("\nAll students and scores:");
        for (Map.Entry<String, Integer> entry : studentScores.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        
        // Key iteration
        System.out.println("\nAll student names:");
        for (String name : studentScores.keySet()) {
            System.out.println(name);
        }
        
        // Value iteration
        System.out.println("\nAll scores:");
        for (Integer score : studentScores.values()) {
            System.out.println(score);
        }
        
        // Demonstrate collision (conceptually)
        demonstrateCollision();
    }
    
    // Demonstrate how HashMap handles collisions internally
    public static void demonstrateCollision() {
        System.out.println("\n=== Collision Handling ===");
        System.out.println("When two keys hash to same bucket:");
        System.out.println("HashMap uses chaining (linked list)");
        System.out.println("Bucket: [Node1 → Node2 → Node3]");
        System.out.println("Still O(1) average if load factor < 0.75");
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Fast Access: O(1) average for get/put
 * 2. Key-Value: Stores pairs, access by key
 * 3. Hash Function: Converts key to bucket index
 * 4. Collision: Multiple keys → same bucket (handled by chaining)
 * 5. Load Factor: When to resize (default 0.75)
 * 6. No Order: Keys not stored in insertion order (use LinkedHashMap for order)
 */

