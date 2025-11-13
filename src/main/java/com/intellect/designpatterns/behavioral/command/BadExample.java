package com.intellect.designpatterns.behavioral.command;

/**
 * BAD EXAMPLE: Not Using Command Pattern
 * 
 * Problem: Direct method calls, no undo/redo support
 */
public class BadExample {
    
    // ❌ BAD: Direct method calls, no command objects
    static class RemoteControl {
        private Light light;
        
        public RemoteControl(Light light) {
            this.light = light;
        }
        
        public void turnOn() {
            light.turnOn();  // Direct call
        }
        
        public void turnOff() {
            light.turnOff();  // Direct call
        }
        
        // ❌ PROBLEM: Can't undo!
        // ❌ PROBLEM: Can't queue commands!
        // ❌ PROBLEM: Can't log commands!
    }
    
    static class Light {
        public void turnOn() { }
        public void turnOff() { }
    }
    
    public static void main(String[] args) {
        System.out.println("❌ Problems without Command:");
        System.out.println("1. No undo/redo support");
        System.out.println("2. Can't queue commands");
        System.out.println("3. Can't log commands");
        System.out.println("4. Tight coupling between invoker and receiver");
    }
}

/**
 * SOLUTION:
 * Use Command pattern - encapsulate requests as objects
 * Supports undo, queuing, logging
 */

