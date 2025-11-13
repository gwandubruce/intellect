package com.intellect.designpatterns.behavioral.memento;

import java.util.ArrayList;
import java.util.List;

/**
 * SIMPLE EXAMPLE: Memento Pattern
 * 
 * Story: Text Editor Undo/Redo - Save and restore text states
 * Editor saves snapshots (mementos) of text
 * Can restore any previous snapshot
 * 
 * This demonstrates saving and restoring object state
 */
public class SimpleExample {
    
    // ========== MEMENTO ==========
    // Stores state without exposing it
    static class TextMemento {
        private final String text;  // ✅ Immutable snapshot
        
        public TextMemento(String text) {
            this.text = text;
        }
        
        // ✅ KEY: Only originator can access state
        String getText() {
            return text;
        }
    }
    
    // ========== ORIGINATOR ==========
    // Object whose state needs to be saved
    static class TextEditor {
        private String text;
        
        public void setText(String text) {
            this.text = text;
        }
        
        public String getText() {
            return text;
        }
        
        // ✅ KEY: Create memento (save state)
        public TextMemento save() {
            return new TextMemento(text);
        }
        
        // ✅ KEY: Restore from memento
        public void restore(TextMemento memento) {
            this.text = memento.getText();
        }
    }
    
    // ========== CARETAKER ==========
    // Manages mementos (history)
    static class History {
        private List<TextMemento> mementos;
        
        public History() {
            this.mementos = new ArrayList<>();
        }
        
        public void save(TextMemento memento) {
            mementos.add(memento);
        }
        
        public TextMemento undo() {
            if (mementos.size() > 1) {
                mementos.remove(mementos.size() - 1);  // Remove current
                return mementos.get(mementos.size() - 1);  // Return previous
            }
            return mementos.isEmpty() ? null : mementos.get(0);
        }
    }
    
    // ========== CLIENT CODE ==========
    public static void main(String[] args) {
        System.out.println("=== Memento Pattern: Text Editor Undo ===");
        
        TextEditor editor = new TextEditor();
        History history = new History();
        
        // Type text and save states
        editor.setText("Hello");
        history.save(editor.save());
        System.out.println("Text: " + editor.getText());
        
        editor.setText("Hello World");
        history.save(editor.save());
        System.out.println("Text: " + editor.getText());
        
        editor.setText("Hello World!");
        history.save(editor.save());
        System.out.println("Text: " + editor.getText());
        
        // ✅ GOOD: Undo (restore previous state)
        System.out.println("\n--- Undo ---");
        TextMemento previous = history.undo();
        if (previous != null) {
            editor.restore(previous);
            System.out.println("Text after undo: " + editor.getText());
        }
        
        // ✅ Benefits:
        // 1. Encapsulation - state stored without exposing it
        // 2. Undo/Redo - can restore previous states
        // 3. History - can maintain history of states
        // 4. State management - clean way to manage state
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Encapsulation: State stored without exposing it
 * 2. Undo/Redo: Can restore previous states
 * 3. History: Can maintain history of states
 * 4. State Management: Clean way to manage state
 * 
 * USE WHEN:
 * - Need undo/redo functionality
 * - Need to save and restore object state
 * - Direct access to state would break encapsulation
 * - Need snapshots of object state
 */

