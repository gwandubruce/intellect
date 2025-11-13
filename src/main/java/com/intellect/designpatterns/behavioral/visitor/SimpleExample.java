package com.intellect.designpatterns.behavioral.visitor;

/**
 * SIMPLE EXAMPLE: Visitor Pattern
 * 
 * Story: Document Visitor - Different visitors perform different operations
 * Document has elements (Text, Image, Paragraph)
 * Visitors (Renderer, Exporter) perform operations on elements
 * 
 * This demonstrates separating operations from structure
 */
public class SimpleExample {
    
    // ========== VISITOR INTERFACE ==========
    interface DocumentVisitor {
        void visit(TextElement element);
        void visit(ImageElement element);
        void visit(ParagraphElement element);
    }
    
    // ========== ELEMENT INTERFACE ==========
    interface DocumentElement {
        void accept(DocumentVisitor visitor);  // ✅ KEY: Accept visitor
    }
    
    // ========== CONCRETE ELEMENTS ==========
    static class TextElement implements DocumentElement {
        private String content;
        
        public TextElement(String content) {
            this.content = content;
        }
        
        public String getContent() {
            return content;
        }
        
        @Override
        public void accept(DocumentVisitor visitor) {
            visitor.visit(this);  // ✅ KEY: Double dispatch
        }
    }
    
    static class ImageElement implements DocumentElement {
        private String src;
        
        public ImageElement(String src) {
            this.src = src;
        }
        
        public String getSrc() {
            return src;
        }
        
        @Override
        public void accept(DocumentVisitor visitor) {
            visitor.visit(this);
        }
    }
    
    static class ParagraphElement implements DocumentElement {
        private DocumentElement[] children;
        
        public ParagraphElement(DocumentElement... children) {
            this.children = children;
        }
        
        public DocumentElement[] getChildren() {
            return children;
        }
        
        @Override
        public void accept(DocumentVisitor visitor) {
            visitor.visit(this);
            // Visit children
            for (DocumentElement child : children) {
                child.accept(visitor);
            }
        }
    }
    
    // ========== CONCRETE VISITORS ==========
    static class Renderer implements DocumentVisitor {
        @Override
        public void visit(TextElement element) {
            System.out.println("Rendering text: " + element.getContent());
        }
        
        @Override
        public void visit(ImageElement element) {
            System.out.println("Rendering image: " + element.getSrc());
        }
        
        @Override
        public void visit(ParagraphElement element) {
            System.out.println("Rendering paragraph");
        }
    }
    
    static class Exporter implements DocumentVisitor {
        @Override
        public void visit(TextElement element) {
            System.out.println("Exporting text: " + element.getContent());
        }
        
        @Override
        public void visit(ImageElement element) {
            System.out.println("Exporting image: " + element.getSrc());
        }
        
        @Override
        public void visit(ParagraphElement element) {
            System.out.println("Exporting paragraph");
        }
    }
    
    // ========== CLIENT CODE ==========
    public static void main(String[] args) {
        System.out.println("=== Visitor Pattern: Document Processing ===");
        
        // Create document structure
        DocumentElement document = new ParagraphElement(
            new TextElement("Hello"),
            new ImageElement("photo.jpg"),
            new TextElement("World")
        );
        
        // ✅ GOOD: Different visitors perform different operations
        System.out.println("\n--- Rendering Document ---");
        Renderer renderer = new Renderer();
        document.accept(renderer);
        
        System.out.println("\n--- Exporting Document ---");
        Exporter exporter = new Exporter();
        document.accept(exporter);
        
        // ✅ Benefits:
        // 1. Operations separate from structure
        // 2. Easy to add new operations (new visitors)
        // 3. Structure classes don't change
        // 4. Open/Closed Principle
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Operations Separate: Operations separate from structure
 * 2. Easy to Extend: Add new operations (visitors) easily
 * 3. Structure Stable: Structure classes don't change
 * 4. Open/Closed: Open for new visitors, closed for element changes
 * 
 * USE WHEN:
 * - Have stable object structure
 * - Need many operations on structure
 * - Operations should be separate from structure
 * - Want to add operations without modifying classes
 */

