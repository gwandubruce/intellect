package com.intellect.messaging.springboot;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * SPRING KAFKA INTEGRATION
 * 
 * Memory Aid: "Spring Wrapper" - Spring simplifies Kafka usage
 * 
 * Key Features:
 * 1. @KafkaListener - Easy consumer setup
 * 2. KafkaTemplate - Easy producer setup
 * 3. Auto-configuration - Minimal configuration
 * 4. Error handling - Built-in error handling
 * 5. Transactions - Transactional support
 */
@Service
public class SpringKafkaExample {
    
    private final KafkaTemplate<String, String> kafkaTemplate;
    
    public SpringKafkaExample(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    
    /**
     * ✅ GOOD: Simple Producer
     */
    public void sendMessage(String topic, String key, String value) {
        // ✅ GOOD: Simple send
        kafkaTemplate.send(topic, key, value);
    }
    
    /**
     * ✅ GOOD: Producer with Callback
     */
    public void sendWithCallback(String topic, String key, String value) {
        // ✅ GOOD: Send with callback
        kafkaTemplate.send(topic, key, value).addCallback(
            result -> {
                if (result != null) {
                    System.out.println("Sent to partition: " + result.getRecordMetadata().partition() +
                        ", offset: " + result.getRecordMetadata().offset());
                }
            },
            failure -> {
                System.err.println("Send failed: " + failure.getMessage());
            }
        );
    }
    
    /**
     * ✅ GOOD: Simple Consumer
     */
    @KafkaListener(topics = "orders", groupId = "order-processors")
    public void consumeOrder(@Payload String message,
                            @Header(KafkaHeaders.RECEIVED_KEY) String key,
                            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
                            @Header(KafkaHeaders.OFFSET) long offset) {
        // ✅ GOOD: Automatic deserialization
        System.out.println("Received: " + message + " from partition: " + partition);
        // Process message
    }
    
    /**
     * ✅ GOOD: Consumer with Manual Acknowledgment
     */
    @KafkaListener(topics = "orders", groupId = "order-processors")
    public void consumeWithAck(@Payload String message, Acknowledgment ack) {
        try {
            processMessage(message);
            // ✅ GOOD: Acknowledge after processing
            ack.acknowledge();
        } catch (Exception e) {
            // Handle error, don't acknowledge
            System.err.println("Processing failed: " + e.getMessage());
        }
    }
    
    /**
     * ✅ GOOD: Batch Consumer
     */
    @KafkaListener(topics = "orders", groupId = "order-processors", containerFactory = "batchKafkaListenerContainerFactory")
    public void consumeBatch(@Payload List<String> messages,
                            @Header(KafkaHeaders.RECEIVED_PARTITION) List<Integer> partitions,
                            @Header(KafkaHeaders.OFFSET) List<Long> offsets) {
        // ✅ GOOD: Process batch of messages
        for (int i = 0; i < messages.size(); i++) {
            System.out.println("Processing: " + messages.get(i) + 
                " from partition: " + partitions.get(i));
        }
    }
    
    /**
     * ✅ GOOD: Consumer with Error Handler
     */
    @KafkaListener(topics = "orders", 
                   groupId = "order-processors",
                   errorHandler = "kafkaErrorHandler")
    public void consumeWithErrorHandler(@Payload String message) {
        processMessage(message);
    }
    
    /**
     * ✅ GOOD: Multiple Topics
     */
    @KafkaListener(topics = {"orders", "payments", "shipments"}, groupId = "multi-topic-consumer")
    public void consumeMultipleTopics(@Payload String message,
                                     @Header(KafkaHeaders.RECEIVED_TOPIC) String topic) {
        // ✅ GOOD: Handle multiple topics
        switch (topic) {
            case "orders":
                processOrder(message);
                break;
            case "payments":
                processPayment(message);
                break;
            case "shipments":
                processShipment(message);
                break;
        }
    }
    
    /**
     * ✅ GOOD: Consumer with Filter
     */
    @KafkaListener(topics = "orders", groupId = "order-processors",
                   filter = "messageFilter")
    public void consumeWithFilter(@Payload String message) {
        // ✅ Only processes messages that pass filter
        processMessage(message);
    }
    
    /**
     * ✅ GOOD: Transactional Producer
     */
    @org.springframework.transaction.annotation.Transactional
    public void sendTransactionally(String topic, String key, String value) {
        // ✅ GOOD: Transactional send
        kafkaTemplate.send(topic, key, value);
        // If transaction rolls back, message is not sent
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
 * SPRING KAFKA CONFIGURATION
 * 
 * @Configuration
 * @EnableKafka
 * public class KafkaConfig {
 *     
 *     @Bean
 *     public ProducerFactory<String, String> producerFactory() {
 *         Map<String, Object> config = new HashMap<>();
 *         config.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
 *         config.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
 *         config.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
 *         config.put(ProducerConfig.ENABLE_IDEMPOTENCE_CONFIG, true);
 *         return new DefaultKafkaProducerFactory<>(config);
 *     }
 *     
 *     @Bean
 *     public KafkaTemplate<String, String> kafkaTemplate() {
 *         return new KafkaTemplate<>(producerFactory());
 *     }
 *     
 *     @Bean
 *     public ConsumerFactory<String, String> consumerFactory() {
 *         Map<String, Object> config = new HashMap<>();
 *         config.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
 *         config.put(ConsumerConfig.GROUP_ID_CONFIG, "order-processors");
 *         config.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
 *         config.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
 *         config.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, false);
 *         return new DefaultKafkaConsumerFactory<>(config);
 *     }
 *     
 *     @Bean
 *     public ConcurrentKafkaListenerContainerFactory<String, String> kafkaListenerContainerFactory() {
 *         ConcurrentKafkaListenerContainerFactory<String, String> factory = 
 *             new ConcurrentKafkaListenerContainerFactory<>();
 *         factory.setConsumerFactory(consumerFactory());
 *         factory.getContainerProperties().setAckMode(ContainerProperties.AckMode.MANUAL);
 *         return factory;
 *     }
 *     
 *     @Bean
 *     public ConcurrentKafkaListenerContainerFactory<String, String> batchKafkaListenerContainerFactory() {
 *         ConcurrentKafkaListenerContainerFactory<String, String> factory = 
 *             new ConcurrentKafkaListenerContainerFactory<>();
 *         factory.setConsumerFactory(consumerFactory());
 *         factory.setBatchListener(true);  // Enable batch processing
 *         return factory;
 *     }
 *     
 *     @Bean
 *     public KafkaListenerErrorHandler kafkaErrorHandler() {
 *         return (message, exception) -> {
 *             System.err.println("Error processing: " + message);
 *             return null;
 *         };
 *     }
 *     
 *     @Bean
 *     public RecordFilterStrategy<String, String> messageFilter() {
 *         return record -> {
 *             // Filter logic
 *             return record.value().startsWith("ERROR");
 *         };
 *     }
 * }
 * 
 * APPLICATION.PROPERTIES:
 * 
 * spring.kafka.bootstrap-servers=localhost:9092
 * spring.kafka.producer.key-serializer=org.apache.kafka.common.serialization.StringSerializer
 * spring.kafka.producer.value-serializer=org.apache.kafka.common.serialization.StringSerializer
 * spring.kafka.consumer.group-id=order-processors
 * spring.kafka.consumer.key-deserializer=org.apache.kafka.common.serialization.StringDeserializer
 * spring.kafka.consumer.value-deserializer=org.apache.kafka.common.serialization.StringDeserializer
 * spring.kafka.consumer.enable-auto-commit=false
 * 
 * KEY ANNOTATIONS:
 * 
 * @EnableKafka - Enable Kafka support
 * @KafkaListener - Mark method as Kafka consumer
 * @Payload - Message payload
 * @Header - Message headers
 * 
 * BEST PRACTICES:
 * 1. Use manual acknowledgment for critical processing
 * 2. Handle errors properly
 * 3. Use batch processing for high throughput
 * 4. Configure appropriate concurrency
 * 5. Monitor consumer lag
 */

