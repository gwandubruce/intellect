package com.intellect.designpatterns.behavioral.mediator;

import java.util.ArrayList;
import java.util.List;

/**
 * BAD EXAMPLE: Direct Communication Between Objects
 * 
 * Problem: Objects communicate directly, creating tight coupling
 * 
 * Anti-patterns demonstrated:
 * - Direct references between objects
 * - Tight coupling
 * - Hard to add/remove objects
 * - Scattered communication logic
 */
public class BadExample {
    
    // ❌ BAD: Users have direct references to each other
    static class User {
        private String name;
        private List<User> contacts;  // ❌ PROBLEM: Direct references
        
        public User(String name) {
            this.name = name;
            this.contacts = new ArrayList<>();
        }
        
        public void addContact(User user) {
            contacts.add(user);
        }
        
        // ❌ PROBLEM: Direct communication
        public void sendMessage(String message, User recipient) {
            System.out.println(name + " sends to " + recipient.name + ": " + message);
            recipient.receiveMessage(message, this);
        }
        
        // ❌ PROBLEM: Must know all recipients
        public void broadcast(String message) {
            for (User contact : contacts) {
                sendMessage(message, contact);
            }
        }
        
        public void receiveMessage(String message, User sender) {
            System.out.println(name + " receives from " + sender.name + ": " + message);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Bad Example: Direct Communication ===");
        
        // ❌ PROBLEM: Users must know each other
        User alice = new User("Alice");
        User bob = new User("Bob");
        User charlie = new User("Charlie");
        
        // ❌ PROBLEM: Must maintain direct references
        alice.addContact(bob);
        alice.addContact(charlie);
        bob.addContact(alice);
        bob.addContact(charlie);
        charlie.addContact(alice);
        charlie.addContact(bob);
        
        System.out.println("\n--- Chat Messages ---");
        alice.broadcast("Hello everyone!");
        bob.broadcast("Hi Alice!");
        
        // ❌ PROBLEMS:
        // 1. Tight coupling - users know each other
        // 2. Hard to add/remove - must update all references
        // 3. Scattered logic - communication logic in each user
        // 4. Many connections - N users = N*(N-1) connections
        // 5. Hard to maintain - changes require updating many places
    }
}

/**
 * WHY THIS IS BAD:
 * 
 * 1. Tight Coupling: Users know each other directly
 * 2. Hard to Add/Remove: Must update all references
 * 3. Scattered Logic: Communication logic in each user
 * 4. Many Connections: N users = N*(N-1) connections
 * 5. Hard to Maintain: Changes require updating many places
 * 
 * SOLUTION: Use Mediator Pattern for centralized communication!
 */

