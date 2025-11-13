package com.intellect.designpatterns.structural.proxy;

/**
 * BAD EXAMPLE: Loading All Images Immediately
 * 
 * Problem: Loading all images at startup is slow and wasteful
 * 
 * Anti-patterns demonstrated:
 * - Eager loading - loading everything upfront
 * - No lazy loading - can't defer expensive operations
 * - Poor performance - slow startup
 * - Memory waste - loading unused resources
 */
public class BadExample {
    
    // ❌ BAD: Real image loads immediately, no proxy
    
    static class Image {
        private String fileName;
        
        public Image(String fileName) {
            this.fileName = fileName;
            // ❌ PROBLEM: Loads image immediately, even if never displayed
            loadFromDisk();
        }
        
        private void loadFromDisk() {
            System.out.println("Loading image from disk: " + fileName);
            // Simulate expensive operation
            try {
                Thread.sleep(1000);  // Simulate loading time
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Image loaded: " + fileName);
        }
        
        public void display() {
            System.out.println("Displaying image: " + fileName);
        }
        
        public String getFileName() {
            return fileName;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Bad Example: Eager Loading ===");
        
        // ❌ BAD: All images loaded immediately, even if never used
        System.out.println("\n--- Creating Images ---");
        long startTime = System.currentTimeMillis();
        
        Image image1 = new Image("photo1.jpg");  // ❌ Loads immediately
        Image image2 = new Image("photo2.jpg");  // ❌ Loads immediately
        Image image3 = new Image("photo3.jpg");  // ❌ Loads immediately
        
        long endTime = System.currentTimeMillis();
        System.out.println("\nTime to create all images: " + (endTime - startTime) + "ms");
        
        // ❌ PROBLEM: Image 3 loaded but never displayed
        System.out.println("\n--- Displaying Image 1 ---");
        image1.display();
        
        System.out.println("\n--- Displaying Image 2 ---");
        image2.display();
        
        // ❌ PROBLEM: Image 3 was loaded but never used
        System.out.println("\n--- Image 3 was loaded but never displayed ---");
        
        // ❌ PROBLEMS:
        // 1. Slow startup - all images loaded upfront
        // 2. Memory waste - loading unused images
        // 3. Poor performance - blocking operations at startup
        // 4. No lazy loading - can't defer expensive operations
        // 5. Not scalable - with many images, startup becomes very slow
    }
}

/**
 * WHY THIS IS BAD:
 * 
 * 1. Slow Startup: All images loaded immediately, blocking startup
 * 2. Memory Waste: Loading images that may never be used
 * 3. Poor Performance: Expensive operations at startup
 * 4. No Lazy Loading: Can't defer expensive operations
 * 5. Not Scalable: With many images, startup becomes very slow
 * 
 * SOLUTION: Use Proxy Pattern for lazy loading!
 */

