package com.intellect.designpatterns.creational.prototype;

import java.util.*;

/**
 * INTERMEDIATE EXAMPLE: Prototype with Registry and Deep Cloning
 * 
 * Real-world scenario: Document Template System
 * - Template registry for common documents
 * - Deep cloning of complex objects
 * - Template customization
 * - Version management
 * 
 * This demonstrates prototype in a production scenario
 */
public class IntermediateExample {
    
    // Complex document with nested objects
    static class Document implements Cloneable {
        private String title;
        private String content;
        private List<Section> sections;
        private Map<String, String> metadata;
        private DocumentStyle style;
        
        public Document(String title, String content) {
            this.title = title;
            this.content = content;
            this.sections = new ArrayList<>();
            this.metadata = new HashMap<>();
            this.style = new DocumentStyle();
        }
        
        public void addSection(Section section) {
            sections.add(section);
        }
        
        public void setMetadata(String key, String value) {
            metadata.put(key, value);
        }
        
        public void setStyle(DocumentStyle style) {
            this.style = style;
        }
        
        // ✅ Deep clone implementation
        @Override
        public Document clone() {
            try {
                Document cloned = (Document) super.clone();
                // ✅ Deep copy collections
                cloned.sections = new ArrayList<>();
                for (Section section : this.sections) {
                    cloned.sections.add(section.clone());
                }
                // ✅ Deep copy map
                cloned.metadata = new HashMap<>(this.metadata);
                // ✅ Deep copy nested object
                cloned.style = this.style.clone();
                return cloned;
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }
        
        @Override
        public String toString() {
            return String.format("Document{title='%s', sections=%d, metadata=%d}",
                title, sections.size(), metadata.size());
        }
    }
    
    static class Section implements Cloneable {
        private String heading;
        private String body;
        
        public Section(String heading, String body) {
            this.heading = heading;
            this.body = body;
        }
        
        @Override
        public Section clone() {
            try {
                return (Section) super.clone();
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    static class DocumentStyle implements Cloneable {
        private String fontFamily = "Arial";
        private int fontSize = 12;
        private String color = "black";
        
        @Override
        public DocumentStyle clone() {
            try {
                return (DocumentStyle) super.clone();
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    // ✅ Prototype Registry
    static class DocumentTemplateRegistry {
        private static final Map<String, Document> templates = new HashMap<>();
        
        static {
            // Register default templates
            Document invoiceTemplate = new Document("Invoice", "Invoice Template");
            invoiceTemplate.addSection(new Section("Header", "Company Information"));
            invoiceTemplate.addSection(new Section("Items", "Item List"));
            invoiceTemplate.addSection(new Section("Total", "Total Amount"));
            invoiceTemplate.setMetadata("type", "invoice");
            register("invoice", invoiceTemplate);
            
            Document reportTemplate = new Document("Report", "Report Template");
            reportTemplate.addSection(new Section("Introduction", "Introduction"));
            reportTemplate.addSection(new Section("Body", "Main Content"));
            reportTemplate.addSection(new Section("Conclusion", "Conclusion"));
            reportTemplate.setMetadata("type", "report");
            register("report", reportTemplate);
        }
        
        public static void register(String name, Document template) {
            templates.put(name, template);
        }
        
        public static Document getTemplate(String name) {
            Document template = templates.get(name);
            if (template == null) {
                throw new IllegalArgumentException("Template not found: " + name);
            }
            return template.clone();  // ✅ Clone template
        }
        
        public static Set<String> getAvailableTemplates() {
            return templates.keySet();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Prototype: Document Templates ===");
        
        // ✅ Clone template from registry
        Document invoice1 = DocumentTemplateRegistry.getTemplate("invoice");
        invoice1.setMetadata("invoiceNumber", "INV-001");
        System.out.println("Invoice 1: " + invoice1);
        
        Document invoice2 = DocumentTemplateRegistry.getTemplate("invoice");
        invoice2.setMetadata("invoiceNumber", "INV-002");
        System.out.println("Invoice 2: " + invoice2);
        
        // ✅ Verify they are different instances
        System.out.println("Different instances: " + (invoice1 != invoice2));
        
        System.out.println("\nAvailable templates: " + DocumentTemplateRegistry.getAvailableTemplates());
        
        // ✅ Benefits:
        // 1. Fast template creation - clone is faster than creating from scratch
        // 2. Template preservation - original template unchanged
        // 3. Deep cloning - nested objects cloned properly
        // 4. Registry - centralized template management
    }
}

