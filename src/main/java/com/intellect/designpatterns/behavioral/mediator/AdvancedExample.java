package com.intellect.designpatterns.behavioral.mediator;

import java.util.*;
import java.util.concurrent.*;

/**
 * ADVANCED EXAMPLE: Mediator with Async Communication and Event Bus
 * 
 * Advanced scenario: Microservices communication
 * - Multiple services communicate through mediator
 * - Async message passing
 * - Event bus pattern
 * - Service discovery and routing
 * 
 * This demonstrates advanced mediator patterns
 */
public class AdvancedExample {
    
    // Service interface
    interface Service {
        void send(String target, String message, Object data);
        void receive(String from, String message, Object data);
        String getName();
    }
    
    // ✅ Advanced mediator with event bus
    static class ServiceMediator {
        private Map<String, Service> services = new ConcurrentHashMap<>();
        private BlockingQueue<Message> messageQueue = new LinkedBlockingQueue<>();
        private ExecutorService executor = Executors.newFixedThreadPool(5);
        
        public ServiceMediator() {
            startMessageProcessor();
        }
        
        public void register(Service service) {
            services.put(service.getName(), service);
            System.out.println("Service registered: " + service.getName());
        }
        
        public void send(String from, String to, String message, Object data) {
            messageQueue.offer(new Message(from, to, message, data));
        }
        
        private void startMessageProcessor() {
            executor.submit(() -> {
                while (true) {
                    try {
                        Message msg = messageQueue.take();
                        Service target = services.get(msg.to);
                        if (target != null) {
                            target.receive(msg.from, msg.message, msg.data);
                        } else {
                            System.err.println("Service not found: " + msg.to);
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            });
        }
        
        public void shutdown() {
            executor.shutdown();
        }
        
        static class Message {
            String from, to, message;
            Object data;
            
            Message(String from, String to, String message, Object data) {
                this.from = from;
                this.to = to;
                this.message = message;
                this.data = data;
            }
        }
    }
    
    // Concrete services
    static class OrderService implements Service {
        private ServiceMediator mediator;
        
        public OrderService(ServiceMediator mediator) {
            this.mediator = mediator;
            mediator.register(this);
        }
        
        @Override
        public void send(String target, String message, Object data) {
            mediator.send(getName(), target, message, data);
        }
        
        @Override
        public void receive(String from, String message, Object data) {
            System.out.println(getName() + " received from " + from + ": " + message);
            if ("paymentProcessed".equals(message)) {
                System.out.println(getName() + ": Order confirmed");
            }
        }
        
        @Override
        public String getName() {
            return "OrderService";
        }
        
        public void createOrder(String orderId) {
            System.out.println(getName() + ": Creating order " + orderId);
            send("PaymentService", "processPayment", orderId);
        }
    }
    
    static class PaymentService implements Service {
        private ServiceMediator mediator;
        
        public PaymentService(ServiceMediator mediator) {
            this.mediator = mediator;
            mediator.register(this);
        }
        
        @Override
        public void send(String target, String message, Object data) {
            mediator.send(getName(), target, message, data);
        }
        
        @Override
        public void receive(String from, String message, Object data) {
            System.out.println(getName() + " received from " + from + ": " + message);
            if ("processPayment".equals(message)) {
                System.out.println(getName() + ": Processing payment for " + data);
                send("OrderService", "paymentProcessed", data);
            }
        }
        
        @Override
        public String getName() {
            return "PaymentService";
        }
    }
    
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Advanced Mediator: Microservices Communication ===");
        
        ServiceMediator mediator = new ServiceMediator();
        
        OrderService orderService = new OrderService(mediator);
        PaymentService paymentService = new PaymentService(mediator);
        
        // ✅ Services communicate through mediator
        orderService.createOrder("ORD-001");
        
        Thread.sleep(500);
        mediator.shutdown();
        
        // ✅ Benefits:
        // 1. Decoupled services - don't know each other
        // 2. Async communication - non-blocking
        // 3. Centralized routing - mediator routes messages
        // 4. Easy to add new services
    }
}

