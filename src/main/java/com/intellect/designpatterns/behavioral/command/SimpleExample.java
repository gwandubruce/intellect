package com.intellect.designpatterns.behavioral.command;

import java.util.Stack;

/**
 * SIMPLE EXAMPLE: Command Pattern
 * 
 * Story: Restaurant order slip - request encapsulated as object
 * 
 * Encapsulates requests, supports undo/redo, queuing
 */
public class SimpleExample {
    
    // Command interface
    interface Command {
        void execute();
        void undo();
    }
    
    // Receiver - knows how to perform actions
    static class Light {
        private boolean isOn = false;
        
        public void turnOn() {
            isOn = true;
            System.out.println("Light is ON");
        }
        
        public void turnOff() {
            isOn = false;
            System.out.println("Light is OFF");
        }
        
        public boolean isOn() {
            return isOn;
        }
    }
    
    // Concrete command 1: Turn On
    static class TurnOnCommand implements Command {
        private Light light;
        
        public TurnOnCommand(Light light) {
            this.light = light;
        }
        
        @Override
        public void execute() {
            light.turnOn();
        }
        
        @Override
        public void undo() {
            light.turnOff();
        }
    }
    
    // Concrete command 2: Turn Off
    static class TurnOffCommand implements Command {
        private Light light;
        
        public TurnOffCommand(Light light) {
            this.light = light;
        }
        
        @Override
        public void execute() {
            light.turnOff();
        }
        
        @Override
        public void undo() {
            light.turnOn();
        }
    }
    
    // Invoker - invokes commands
    static class RemoteControl {
        private Stack<Command> history = new Stack<>();
        
        public void executeCommand(Command command) {
            command.execute();
            history.push(command);
        }
        
        public void undo() {
            if (!history.isEmpty()) {
                Command lastCommand = history.pop();
                lastCommand.undo();
            }
        }
    }
    
    public static void main(String[] args) {
        Light light = new Light();
        RemoteControl remote = new RemoteControl();
        
        // Execute commands
        remote.executeCommand(new TurnOnCommand(light));
        remote.executeCommand(new TurnOffCommand(light));
        
        // Undo last command
        System.out.println("\nUndoing last command:");
        remote.undo();
        
        // Undo again
        System.out.println("\nUndoing again:");
        remote.undo();
        
        System.out.println("\n✅ Command Benefits:");
        System.out.println("1. Encapsulates requests as objects");
        System.out.println("2. Supports undo/redo operations");
        System.out.println("3. Can queue commands");
        System.out.println("4. Decouples invoker and receiver");
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Command encapsulates request
 * 2. Invoker doesn't know receiver
 * 3. Supports undo/redo
 * 4. Can queue and log commands
 */

