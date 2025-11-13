package com.intellect.designpatterns.behavioral.mediator;

import java.util.ArrayList;
import java.util.List;

/**
 * SIMPLE EXAMPLE: Mediator Pattern
 * 
 * Story: Chat Room - Users communicate through chat room (mediator)
 * Instead of users talking directly, they talk through mediator
 * Mediator coordinates communication and reduces coupling
 * 
 * This demonstrates centralized communication
 */
public class SimpleExample {
    
    // ========== MEDIATOR INTERFACE ==========
    interface ChatMediator {
        void sendMessage(String message, User user);
        void addUser(User user);
    }
    
    // ========== COLLEAGUE INTERFACE ==========
    abstract static class User {
        protected ChatMediator mediator;
        protected String name;
        
        public User(ChatMediator mediator, String name) {
            this.mediator = mediator;
            this.name = name;
        }
        
        public abstract void send(String message);
        public abstract void receive(String message);
    }
    
    // ========== CONCRETE MEDIATOR ==========
    static class ChatRoom implements ChatMediator {
        private List<User> users;
        
        public ChatRoom() {
            this.users = new ArrayList<>();
        }
        
        @Override
        public void addUser(User user) {
            users.add(user);
        }
        
        @Override
        public void sendMessage(String message, User sender) {
            // ✅ KEY: Mediator coordinates communication
            // Broadcasts message to all users except sender
            for (User user : users) {
                if (user != sender) {
                    user.receive(message);
                }
            }
        }
    }
    
    // ========== CONCRETE COLLEAGUES ==========
    static class ChatUser extends User {
        public ChatUser(ChatMediator mediator, String name) {
            super(mediator, name);
        }
        
        @Override
        public void send(String message) {
            System.out.println(name + " sends: " + message);
            // ✅ KEY: Send through mediator, not directly
            mediator.sendMessage(message, this);
        }
        
        @Override
        public void receive(String message) {
            System.out.println(name + " receives: " + message);
        }
    }
    
    // ========== CLIENT CODE ==========
    public static void main(String[] args) {
        System.out.println("=== Mediator Pattern: Chat Room ===");
        
        // ✅ GOOD: Create mediator
        ChatMediator chatRoom = new ChatRoom();
        
        // Create users
        User alice = new ChatUser(chatRoom, "Alice");
        User bob = new ChatUser(chatRoom, "Bob");
        User charlie = new ChatUser(chatRoom, "Charlie");
        
        // Add users to mediator
        chatRoom.addUser(alice);
        chatRoom.addUser(bob);
        chatRoom.addUser(charlie);
        
        // ✅ GOOD: Users communicate through mediator
        System.out.println("\n--- Chat Messages ---");
        alice.send("Hello everyone!");
        bob.send("Hi Alice!");
        charlie.send("Hey guys!");
        
        // ✅ Benefits:
        // 1. Reduced coupling - users don't know each other
        // 2. Centralized communication - all through mediator
        // 3. Easy to add/remove users
        // 4. Single point of control
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Reduced Coupling: Objects don't know each other
 * 2. Centralized Communication: All through mediator
 * 3. Easy to Add/Remove: Add new users easily
 * 4. Single Point of Control: Mediator controls communication
 * 
 * USE WHEN:
 * - Objects have complex communication
 * - Want to reduce coupling
 * - Want centralized communication
 * - Communication logic is scattered
 */

