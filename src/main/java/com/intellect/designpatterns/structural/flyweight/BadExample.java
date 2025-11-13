package com.intellect.designpatterns.structural.flyweight;

/**
 * BAD EXAMPLE: Creating New Objects Every Time
 * 
 * Problem: Creating new object for each character wastes memory
 * 
 * Anti-patterns demonstrated:
 * - Creating new objects instead of reusing
 * - Storing all state in each object
 * - Memory waste
 * - Poor performance
 */
public class BadExample {
    
    // ❌ BAD: Each character stores all state (intrinsic + extrinsic)
    // No sharing, creates new object every time
    
    static class Character {
        // ❌ PROBLEM: Storing both intrinsic and extrinsic state
        private final char symbol;      // Intrinsic (could be shared)
        private final int x;            // Extrinsic (unique per instance)
        private final int y;            // Extrinsic (unique per instance)
        private final String color;     // Extrinsic (unique per instance)
        
        public Character(char symbol, int x, int y, String color) {
            this.symbol = symbol;
            this.x = x;
            this.y = y;
            this.color = color;
        }
        
        public void display() {
            System.out.println("Character '" + symbol + "' at (" + x + ", " + y + ") with color " + color);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Bad Example: Creating New Objects ===");
        
        // ❌ BAD: Creating new object for each character
        // Even if same letter, creates new object
        
        System.out.println("\n--- Creating Text: 'HELLO' ---");
        
        Character h1 = new Character('H', 0, 0, "black");
        h1.display();
        
        Character e1 = new Character('E', 1, 0, "black");
        e1.display();
        
        Character l1 = new Character('L', 2, 0, "black");
        l1.display();
        
        Character l2 = new Character('L', 3, 0, "red");  // ❌ New object, even though 'L' already exists!
        l2.display();
        
        Character o1 = new Character('O', 4, 0, "black");
        o1.display();
        
        System.out.println("\n--- Creating More Text: 'HELLO WORLD' ---");
        
        // ❌ PROBLEM: Creating new objects even for same characters
        Character h2 = new Character('H', 0, 1, "blue");  // ❌ New object for 'H'!
        h2.display();
        
        Character w1 = new Character('W', 6, 1, "black");
        w1.display();
        
        Character o2 = new Character('O', 7, 1, "green");  // ❌ New object for 'O'!
        o2.display();
        
        // ❌ PROBLEMS:
        // 1. Memory waste - creating many duplicate objects
        // 2. Poor performance - object creation is expensive
        // 3. Not scalable - with millions of characters, memory explodes
        // 4. No sharing - same character created multiple times
        
        System.out.println("\n--- Memory Analysis ---");
        System.out.println("For text 'HELLO WORLD' (13 characters):");
        System.out.println("  - Created 13 Character objects");
        System.out.println("  - But only 7 unique characters (H, E, L, L, O, W, O, R, L, D)");
        System.out.println("  - Wasted memory on duplicate 'L' and 'O' objects");
        System.out.println("  - With 1 million characters, creates 1 million objects!");
    }
}

/**
 * WHY THIS IS BAD:
 * 
 * 1. Memory Waste: Creating many duplicate objects
 * 2. Poor Performance: Object creation is expensive
 * 3. Not Scalable: With millions of characters, memory explodes
 * 4. No Sharing: Same character created multiple times
 * 5. Inefficient: Storing intrinsic state (shared) in each object
 * 
 * SOLUTION: Use Flyweight Pattern to share objects!
 */

