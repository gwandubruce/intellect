package com.intellect.messaging.springboot;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.*;
import org.springframework.kafka.listener.ContainerProperties;

import java.util.HashMap;
import java.util.Map;

/**
 * MESSAGE BROKER CONFIGURATION
 * 
 * Complete configuration examples for Kafka and RabbitMQ in Spring Boot
 */
@Configuration
@EnableKafka
@org.springframework.amqp.rabbit.annotation.EnableRabbit
public class MessageBrokerConfiguration {
    
    /**
     * ============================================
     * KAFKA CONFIGURATION
     * ============================================
     */
    
    /**
     * ✅ GOOD: Kafka Producer Configuration
     */
    @Bean
    public ProducerFactory<String, String> kafkaProducerFactory() {
        Map<String, Object> config = new HashMap<>();
        config.put(org.apache.kafka.clients.producer.ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        config.put(org.apache.kafka.clients.producer.ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, 
            org.apache.kafka.common.serialization.StringSerializer.class);
        config.put(org.apache.kafka.clients.producer.ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, 
            org.apache.kafka.common.serialization.StringSerializer.class);
        config.put(org.apache.kafka.clients.producer.ProducerConfig.ENABLE_IDEMPOTENCE_CONFIG, true);
        config.put(org.apache.kafka.clients.producer.ProducerConfig.ACKS_CONFIG, "all");
        config.put(org.apache.kafka.clients.producer.ProducerConfig.RETRIES_CONFIG, Integer.MAX_VALUE);
        config.put(org.apache.kafka.clients.producer.ProducerConfig.MAX_IN_FLIGHT_REQUESTS_PER_CONNECTION, 5);
        config.put(org.apache.kafka.clients.producer.ProducerConfig.BATCH_SIZE_CONFIG, 32768);
        config.put(org.apache.kafka.clients.producer.ProducerConfig.LINGER_MS_CONFIG, 10);
        config.put(org.apache.kafka.clients.producer.ProducerConfig.COMPRESSION_TYPE_CONFIG, "snappy");
        
        return new org.springframework.kafka.core.DefaultKafkaProducerFactory<>(config);
    }
    
    @Bean
    public KafkaTemplate<String, String> kafkaTemplate() {
        return new KafkaTemplate<>(kafkaProducerFactory());
    }
    
    /**
     * ✅ GOOD: Kafka Consumer Configuration
     */
    @Bean
    public ConsumerFactory<String, String> kafkaConsumerFactory() {
        Map<String, Object> config = new HashMap<>();
        config.put(org.apache.kafka.clients.consumer.ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        config.put(org.apache.kafka.clients.consumer.ConsumerConfig.GROUP_ID_CONFIG, "order-processors");
        config.put(org.apache.kafka.clients.consumer.ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, 
            org.apache.kafka.common.serialization.StringDeserializer.class);
        config.put(org.apache.kafka.clients.consumer.ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, 
            org.apache.kafka.common.serialization.StringDeserializer.class);
        config.put(org.apache.kafka.clients.consumer.ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, false);
        config.put(org.apache.kafka.clients.consumer.ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        config.put(org.apache.kafka.clients.consumer.ConsumerConfig.MAX_POLL_RECORDS_CONFIG, 500);
        config.put(org.apache.kafka.clients.consumer.ConsumerConfig.FETCH_MIN_BYTES_CONFIG, 1024);
        config.put(org.apache.kafka.clients.consumer.ConsumerConfig.FETCH_MAX_WAIT_MS_CONFIG, 500);
        
        return new org.springframework.kafka.core.DefaultKafkaConsumerFactory<>(config);
    }
    
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, String> kafkaListenerContainerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, String> factory = 
            new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(kafkaConsumerFactory());
        factory.getContainerProperties().setAckMode(ContainerProperties.AckMode.MANUAL);
        factory.setConcurrency(3);  // 3 consumer threads
        return factory;
    }
    
    /**
     * ============================================
     * RABBITMQ CONFIGURATION
     * ============================================
     */
    
    /**
     * ✅ GOOD: RabbitMQ Exchange Declarations
     */
    @Bean
    public DirectExchange orderExchange() {
        return new DirectExchange("order-exchange", true, false);
    }
    
    @Bean
    public TopicExchange eventExchange() {
        return new TopicExchange("event-exchange", true, false);
    }
    
    @Bean
    public FanoutExchange notificationExchange() {
        return new FanoutExchange("notification-exchange", true, false);
    }
    
    /**
     * ✅ GOOD: RabbitMQ Queue Declarations
     */
    @Bean
    public Queue orderQueue() {
        Map<String, Object> arguments = new HashMap<>();
        arguments.put("x-dead-letter-exchange", "dlx");
        arguments.put("x-dead-letter-routing-key", "failed");
        arguments.put("x-message-ttl", 3600000);  // 1 hour TTL
        return QueueBuilder.durable("order-queue").withArguments(arguments).build();
    }
    
    @Bean
    public Queue paymentQueue() {
        return QueueBuilder.durable("payment-queue").build();
    }
    
    /**
     * ✅ GOOD: RabbitMQ Bindings
     */
    @Bean
    public Binding orderBinding() {
        return BindingBuilder.bind(orderQueue())
            .to(orderExchange())
            .with("order.created");
    }
    
    @Bean
    public Binding paymentBinding() {
        return BindingBuilder.bind(paymentQueue())
            .to(orderExchange())
            .with("payment.processed");
    }
    
    /**
     * ✅ GOOD: Dead Letter Exchange Setup
     */
    @Bean
    public DirectExchange dlx() {
        return new DirectExchange("dlx", true, false);
    }
    
    @Bean
    public Queue dlq() {
        return QueueBuilder.durable("dlq").build();
    }
    
    @Bean
    public Binding dlqBinding() {
        return BindingBuilder.bind(dlq())
            .to(dlx())
            .with("failed");
    }
    
    /**
     * ✅ GOOD: RabbitTemplate Configuration
     */
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(new Jackson2JsonMessageConverter());
        template.setMandatory(true);  // Return message if not routable
        template.setConfirmCallback((correlationData, ack, cause) -> {
            if (ack) {
                System.out.println("Message confirmed");
            } else {
                System.err.println("Message not confirmed: " + cause);
            }
        });
        return template;
    }
    
    /**
     * ✅ GOOD: RabbitMQ Listener Container Factory
     */
    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setPrefetchCount(10);
        factory.setConcurrentConsumers(3);
        factory.setMaxConcurrentConsumers(10);
        factory.setAcknowledgeMode(org.springframework.amqp.core.AcknowledgeMode.MANUAL);
        factory.setMessageConverter(new Jackson2JsonMessageConverter());
        return factory;
    }
}

/**
 * APPLICATION.PROPERTIES CONFIGURATION:
 * 
 * # Kafka Configuration
 * spring.kafka.bootstrap-servers=localhost:9092
 * spring.kafka.producer.key-serializer=org.apache.kafka.common.serialization.StringSerializer
 * spring.kafka.producer.value-serializer=org.apache.kafka.common.serialization.StringSerializer
 * spring.kafka.producer.enable-idempotence=true
 * spring.kafka.producer.acks=all
 * spring.kafka.producer.batch-size=32768
 * spring.kafka.producer.linger-ms=10
 * spring.kafka.producer.compression-type=snappy
 * 
 * spring.kafka.consumer.group-id=order-processors
 * spring.kafka.consumer.key-deserializer=org.apache.kafka.common.serialization.StringDeserializer
 * spring.kafka.consumer.value-deserializer=org.apache.kafka.common.serialization.StringDeserializer
 * spring.kafka.consumer.enable-auto-commit=false
 * spring.kafka.consumer.auto-offset-reset=earliest
 * spring.kafka.consumer.max-poll-records=500
 * 
 * spring.kafka.listener.ack-mode=manual
 * spring.kafka.listener.concurrency=3
 * 
 * # RabbitMQ Configuration
 * spring.rabbitmq.host=localhost
 * spring.rabbitmq.port=5672
 * spring.rabbitmq.username=guest
 * spring.rabbitmq.password=guest
 * spring.rabbitmq.listener.simple.acknowledge-mode=manual
 * spring.rabbitmq.listener.simple.prefetch=10
 * spring.rabbitmq.listener.simple.concurrency=3
 * spring.rabbitmq.listener.simple.max-concurrency=10
 * 
 * KEY CONFIGURATION POINTS:
 * 
 * KAFKA:
 * - Enable idempotence for exactly-once
 * - Use manual commit for critical processing
 * - Configure batching and compression
 * - Set appropriate concurrency
 * 
 * RABBITMQ:
 * - Configure DLX for error handling
 * - Set appropriate prefetch
 * - Use durable queues and exchanges
 * - Configure message converter
 * 
 * BEST PRACTICES:
 * 1. Use manual acknowledgment
 * 2. Configure error handling
 * 3. Set appropriate concurrency
 * 4. Use JSON message converter
 * 5. Monitor broker health
 */

