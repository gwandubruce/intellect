package com.intellect.designpatterns.structural.flyweight;

import java.util.*;

/**
 * INTERMEDIATE EXAMPLE: Flyweight with Game Sprite System
 * 
 * Real-world scenario: 2D game with thousands of sprites
 * - Same sprite images reused many times
 * - Only position (extrinsic) differs
 * - Sprite image (intrinsic) shared
 * - Memory optimization
 * 
 * This demonstrates flyweight in a production scenario
 */
public class IntermediateExample {
    
    // ✅ Intrinsic state (shared)
    static class SpriteImage {
        private final String imagePath;
        private final int width;
        private final int height;
        private final byte[] imageData;  // Simulated image data
        
        public SpriteImage(String imagePath, int width, int height) {
            this.imagePath = imagePath;
            this.width = width;
            this.height = height;
            // Simulate loading image data (expensive operation)
            this.imageData = new byte[width * height * 4];  // RGBA
            System.out.println("Loading sprite image: " + imagePath + " (" + width + "x" + height + ")");
        }
        
        public void render(int x, int y) {
            System.out.println("Rendering sprite at (" + x + ", " + y + ") from " + imagePath);
        }
        
        public String getImagePath() {
            return imagePath;
        }
    }
    
    // ✅ Flyweight factory
    static class SpriteFactory {
        private static final Map<String, SpriteImage> spritePool = new HashMap<>();
        
        public static SpriteImage getSprite(String imagePath, int width, int height) {
            String key = imagePath + "_" + width + "_" + height;
            SpriteImage sprite = spritePool.get(key);
            
            if (sprite == null) {
                sprite = new SpriteImage(imagePath, width, height);
                spritePool.put(key, sprite);
                System.out.println("Created new sprite: " + key);
            } else {
                System.out.println("Reused sprite: " + key);
            }
            
            return sprite;
        }
        
        public static int getPoolSize() {
            return spritePool.size();
        }
    }
    
    // ✅ Flyweight with extrinsic state
    static class Sprite {
        private final SpriteImage image;  // Intrinsic (shared)
        private int x, y;  // Extrinsic (unique per sprite)
        
        public Sprite(String imagePath, int width, int height, int x, int y) {
            this.image = SpriteFactory.getSprite(imagePath, width, height);
            this.x = x;
            this.y = y;
        }
        
        public void render() {
            image.render(x, y);
        }
        
        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Flyweight: Game Sprites ===");
        
        // ✅ Create many sprites - same image reused
        List<Sprite> sprites = new ArrayList<>();
        
        // Create 100 enemy sprites - same image
        for (int i = 0; i < 100; i++) {
            sprites.add(new Sprite("enemy.png", 32, 32, i * 10, 0));
        }
        
        // Create 50 bullet sprites - same image
        for (int i = 0; i < 50; i++) {
            sprites.add(new Sprite("bullet.png", 8, 8, i * 5, 100));
        }
        
        System.out.println("\nTotal sprites created: " + sprites.size());
        System.out.println("Unique sprite images in pool: " + SpriteFactory.getPoolSize());
        System.out.println("Memory saved: Instead of " + sprites.size() + " images, only " + 
                          SpriteFactory.getPoolSize() + " images loaded!");
        
        // ✅ Benefits:
        // 1. Memory efficient - shared intrinsic state
        // 2. Performance - image loaded once, reused many times
        // 3. Scalable - works with thousands of objects
        // 4. Separation - intrinsic vs extrinsic state
    }
}

