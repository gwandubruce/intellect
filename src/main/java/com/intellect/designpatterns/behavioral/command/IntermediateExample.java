package com.intellect.designpatterns.behavioral.command;

import java.util.*;

/**
 * INTERMEDIATE EXAMPLE: Command Pattern with Undo/Redo
 * 
 * Real-world scenario: Text Editor with Command History
 * - Commands with undo/redo capability
 * - Command history management
 * - Macro commands (composite commands)
 * - Transaction-like operations
 * 
 * This demonstrates command pattern in a production scenario
 */
public class IntermediateExample {
    
    // Command interface
    interface Command {
        void execute();
        void undo();
        String getDescription();
    }
    
    // Receiver
    static class TextEditor {
        private StringBuilder text = new StringBuilder();
        
        public void insert(int position, String text) {
            this.text.insert(position, text);
        }
        
        public void delete(int start, int end) {
            this.text.delete(start, end);
        }
        
        public String getText() {
            return text.toString();
        }
        
        public int length() {
            return text.length();
        }
    }
    
    // Concrete commands
    static class InsertCommand implements Command {
        private final TextEditor editor;
        private final int position;
        private final String text;
        private boolean executed = false;
        
        public InsertCommand(TextEditor editor, int position, String text) {
            this.editor = editor;
            this.position = position;
            this.text = text;
        }
        
        @Override
        public void execute() {
            editor.insert(position, text);
            executed = true;
        }
        
        @Override
        public void undo() {
            if (executed) {
                editor.delete(position, position + text.length());
                executed = false;
            }
        }
        
        @Override
        public String getDescription() {
            return "Insert: " + text;
        }
    }
    
    static class DeleteCommand implements Command {
        private final TextEditor editor;
        private final int start;
        private final int end;
        private String deletedText;
        private boolean executed = false;
        
        public DeleteCommand(TextEditor editor, int start, int end) {
            this.editor = editor;
            this.start = start;
            this.end = end;
        }
        
        @Override
        public void execute() {
            deletedText = editor.getText().substring(start, end);
            editor.delete(start, end);
            executed = true;
        }
        
        @Override
        public void undo() {
            if (executed) {
                editor.insert(start, deletedText);
                executed = false;
            }
        }
        
        @Override
        public String getDescription() {
            return "Delete: " + deletedText;
        }
    }
    
    // ✅ Macro command (composite command)
    static class MacroCommand implements Command {
        private final List<Command> commands = new ArrayList<>();
        
        public void addCommand(Command command) {
            commands.add(command);
        }
        
        @Override
        public void execute() {
            for (Command command : commands) {
                command.execute();
            }
        }
        
        @Override
        public void undo() {
            // Undo in reverse order
            for (int i = commands.size() - 1; i >= 0; i--) {
                commands.get(i).undo();
            }
        }
        
        @Override
        public String getDescription() {
            return "Macro: " + commands.size() + " commands";
        }
    }
    
    // Invoker with history
    static class CommandManager {
        private final Stack<Command> history = new Stack<>();
        private final Stack<Command> redoStack = new Stack<>();
        
        public void executeCommand(Command command) {
            command.execute();
            history.push(command);
            redoStack.clear();  // Clear redo stack when new command executed
            System.out.println("Executed: " + command.getDescription());
        }
        
        public void undo() {
            if (!history.isEmpty()) {
                Command command = history.pop();
                command.undo();
                redoStack.push(command);
                System.out.println("Undone: " + command.getDescription());
            }
        }
        
        public void redo() {
            if (!redoStack.isEmpty()) {
                Command command = redoStack.pop();
                command.execute();
                history.push(command);
                System.out.println("Redone: " + command.getDescription());
            }
        }
        
        public void showHistory() {
            System.out.println("History: " + history.size() + " commands");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Command: Text Editor ===");
        
        TextEditor editor = new TextEditor();
        CommandManager manager = new CommandManager();
        
        // Execute commands
        manager.executeCommand(new InsertCommand(editor, 0, "Hello"));
        manager.executeCommand(new InsertCommand(editor, 5, " World"));
        System.out.println("Text: " + editor.getText());
        
        // Undo
        manager.undo();
        System.out.println("After undo: " + editor.getText());
        
        // Redo
        manager.redo();
        System.out.println("After redo: " + editor.getText());
        
        // ✅ Macro command
        MacroCommand macro = new MacroCommand();
        macro.addCommand(new InsertCommand(editor, editor.length(), "!"));
        macro.addCommand(new InsertCommand(editor, editor.length(), " How"));
        macro.addCommand(new InsertCommand(editor, editor.length(), " are you?"));
        manager.executeCommand(macro);
        System.out.println("After macro: " + editor.getText());
        
        // ✅ Benefits:
        // 1. Undo/Redo support
        // 2. Command history
        // 3. Macro commands
        // 4. Decoupled invoker and receiver
    }
}

