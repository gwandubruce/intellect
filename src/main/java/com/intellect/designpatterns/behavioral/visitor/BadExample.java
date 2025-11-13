package com.intellect.designpatterns.behavioral.visitor;

/**
 * BAD EXAMPLE: Operations in Element Classes
 * 
 * Problem: Operations mixed with structure, hard to add new operations
 * 
 * Anti-patterns demonstrated:
 * - Operations in element classes
 * - Hard to add new operations
 * - Violates Open/Closed Principle
 * - Type checking with instanceof
 */
public class BadExample {
    
    // ❌ BAD: Operations in element classes
    interface DocumentElement {
        void render();
        void export();
        // ❌ PROBLEM: Adding new operation requires modifying interface
    }
    
    static class TextElement implements DocumentElement {
        private String content;
        
        public TextElement(String content) {
            this.content = content;
        }
        
        @Override
        public void render() {
            System.out.println("Rendering text: " + content);
        }
        
        @Override
        public void export() {
            System.out.println("Exporting text: " + content);
        }
        
        // ❌ PROBLEM: Must implement all operations
        // ❌ PROBLEM: Adding new operation requires modifying all classes
    }
    
    static class ImageElement implements DocumentElement {
        private String src;
        
        public ImageElement(String src) {
            this.src = src;
        }
        
        @Override
        public void render() {
            System.out.println("Rendering image: " + src);
        }
        
        @Override
        public void export() {
            System.out.println("Exporting image: " + src);
        }
    }
    
    // ❌ BAD: Type checking for operations
    static class DocumentProcessor {
        // ❌ PROBLEM: Type checking with instanceof
        public void process(DocumentElement element, String operation) {
            if (operation.equals("render")) {
                element.render();
            } else if (operation.equals("export")) {
                element.export();
            }
            // ❌ PROBLEM: Adding new operation requires modifying this method
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Bad Example: Operations in Elements ===");
        
        DocumentElement text = new TextElement("Hello");
        DocumentElement image = new ImageElement("photo.jpg");
        
        DocumentProcessor processor = new DocumentProcessor();
        processor.process(text, "render");
        processor.process(image, "export");
        
        // ❌ PROBLEMS:
        // 1. Operations in structure - mixed concerns
        // 2. Hard to add operations - must modify all classes
        // 3. Violates Open/Closed - open for modification
        // 4. Type checking - instanceof checks
        // 5. Not extensible - can't add operations easily
    }
}

/**
 * WHY THIS IS BAD:
 * 
 * 1. Operations in Structure: Operations mixed with data
 * 2. Hard to Add Operations: Must modify all element classes
 * 3. Violates Open/Closed: Open for modification, not extension
 * 4. Type Checking: instanceof checks for operations
 * 5. Not Extensible: Can't add operations without modifying classes
 * 
 * SOLUTION: Use Visitor Pattern to separate operations!
 */

