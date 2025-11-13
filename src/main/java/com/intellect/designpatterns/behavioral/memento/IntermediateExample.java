package com.intellect.designpatterns.behavioral.memento;

import java.util.*;

/**
 * INTERMEDIATE EXAMPLE: Memento with Caretaker and History Management
 * 
 * Real-world scenario: Game state management
 * - Save and restore game states
 * - Undo/redo functionality
 * - State history with limits
 * - Selective state restoration
 * 
 * This demonstrates memento in a production scenario
 */
public class IntermediateExample {
    
    // Originator - Game state
    static class GameState {
        private int level;
        private int score;
        private int lives;
        private String playerName;
        
        public GameState(String playerName) {
            this.playerName = playerName;
            this.level = 1;
            this.score = 0;
            this.lives = 3;
        }
        
        public void play() {
            level++;
            score += 100;
            System.out.println("Playing... Level: " + level + ", Score: " + score);
        }
        
        public void loseLife() {
            lives--;
            System.out.println("Life lost! Lives remaining: " + lives);
        }
        
        // ✅ Create memento
        public GameMemento save() {
            return new GameMemento(level, score, lives, playerName);
        }
        
        // ✅ Restore from memento
        public void restore(GameMemento memento) {
            this.level = memento.getLevel();
            this.score = memento.getScore();
            this.lives = memento.getLives();
            this.playerName = memento.getPlayerName();
            System.out.println("State restored: Level " + level + ", Score " + score + ", Lives " + lives);
        }
        
        public void display() {
            System.out.println("Player: " + playerName + ", Level: " + level + ", Score: " + score + ", Lives: " + lives);
        }
    }
    
    // ✅ Memento - immutable snapshot
    static class GameMemento {
        private final int level;
        private final int score;
        private final int lives;
        private final String playerName;
        private final long timestamp;
        
        GameMemento(int level, int score, int lives, String playerName) {
            this.level = level;
            this.score = score;
            this.lives = lives;
            this.playerName = playerName;
            this.timestamp = System.currentTimeMillis();
        }
        
        // Package-private - only originator can access
        int getLevel() { return level; }
        int getScore() { return score; }
        int getLives() { return lives; }
        String getPlayerName() { return playerName; }
        long getTimestamp() { return timestamp; }
    }
    
    // ✅ Caretaker - manages mementos
    static class GameHistory {
        private final Stack<GameMemento> history = new Stack<>();
        private final Stack<GameMemento> redoStack = new Stack<>();
        private final int maxHistorySize;
        
        public GameHistory(int maxHistorySize) {
            this.maxHistorySize = maxHistorySize;
        }
        
        public void save(GameMemento memento) {
            history.push(memento);
            redoStack.clear();  // Clear redo stack on new save
            
            // Limit history size
            if (history.size() > maxHistorySize) {
                history.remove(0);
            }
        }
        
        public GameMemento undo() {
            if (history.size() > 1) {
                GameMemento current = history.pop();
                redoStack.push(current);
                return history.peek();
            }
            return history.isEmpty() ? null : history.peek();
        }
        
        public GameMemento redo() {
            if (!redoStack.isEmpty()) {
                GameMemento memento = redoStack.pop();
                history.push(memento);
                return memento;
            }
            return null;
        }
        
        public boolean canUndo() {
            return history.size() > 1;
        }
        
        public boolean canRedo() {
            return !redoStack.isEmpty();
        }
        
        public List<GameMemento> getHistory() {
            return new ArrayList<>(history);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Memento: Game State Management ===");
        
        GameState game = new GameState("Player1");
        GameHistory history = new GameHistory(10);
        
        // Save initial state
        history.save(game.save());
        game.display();
        
        // Play and save states
        game.play();
        history.save(game.save());
        
        game.play();
        history.save(game.save());
        
        game.loseLife();
        history.save(game.save());
        
        // ✅ Undo
        System.out.println("\n--- Undo ---");
        GameMemento previousState = history.undo();
        if (previousState != null) {
            game.restore(previousState);
        }
        
        // ✅ Redo
        System.out.println("\n--- Redo ---");
        GameMemento nextState = history.redo();
        if (nextState != null) {
            game.restore(nextState);
        }
        
        // ✅ Benefits:
        // 1. State preservation - save snapshots
        // 2. Undo/Redo - navigate history
        // 3. History management - limit size
        // 4. Encapsulation - memento hides state
    }
}

