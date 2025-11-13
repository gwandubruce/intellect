package com.intellect.designpatterns.structural.proxy;

/**
 * SIMPLE EXAMPLE: Proxy Pattern
 * 
 * Story: Image Loading - Large images are expensive to load
 * Proxy loads image only when it's actually displayed (lazy loading)
 * Provides same interface as real image
 * Controls access and adds functionality (loading message)
 * 
 * This demonstrates controlling access to expensive objects
 */
public class SimpleExample {
    
    // ========== SUBJECT INTERFACE ==========
    // Common interface for proxy and real object
    
    interface Image {
        void display();
        String getFileName();
    }
    
    // ========== REAL SUBJECT ==========
    // The actual expensive object
    
    static class RealImage implements Image {
        private String fileName;
        
        public RealImage(String fileName) {
            this.fileName = fileName;
            // ✅ EXPENSIVE OPERATION: Loading image from disk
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
        
        @Override
        public void display() {
            System.out.println("Displaying image: " + fileName);
        }
        
        @Override
        public String getFileName() {
            return fileName;
        }
    }
    
    // ========== PROXY ==========
    // Controls access to real object
    // Provides same interface, adds functionality
    
    static class ImageProxy implements Image {
        private String fileName;
        private RealImage realImage;  // ✅ Lazy: Only created when needed
        
        public ImageProxy(String fileName) {
            this.fileName = fileName;
            // ✅ KEY: Don't load image yet - lazy loading
            System.out.println("Proxy created for: " + fileName + " (image not loaded yet)");
        }
        
        @Override
        public void display() {
            // ✅ KEY: Load image only when actually needed
            if (realImage == null) {
                realImage = new RealImage(fileName);  // Lazy loading
            }
            realImage.display();
        }
        
        @Override
        public String getFileName() {
            return fileName;
        }
    }
    
    // ========== CLIENT CODE ==========
    // Uses proxy, doesn't know if it's proxy or real object
    
    public static void main(String[] args) {
        System.out.println("=== Proxy Pattern: Lazy Image Loading ===");
        
        // ✅ GOOD: Create proxy - image not loaded yet
        System.out.println("\n--- Creating Image Proxies ---");
        Image image1 = new ImageProxy("photo1.jpg");
        Image image2 = new ImageProxy("photo2.jpg");
        Image image3 = new ImageProxy("photo3.jpg");
        
        // ✅ KEY: Images not loaded yet - fast creation
        System.out.println("\nAll proxies created (no images loaded yet)");
        
        // ✅ GOOD: Load image only when displayed
        System.out.println("\n--- Displaying Image 1 ---");
        image1.display();  // Now loads image1
        
        System.out.println("\n--- Displaying Image 2 ---");
        image2.display();  // Now loads image2
        
        // ✅ GOOD: Image 3 never loaded (not displayed)
        System.out.println("\n--- Image 3 never displayed, so never loaded ---");
        
        // ✅ Benefits:
        // 1. Lazy loading - images loaded only when needed
        // 2. Performance - fast startup, load on demand
        // 3. Memory efficient - don't load unused images
        // 4. Same interface - client doesn't know it's a proxy
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Lazy Loading: Object created only when needed
 * 2. Access Control: Can check permissions before access
 * 3. Additional Functionality: Logging, caching, monitoring
 * 4. Performance: Fast startup, load on demand
 * 5. Memory Efficient: Don't create expensive objects unnecessarily
 * 
 * USE WHEN:
 * - Need lazy loading
 * - Need access control
 * - Need logging or monitoring
 * - Need caching
 * - Need remote access
 */

