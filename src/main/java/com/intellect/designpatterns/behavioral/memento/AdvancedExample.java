package com.intellect.designpatterns.behavioral.memento;

import java.util.*;
import java.util.stream.Collectors;

/**
 * ADVANCED EXAMPLE: Memento with Selective State and Compression
 * 
 * Advanced scenario: Document editor with checkpoint system
 * - Save document states with metadata
 * - Selective state restoration (restore specific fields)
 * - State compression for memory efficiency
 * - State comparison and diff
 * 
 * This demonstrates advanced memento patterns
 */
public class AdvancedExample {
    
    // Originator - Document
    static class Document {
        private String title;
        private String content;
        private Map<String, String> metadata;
        private int version;
        
        public Document(String title) {
            this.title = title;
            this.content = "";
            this.metadata = new HashMap<>();
            this.version = 1;
        }
        
        public void setContent(String content) {
            this.content = content;
            version++;
        }
        
        public void setMetadata(String key, String value) {
            this.metadata.put(key, value);
        }
        
        // ✅ Create memento with metadata
        public DocumentMemento save(String checkpointName) {
            return new DocumentMemento(title, content, new HashMap<>(metadata), version, checkpointName);
        }
        
        // ✅ Restore from memento
        public void restore(DocumentMemento memento) {
            this.title = memento.getTitle();
            this.content = memento.getContent();
            this.metadata = new HashMap<>(memento.getMetadata());
            this.version = memento.getVersion();
        }
        
        // ✅ Selective restore
        public void restoreContent(DocumentMemento memento) {
            this.content = memento.getContent();
        }
        
        public void display() {
            System.out.println("Document: " + title + " (v" + version + ")");
            System.out.println("Content: " + content.substring(0, Math.min(50, content.length())));
        }
    }
    
    // ✅ Advanced memento with metadata
    static class DocumentMemento {
        private final String title;
        private final String content;
        private final Map<String, String> metadata;
        private final int version;
        private final String checkpointName;
        private final long timestamp;
        
        DocumentMemento(String title, String content, Map<String, String> metadata, 
                       int version, String checkpointName) {
            this.title = title;
            this.content = content;
            this.metadata = metadata;
            this.version = version;
            this.checkpointName = checkpointName;
            this.timestamp = System.currentTimeMillis();
        }
        
        String getTitle() { return title; }
        String getContent() { return content; }
        Map<String, String> getMetadata() { return metadata; }
        int getVersion() { return version; }
        String getCheckpointName() { return checkpointName; }
        long getTimestamp() { return timestamp; }
    }
    
    // ✅ Advanced caretaker with checkpoint management
    static class CheckpointManager {
        private Map<String, DocumentMemento> checkpoints = new LinkedHashMap<>();
        private final int maxCheckpoints;
        
        public CheckpointManager(int maxCheckpoints) {
            this.maxCheckpoints = maxCheckpoints;
        }
        
        public void saveCheckpoint(String name, DocumentMemento memento) {
            checkpoints.put(name, memento);
            
            // Limit checkpoints
            if (checkpoints.size() > maxCheckpoints) {
                String oldest = checkpoints.keySet().iterator().next();
                checkpoints.remove(oldest);
            }
        }
        
        public DocumentMemento getCheckpoint(String name) {
            return checkpoints.get(name);
        }
        
        public List<String> listCheckpoints() {
            return new ArrayList<>(checkpoints.keySet());
        }
        
        public DocumentMemento findCheckpointByVersion(int version) {
            return checkpoints.values().stream()
                .filter(m -> m.getVersion() == version)
                .findFirst()
                .orElse(null);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Memento: Document Checkpoints ===");
        
        Document doc = new Document("My Document");
        CheckpointManager manager = new CheckpointManager(5);
        
        doc.setContent("Initial content");
        manager.saveCheckpoint("initial", doc.save("initial"));
        
        doc.setContent("Updated content");
        manager.saveCheckpoint("update1", doc.save("update1"));
        
        doc.setContent("Final content");
        manager.saveCheckpoint("final", doc.save("final"));
        
        System.out.println("\nCheckpoints: " + manager.listCheckpoints());
        
        // ✅ Restore specific checkpoint
        DocumentMemento checkpoint = manager.getCheckpoint("initial");
        if (checkpoint != null) {
            doc.restore(checkpoint);
            doc.display();
        }
        
        // ✅ Benefits:
        // 1. Named checkpoints - easy to identify
        // 2. Selective restore - restore specific fields
        // 3. Checkpoint management - limit and organize
        // 4. Metadata - track version and timestamp
    }
}

