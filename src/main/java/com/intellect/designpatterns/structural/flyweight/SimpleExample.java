package com.intellect.designpatterns.structural.flyweight;

import java.util.HashMap;
import java.util.Map;

/**
 * SIMPLE EXAMPLE: Flyweight Pattern
 * 
 * Story: Text Editor - Millions of characters, but only 26 letters
 * Instead of creating new object for each 'A', reuse the same 'A' object
 * Only store intrinsic state (the letter 'A') once
 * Store extrinsic state (position, color) separately
 * 
 * This demonstrates sharing objects to reduce memory
 */
public class SimpleExample {
    
    // ========== FLYWEIGHT INTERFACE ==========
    // Defines operations that use extrinsic state
    
    interface Character {
        void display(int x, int y, String color);  // Extrinsic state passed as parameters
    }
    
    // ========== CONCRETE FLYWEIGHT ==========
    // Stores intrinsic state (shared)
    
    static class ConcreteCharacter implements Character {
        // ✅ INTRINSIC STATE: Shared, immutable
        private final char symbol;
        
        public ConcreteCharacter(char symbol) {
            this.symbol = symbol;
        }
        
        // ✅ EXTRINSIC STATE: Passed as parameters (not stored)
        @Override
        public void display(int x, int y, String color) {
            System.out.println("Character '" + symbol + "' at (" + x + ", " + y + ") with color " + color);
        }
        
        public char getSymbol() {
            return symbol;
        }
    }
    
    // ========== FLYWEIGHT FACTORY ==========
    // Creates and manages flyweight objects
    // Ensures sharing - same character object reused
    
    static class CharacterFactory {
        // ✅ KEY: Pool of shared flyweight objects
        private static final Map<Character, ConcreteCharacter> characterPool = new HashMap<>();
        
        // ✅ KEY: Get or create flyweight
        public static ConcreteCharacter getCharacter(char symbol) {
            // Check if character already exists in pool
            ConcreteCharacter character = characterPool.get(symbol);
            
            if (character == null) {
                // Create new character only if not in pool
                character = new ConcreteCharacter(symbol);
                characterPool.put(symbol, character);
                System.out.println("Created new character: " + symbol);
            } else {
                System.out.println("Reused existing character: " + symbol);
            }
            
            return character;
        }
        
        public static int getPoolSize() {
            return characterPool.size();
        }
    }
    
    // ========== CLIENT CODE ==========
    // Uses flyweights with extrinsic state
    
    public static void main(String[] args) {
        System.out.println("=== Flyweight Pattern: Character Pool ===");
        
        // ✅ GOOD: Same character object reused multiple times
        // Only intrinsic state (the letter) is stored
        // Extrinsic state (position, color) passed as parameters
        
        System.out.println("\n--- Creating Text: 'HELLO' ---");
        
        // Create characters - same 'H' object will be reused if needed
        ConcreteCharacter h1 = CharacterFactory.getCharacter('H');
        h1.display(0, 0, "black");
        
        ConcreteCharacter e1 = CharacterFactory.getCharacter('E');
        e1.display(1, 0, "black");
        
        ConcreteCharacter l1 = CharacterFactory.getCharacter('L');
        l1.display(2, 0, "black");
        
        ConcreteCharacter l2 = CharacterFactory.getCharacter('L');  // ✅ Reused!
        l2.display(3, 0, "red");  // Different color (extrinsic state)
        
        ConcreteCharacter o1 = CharacterFactory.getCharacter('O');
        o1.display(4, 0, "black");
        
        System.out.println("\n--- Creating More Text: 'HELLO WORLD' ---");
        
        // ✅ GOOD: Reusing existing characters
        ConcreteCharacter h2 = CharacterFactory.getCharacter('H');  // ✅ Reused!
        h2.display(0, 1, "blue");
        
        ConcreteCharacter w1 = CharacterFactory.getCharacter('W');
        w1.display(6, 1, "black");
        
        ConcreteCharacter o2 = CharacterFactory.getCharacter('O');  // ✅ Reused!
        o2.display(7, 1, "green");
        
        System.out.println("\n--- Character Pool Statistics ---");
        System.out.println("Total unique characters in pool: " + CharacterFactory.getPoolSize());
        System.out.println("Characters used: H, E, L, O, W, R, D");
        System.out.println("Memory saved: Instead of 13 character objects, only " + 
                          CharacterFactory.getPoolSize() + " objects created!");
        
        // ✅ Benefits:
        // 1. Memory efficient - shared objects instead of many duplicates
        // 2. Performance - object creation is expensive, reuse is cheap
        // 3. Scalable - works with millions of characters
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Memory Efficient: Shared objects instead of many duplicates
 * 2. Performance: Object creation is expensive, reuse is cheap
 * 3. Scalable: Works with millions of objects
 * 4. Separation: Intrinsic state (shared) vs Extrinsic state (unique)
 * 
 * USE WHEN:
 * - Need large number of similar objects
 * - Object creation is expensive
 * - Memory usage is a concern
 * - Objects have shared intrinsic state
 */

