package com.intellect.messaging.springboot;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

/**
 * SPRING RABBITMQ INTEGRATION
 * 
 * Memory Aid: "Spring Wrapper" - Spring simplifies RabbitMQ usage
 * 
 * Key Features:
 * 1. @RabbitListener - Easy consumer setup
 * 2. RabbitTemplate - Easy producer setup
 * 3. Auto-configuration - Minimal configuration
 * 4. Declarables - Declare exchanges/queues
 * 5. Error handling - Built-in error handling
 */
@Service
public class SpringRabbitMQExample {
    
    private final RabbitTemplate rabbitTemplate;
    
    public SpringRabbitMQExample(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }
    
    /**
     * ✅ GOOD: Simple Producer
     */
    public void sendMessage(String exchange, String routingKey, String message) {
        // ✅ GOOD: Simple send
        rabbitTemplate.convertAndSend(exchange, routingKey, message);
    }
    
    /**
     * ✅ GOOD: Producer with Message Properties
     */
    public void sendWithProperties(String exchange, String routingKey, String message) {
        // ✅ GOOD: Send with properties
        rabbitTemplate.convertAndSend(exchange, routingKey, message, messagePostProcessor -> {
            messagePostProcessor.getMessageProperties().setDeliveryMode(MessageDeliveryMode.PERSISTENT);
            messagePostProcessor.getMessageProperties().setPriority(5);
            messagePostProcessor.getMessageProperties().setExpiration("60000");  // TTL
            return messagePostProcessor;
        });
    }
    
    /**
     * ✅ GOOD: Simple Consumer
     */
    @RabbitListener(queues = "order-queue")
    public void consumeOrder(@Payload String message) {
        // ✅ GOOD: Automatic deserialization
        System.out.println("Received: " + message);
        // Process message
    }
    
    /**
     * ✅ GOOD: Consumer with Manual Acknowledgment
     */
    @RabbitListener(queues = "order-queue", ackMode = "MANUAL")
    public void consumeWithAck(@Payload String message, 
                               @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag,
                               Channel channel) {
        try {
            processMessage(message);
            // ✅ GOOD: Acknowledge after processing
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {
            // ✅ Reject and requeue on error
            try {
                channel.basicNack(deliveryTag, false, true);
            } catch (java.io.IOException ioException) {
                ioException.printStackTrace();
            }
        }
    }
    
    /**
     * ✅ GOOD: Consumer with Error Handler
     */
    @RabbitListener(queues = "order-queue", errorHandler = "rabbitErrorHandler")
    public void consumeWithErrorHandler(@Payload String message) {
        processMessage(message);
    }
    
    /**
     * ✅ GOOD: Multiple Queues
     */
    @RabbitListener(queues = {"order-queue", "payment-queue", "shipment-queue"})
    public void consumeMultipleQueues(@Payload String message,
                                     @Header(AmqpHeaders.CONSUMER_QUEUE) String queue) {
        // ✅ GOOD: Handle multiple queues
        switch (queue) {
            case "order-queue":
                processOrder(message);
                break;
            case "payment-queue":
                processPayment(message);
                break;
            case "shipment-queue":
                processShipment(message);
                break;
        }
    }
    
    /**
     * ✅ GOOD: Consumer with Prefetch
     */
    @RabbitListener(queues = "order-queue", containerFactory = "prefetchContainerFactory")
    public void consumeWithPrefetch(@Payload String message) {
        // ✅ Consumer with custom prefetch
        processMessage(message);
    }
    
    private void processMessage(String message) {
        // Process message
    }
    
    private void processOrder(String message) {
        // Process order
    }
    
    private void processPayment(String message) {
        // Process payment
    }
    
    private void processShipment(String message) {
        // Process shipment
    }
}

/**
 * SPRING RABBITMQ CONFIGURATION
 * 
 * @Configuration
 * @EnableRabbit
 * public class RabbitMQConfig {
 *     
 *     // ✅ Declare Exchange
 *     @Bean
 *     public DirectExchange orderExchange() {
 *         return new DirectExchange("order-exchange", true, false);
 *     }
 *     
 *     // ✅ Declare Queue
 *     @Bean
 *     public Queue orderQueue() {
 *         Map<String, Object> arguments = new HashMap<>();
 *         arguments.put("x-dead-letter-exchange", "dlx");
 *         arguments.put("x-dead-letter-routing-key", "failed");
 *         return QueueBuilder.durable("order-queue").withArguments(arguments).build();
 *     }
 *     
 *     // ✅ Declare Binding
 *     @Bean
 *     public Binding orderBinding() {
 *         return BindingBuilder.bind(orderQueue())
 *             .to(orderExchange())
 *             .with("order.created");
 *     }
 *     
 *     // ✅ Declare Dead Letter Exchange
 *     @Bean
 *     public DirectExchange dlx() {
 *         return new DirectExchange("dlx", true, false);
 *     }
 *     
 *     // ✅ Declare Dead Letter Queue
 *     @Bean
 *     public Queue dlq() {
 *         return QueueBuilder.durable("dlq").build();
 *     }
 *     
 *     // ✅ Bind DLQ to DLX
 *     @Bean
 *     public Binding dlqBinding() {
 *         return BindingBuilder.bind(dlq())
 *             .to(dlx())
 *             .with("failed");
 *     }
 *     
 *     // ✅ Consumer Factory with Prefetch
 *     @Bean
 *     public SimpleRabbitListenerContainerFactory prefetchContainerFactory(
 *             ConnectionFactory connectionFactory) {
 *         SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
 *         factory.setConnectionFactory(connectionFactory);
 *         factory.setPrefetchCount(10);  // Prefetch 10 messages
 *         factory.setAcknowledgeMode(AcknowledgeMode.MANUAL);
 *         return factory;
 *     }
 *     
 *     // ✅ Error Handler
 *     @Bean
 *     public RabbitListenerErrorHandler rabbitErrorHandler() {
 *         return (message, exception) -> {
 *             System.err.println("Error processing: " + message);
 *             return null;
 *         };
 *     }
 * }
 * 
 * APPLICATION.PROPERTIES:
 * 
 * spring.rabbitmq.host=localhost
 * spring.rabbitmq.port=5672
 * spring.rabbitmq.username=guest
 * spring.rabbitmq.password=guest
 * spring.rabbitmq.listener.simple.acknowledge-mode=manual
 * spring.rabbitmq.listener.simple.prefetch=10
 * 
 * KEY ANNOTATIONS:
 * 
 * @EnableRabbit - Enable RabbitMQ support
 * @RabbitListener - Mark method as RabbitMQ consumer
 * @Payload - Message payload
 * @Header - Message headers
 * 
 * BEST PRACTICES:
 * 1. Use manual acknowledgment for critical processing
 * 2. Configure DLX for error handling
 * 3. Set appropriate prefetch
 * 4. Handle errors properly
 * 5. Use durable queues and exchanges
 */

