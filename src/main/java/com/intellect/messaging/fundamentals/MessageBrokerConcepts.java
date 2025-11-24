package com.intellect.messaging.fundamentals;

import java.util.*;

/**
 * MESSAGE BROKER FUNDAMENTALS
 * 
 * Memory Aid: "Post Office" - Messages are sent to a central location (broker)
 * which delivers them to recipients (consumers)
 * 
 * Core Concepts:
 * 1. Producer - Sends messages
 * 2. Broker - Central message handling system
 * 3. Consumer - Receives and processes messages
 * 4. Queue/Topic - Where messages are stored
 * 5. Exchange (RabbitMQ) - Routes messages to queues
 * 
 * Benefits:
 * - Decoupling: Producers and consumers don't know about each other
 * - Scalability: Handle high message volumes
 * - Reliability: Messages are persisted
 * - Asynchronous: Non-blocking communication
 */
public class MessageBrokerConcepts {
    
    /**
     * PRODUCER - Message Sender
     * 
     * Memory Aid: "Mail Sender" - Puts letters in mailbox
     */
    static class Producer {
        private final MessageBroker broker;
        
        public Producer(MessageBroker broker) {
            this.broker = broker;
        }
        
        public void sendMessage(String destination, Message message) {
            // ✅ GOOD: Send message to broker
            broker.send(destination, message);
            
            // Producer doesn't know who will consume the message
            // Producer doesn't wait for consumer to process
        }
    }
    
    /**
     * CONSUMER - Message Receiver
     * 
     * Memory Aid: "Mail Recipient" - Receives letters from mailbox
     */
    static class Consumer {
        private final MessageBroker broker;
        private final String queueName;
        
        public Consumer(MessageBroker broker, String queueName) {
            this.broker = broker;
            this.queueName = queueName;
        }
        
        public void startConsuming() {
            // ✅ GOOD: Subscribe to messages
            broker.subscribe(queueName, this::processMessage);
        }
        
        private void processMessage(Message message) {
            // Process the message
            System.out.println("Processing: " + message.getContent());
        }
    }
    
    /**
     * QUEUE - Point-to-Point Messaging
     * 
     * Memory Aid: "Single Recipient Mailbox" - One message goes to one consumer
     * 
     * Characteristics:
     * - One message consumed by one consumer
     * - Messages are removed after consumption
     * - Used for task distribution
     */
    static class Queue {
        private final String name;
        private final java.util.Queue<Message> messages = new java.util.LinkedList<>();
        
        public Queue(String name) {
            this.name = name;
        }
        
        public void enqueue(Message message) {
            messages.offer(message);
        }
        
        public Message dequeue() {
            return messages.poll();
        }
        
        // ✅ Use Case: Task distribution
        // Multiple workers consume from same queue
        // Each task processed by one worker
    }
    
    /**
     * TOPIC - Pub/Sub Messaging
     * 
     * Memory Aid: "Newspaper Subscription" - One message goes to all subscribers
     * 
     * Characteristics:
     * - One message consumed by multiple consumers
     * - Messages are broadcast to all subscribers
     * - Used for event notifications
     */
    static class Topic {
        private final String name;
        private final List<Consumer> subscribers = new ArrayList<>();
        private final List<Message> messages = new ArrayList<>();
        
        public Topic(String name) {
            this.name = name;
        }
        
        public void subscribe(Consumer consumer) {
            subscribers.add(consumer);
        }
        
        public void publish(Message message) {
            messages.add(message);
            // ✅ Broadcast to all subscribers
            for (Consumer subscriber : subscribers) {
                subscriber.processMessage(message);
            }
        }
        
        // ✅ Use Case: Event notifications
        // Order created event → Inventory service, Payment service, Email service
    }
    
    /**
     * EXCHANGE (RabbitMQ) - Message Router
     * 
     * Memory Aid: "Mail Sorting Center" - Routes messages to correct queues
     * 
     * Types:
     * 1. Direct - Routes based on exact routing key match
     * 2. Topic - Routes based on pattern matching
     * 3. Fanout - Routes to all bound queues
     * 4. Headers - Routes based on message headers
     */
    static class Exchange {
        private final String name;
        private final ExchangeType type;
        private final Map<String, Queue> bindings = new HashMap<>();
        
        public Exchange(String name, ExchangeType type) {
            this.name = name;
            this.type = type;
        }
        
        public void bind(String routingKey, Queue queue) {
            bindings.put(routingKey, queue);
        }
        
        public void route(Message message, String routingKey) {
            switch (type) {
                case DIRECT:
                    // ✅ Route to queue with exact routing key match
                    Queue queue = bindings.get(routingKey);
                    if (queue != null) {
                        queue.enqueue(message);
                    }
                    break;
                case FANOUT:
                    // ✅ Route to all bound queues
                    for (Queue q : bindings.values()) {
                        q.enqueue(message);
                    }
                    break;
                case TOPIC:
                    // ✅ Route based on pattern matching
                    routeByPattern(message, routingKey);
                    break;
            }
        }
        
        private void routeByPattern(Message message, String routingKey) {
            // Pattern matching logic (e.g., "order.*" matches "order.created")
            for (Map.Entry<String, Queue> binding : bindings.entrySet()) {
                if (matchesPattern(binding.getKey(), routingKey)) {
                    binding.getValue().enqueue(message);
                }
            }
        }
        
        private boolean matchesPattern(String pattern, String routingKey) {
            // Simple pattern matching (e.g., "order.*" matches "order.created")
            return routingKey.matches(pattern.replace("*", ".*"));
        }
        
        enum ExchangeType {
            DIRECT, TOPIC, FANOUT, HEADERS
        }
    }
    
    /**
     * MESSAGE BROKER - Central Message Handler
     * 
     * Memory Aid: "Post Office" - Central hub for all messages
     */
    static class MessageBroker {
        private final Map<String, Queue> queues = new HashMap<>();
        private final Map<String, Topic> topics = new HashMap<>();
        private final Map<String, Exchange> exchanges = new HashMap<>();
        
        public void createQueue(String name) {
            queues.put(name, new Queue(name));
        }
        
        public void createTopic(String name) {
            topics.put(name, new Topic(name));
        }
        
        public void createExchange(String name, Exchange.ExchangeType type) {
            exchanges.put(name, new Exchange(name, type));
        }
        
        public void send(String destination, Message message) {
            // ✅ Route message to appropriate destination
            if (queues.containsKey(destination)) {
                queues.get(destination).enqueue(message);
            } else if (topics.containsKey(destination)) {
                topics.get(destination).publish(message);
            }
        }
        
        public void subscribe(String queueName, java.util.function.Consumer<Message> handler) {
            Queue queue = queues.get(queueName);
            if (queue != null) {
                // Poll for messages
                new Thread(() -> {
                    while (true) {
                        Message message = queue.dequeue();
                        if (message != null) {
                            handler.accept(message);
                        }
                        try {
                            Thread.sleep(100);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            break;
                        }
                    }
                }).start();
            }
        }
    }
    
    /**
     * MESSAGE - Data Container
     */
    static class Message {
        private final String id;
        private final String content;
        private final Map<String, String> headers;
        private final long timestamp;
        
        public Message(String id, String content) {
            this.id = id;
            this.content = content;
            this.headers = new HashMap<>();
            this.timestamp = System.currentTimeMillis();
        }
        
        public String getId() { return id; }
        public String getContent() { return content; }
        public Map<String, String> getHeaders() { return headers; }
        public long getTimestamp() { return timestamp; }
        
        public void setHeader(String key, String value) {
            headers.put(key, value);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Message Broker Fundamentals ===\n");
        System.out.println("1. Producer - Sends messages");
        System.out.println("2. Consumer - Receives messages");
        System.out.println("3. Queue - Point-to-point (one consumer)");
        System.out.println("4. Topic - Pub/Sub (multiple consumers)");
        System.out.println("5. Exchange - Routes messages (RabbitMQ)");
        System.out.println("6. Broker - Central message handler");
    }
}

/**
 * KEY CONCEPTS SUMMARY:
 * 
 * PRODUCER:
 * - Sends messages to broker
 * - Doesn't know about consumers
 * - Fire-and-forget or request-reply
 * 
 * CONSUMER:
 * - Receives messages from broker
 * - Processes messages
 * - Can acknowledge receipt
 * 
 * QUEUE:
 * - Point-to-point messaging
 * - One message → one consumer
 * - Used for task distribution
 * 
 * TOPIC:
 * - Pub/Sub messaging
 * - One message → multiple consumers
 * - Used for event notifications
 * 
 * EXCHANGE (RabbitMQ):
 * - Routes messages to queues
 * - Types: Direct, Topic, Fanout, Headers
 * - Flexible routing patterns
 * 
 * WHEN TO USE QUEUE:
 * - Task distribution
 * - Load balancing
 * - One consumer per message
 * 
 * WHEN TO USE TOPIC:
 * - Event notifications
 * - Multiple subscribers
 * - Broadcast messages
 */

