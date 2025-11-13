package com.intellect.designpatterns.structural.flyweight;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * ADVANCED EXAMPLE: Flyweight with Thread Safety and Memory Management
 * 
 * Advanced scenario: Text editor with character objects
 * - Millions of characters, but only 256 unique (ASCII)
 * - Thread-safe flyweight factory
 * - Memory management and cleanup
 * - Statistics and monitoring
 * 
 * This demonstrates advanced flyweight patterns
 */
public class AdvancedExample {
    
    // ✅ Intrinsic state (shared)
    static class CharacterGlyph {
        private final char character;
        private final String fontFamily;
        private final int fontSize;
        private final byte[] glyphData;  // Font glyph data
        
        public CharacterGlyph(char character, String fontFamily, int fontSize) {
            this.character = character;
            this.fontFamily = fontFamily;
            this.fontSize = fontSize;
            // Simulate loading glyph data (expensive)
            this.glyphData = new byte[fontSize * fontSize];
            System.out.println("Loading glyph for '" + character + "' in " + fontFamily + " " + fontSize + "pt");
        }
        
        public void render(int x, int y, String color) {
            // Render character at position with color
            System.out.println("Rendering '" + character + "' at (" + x + ", " + y + ") in " + color);
        }
        
        public char getCharacter() {
            return character;
        }
    }
    
    // ✅ Thread-safe flyweight factory
    static class CharacterFactory {
        private static final ConcurrentHashMap<String, CharacterGlyph> glyphPool = new ConcurrentHashMap<>();
        private static final Map<String, Integer> usageCount = new ConcurrentHashMap<>();
        
        public static CharacterGlyph getCharacter(char ch, String fontFamily, int fontSize) {
            String key = ch + "_" + fontFamily + "_" + fontSize;
            
            // ✅ Thread-safe get or create
            return glyphPool.computeIfAbsent(key, k -> {
                usageCount.put(k, 0);
                return new CharacterGlyph(ch, fontFamily, fontSize);
            });
        }
        
        public static void recordUsage(char ch, String fontFamily, int fontSize) {
            String key = ch + "_" + fontFamily + "_" + fontSize;
            usageCount.put(key, usageCount.getOrDefault(key, 0) + 1);
        }
        
        public static int getPoolSize() {
            return glyphPool.size();
        }
        
        public static Map<String, Integer> getUsageStatistics() {
            return new HashMap<>(usageCount);
        }
        
        public static void clearUnused() {
            // Could implement LRU eviction here
            System.out.println("Clearing unused glyphs (simplified)");
        }
    }
    
    // ✅ Flyweight with extrinsic state
    static class TextCharacter {
        private final CharacterGlyph glyph;  // Intrinsic (shared)
        private int x, y;  // Extrinsic (unique)
        private String color;  // Extrinsic (unique)
        
        public TextCharacter(char ch, String fontFamily, int fontSize, int x, int y, String color) {
            this.glyph = CharacterFactory.getCharacter(ch, fontFamily, fontSize);
            this.x = x;
            this.y = y;
            this.color = color;
            CharacterFactory.recordUsage(ch, fontFamily, fontSize);
        }
        
        public void render() {
            glyph.render(x, y, color);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Flyweight: Text Editor ===");
        
        // ✅ Create text with many characters
        List<TextCharacter> text = new ArrayList<>();
        String content = "Hello World! This is a test.";
        
        int x = 0;
        for (char ch : content.toCharArray()) {
            if (ch != ' ') {
                text.add(new TextCharacter(ch, "Arial", 12, x * 10, 0, "black"));
            }
            x++;
        }
        
        System.out.println("\nText length: " + text.size() + " characters");
        System.out.println("Unique glyphs in pool: " + CharacterFactory.getPoolSize());
        System.out.println("Memory saved: " + text.size() + " characters use only " + 
                          CharacterFactory.getPoolSize() + " glyph objects!");
        
        // ✅ Benefits:
        // 1. Thread-safe factory
        // 2. Memory efficient - shared glyphs
        // 3. Statistics - usage tracking
        // 4. Scalable - works with millions of characters
    }
}

