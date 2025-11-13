package com.intellect.designpatterns.behavioral.memento;

/**
 * BAD EXAMPLE: Exposing Internal State
 * 
 * Problem: Exposing internal state breaks encapsulation
 * 
 * Anti-patterns demonstrated:
 * - Exposing internal state
 * - Breaking encapsulation
 * - No state protection
 * - Can't maintain history properly
 */
public class BadExample {
    
    // ❌ BAD: Exposing internal state
    static class TextEditor {
        public String text;  // ❌ PROBLEM: Public, can be modified directly
        
        public void setText(String text) {
            this.text = text;
        }
        
        public String getText() {
            return text;
        }
    }
    
    // ❌ BAD: History stores state directly
    static class History {
        private String[] states;  // ❌ PROBLEM: Storing state directly
        private int currentIndex;
        
        public History() {
            this.states = new String[100];
            this.currentIndex = -1;
        }
        
        public void save(String text) {
            currentIndex++;
            states[currentIndex] = text;  // ❌ PROBLEM: Direct state storage
        }
        
        public String undo() {
            if (currentIndex > 0) {
                currentIndex--;
                return states[currentIndex];
            }
            return null;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Bad Example: Exposing State ===");
        
        TextEditor editor = new TextEditor();
        History history = new History();
        
        editor.setText("Hello");
        history.save(editor.text);  // ❌ PROBLEM: Direct access to state
        System.out.println("Text: " + editor.getText());
        
        editor.setText("Hello World");
        history.save(editor.text);
        System.out.println("Text: " + editor.getText());
        
        // ❌ PROBLEM: Can modify state directly, breaking history
        editor.text = "Hacked!";  // ❌ Shouldn't be allowed!
        System.out.println("Text after direct modification: " + editor.getText());
        
        // ❌ PROBLEMS:
        // 1. Exposes state - can be modified directly
        // 2. Breaks encapsulation - no protection
        // 3. No state protection - can't ensure consistency
        // 4. History can be inconsistent - state can be modified outside
    }
}

/**
 * WHY THIS IS BAD:
 * 
 * 1. Exposes State: Internal state can be accessed and modified directly
 * 2. Breaks Encapsulation: No protection for state
 * 3. No State Protection: Can't ensure state consistency
 * 4. History Inconsistency: State can be modified outside history
 * 5. Violates Encapsulation: Should hide implementation details
 * 
 * SOLUTION: Use Memento Pattern to protect state!
 */

