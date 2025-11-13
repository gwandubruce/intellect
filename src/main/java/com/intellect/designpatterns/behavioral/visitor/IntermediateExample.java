package com.intellect.designpatterns.behavioral.visitor;

import java.util.*;

/**
 * INTERMEDIATE EXAMPLE: Visitor Pattern with Type-Safe Operations
 * 
 * Real-world scenario: Document processing system
 * - Different document elements (Text, Image, Table)
 * - Different operations (Export, Validate, Render)
 * - Operations separated from structure
 * - Easy to add new operations
 * 
 * This demonstrates visitor in a production scenario
 */
public class IntermediateExample {
    
    // Element interface
    interface DocumentElement {
        void accept(DocumentVisitor visitor);
    }
    
    // Visitor interface
    interface DocumentVisitor {
        void visit(TextElement element);
        void visit(ImageElement element);
        void visit(TableElement element);
    }
    
    // Concrete elements
    static class TextElement implements DocumentElement {
        private String content;
        private String font;
        private int size;
        
        public TextElement(String content, String font, int size) {
            this.content = content;
            this.font = font;
            this.size = size;
        }
        
        @Override
        public void accept(DocumentVisitor visitor) {
            visitor.visit(this);
        }
        
        public String getContent() { return content; }
        public String getFont() { return font; }
        public int getSize() { return size; }
    }
    
    static class ImageElement implements DocumentElement {
        private String path;
        private int width;
        private int height;
        
        public ImageElement(String path, int width, int height) {
            this.path = path;
            this.width = width;
            this.height = height;
        }
        
        @Override
        public void accept(DocumentVisitor visitor) {
            visitor.visit(this);
        }
        
        public String getPath() { return path; }
        public int getWidth() { return width; }
        public int getHeight() { return height; }
    }
    
    static class TableElement implements DocumentElement {
        private List<List<String>> data;
        
        public TableElement(List<List<String>> data) {
            this.data = data;
        }
        
        @Override
        public void accept(DocumentVisitor visitor) {
            visitor.visit(this);
        }
        
        public List<List<String>> getData() { return data; }
    }
    
    // Concrete visitors
    static class PDFExporter implements DocumentVisitor {
        @Override
        public void visit(TextElement element) {
            System.out.println("Exporting text to PDF: " + element.getContent());
        }
        
        @Override
        public void visit(ImageElement element) {
            System.out.println("Exporting image to PDF: " + element.getPath());
        }
        
        @Override
        public void visit(TableElement element) {
            System.out.println("Exporting table to PDF: " + element.getData().size() + " rows");
        }
    }
    
    static class HTMLExporter implements DocumentVisitor {
        @Override
        public void visit(TextElement element) {
            System.out.println("Exporting text to HTML: <p>" + element.getContent() + "</p>");
        }
        
        @Override
        public void visit(ImageElement element) {
            System.out.println("Exporting image to HTML: <img src='" + element.getPath() + "'>");
        }
        
        @Override
        public void visit(TableElement element) {
            System.out.println("Exporting table to HTML: <table>...</table>");
        }
    }
    
    static class Validator implements DocumentVisitor {
        private List<String> errors = new ArrayList<>();
        
        @Override
        public void visit(TextElement element) {
            if (element.getContent().isEmpty()) {
                errors.add("Text element is empty");
            }
        }
        
        @Override
        public void visit(ImageElement element) {
            if (element.getWidth() <= 0 || element.getHeight() <= 0) {
                errors.add("Image has invalid dimensions");
            }
        }
        
        @Override
        public void visit(TableElement element) {
            if (element.getData().isEmpty()) {
                errors.add("Table is empty");
            }
        }
        
        public List<String> getErrors() {
            return new ArrayList<>(errors);
        }
        
        public boolean isValid() {
            return errors.isEmpty();
        }
    }
    
    // Document structure
    static class Document {
        private List<DocumentElement> elements = new ArrayList<>();
        
        public void addElement(DocumentElement element) {
            elements.add(element);
        }
        
        public void accept(DocumentVisitor visitor) {
            for (DocumentElement element : elements) {
                element.accept(visitor);
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Visitor: Document Processing ===");
        
        Document doc = new Document();
        doc.addElement(new TextElement("Hello", "Arial", 12));
        doc.addElement(new ImageElement("photo.jpg", 100, 100));
        doc.addElement(new TableElement(List.of(
            List.of("Name", "Age"),
            List.of("John", "25")
        )));
        
        // ✅ Different visitors perform different operations
        System.out.println("--- PDF Export ---");
        doc.accept(new PDFExporter());
        
        System.out.println("\n--- HTML Export ---");
        doc.accept(new HTMLExporter());
        
        System.out.println("\n--- Validation ---");
        Validator validator = new Validator();
        doc.accept(validator);
        System.out.println("Valid: " + validator.isValid());
        
        // ✅ Benefits:
        // 1. Operations separated from structure
        // 2. Easy to add new operations - just add new visitor
        // 3. Type-safe - visitor methods for each element type
        // 4. Open/Closed - open for extension, closed for modification
    }
}

