package com.intellect.designpatterns.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * SIMPLE EXAMPLE: Observer Pattern
 * 
 * Story: Newsletter Subscription - Publisher sends updates, subscribers receive them
 */
public class SimpleExample {
    
    // Observer interface
    interface Observer {
        void update(String message);
    }
    
    // Subject (Publisher) interface
    interface Subject {
        void subscribe(Observer observer);
        void unsubscribe(Observer observer);
        void notifyObservers(String message);
    }
    
    // Concrete Subject
    static class NewsPublisher implements Subject {
        private List<Observer> subscribers = new ArrayList<>();
        private String latestNews;
        
        @Override
        public void subscribe(Observer observer) {
            subscribers.add(observer);
            System.out.println("New subscriber added. Total: " + subscribers.size());
        }
        
        @Override
        public void unsubscribe(Observer observer) {
            subscribers.remove(observer);
            System.out.println("Subscriber removed. Total: " + subscribers.size());
        }
        
        @Override
        public void notifyObservers(String message) {
            this.latestNews = message;
            System.out.println("\nPublishing news: " + message);
            for (Observer observer : subscribers) {
                observer.update(message);
            }
        }
        
        public void publishNews(String news) {
            notifyObservers(news);
        }
    }
    
    // Concrete Observers
    static class EmailSubscriber implements Observer {
        private String email;
        
        public EmailSubscriber(String email) {
            this.email = email;
        }
        
        @Override
        public void update(String message) {
            System.out.println("📧 Email to " + email + ": " + message);
        }
    }
    
    static class SMSSubscriber implements Observer {
        private String phoneNumber;
        
        public SMSSubscriber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
        }
        
        @Override
        public void update(String message) {
            System.out.println("📱 SMS to " + phoneNumber + ": " + message);
        }
    }
    
    public static void main(String[] args) {
        // Create publisher
        NewsPublisher publisher = new NewsPublisher();
        
        // Create subscribers
        Observer emailSub1 = new EmailSubscriber("alice@example.com");
        Observer emailSub2 = new EmailSubscriber("bob@example.com");
        Observer smsSub = new SMSSubscriber("+1234567890");
        
        // Subscribe
        publisher.subscribe(emailSub1);
        publisher.subscribe(emailSub2);
        publisher.subscribe(smsSub);
        
        // Publish news - all subscribers notified automatically
        publisher.publishNews("Breaking: Java 21 released!");
        
        System.out.println();
        
        // Unsubscribe one
        publisher.unsubscribe(emailSub2);
        
        // Publish again - only remaining subscribers notified
        publisher.publishNews("Update: Spring Boot 3.2 available!");
    }
}

/**
 * KEY BENEFITS:
 * 
 * 1. Loose Coupling: Subject doesn't know concrete observer types
 * 2. Dynamic Relationships: Observers can subscribe/unsubscribe at runtime
 * 3. Broadcast Communication: One change notifies all observers
 * 4. Open/Closed Principle: Easy to add new observer types
 */

