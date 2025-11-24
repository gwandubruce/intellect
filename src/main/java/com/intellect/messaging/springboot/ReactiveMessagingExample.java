package com.intellect.messaging.springboot;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import org.springframework.stereotype.Service;

import java.time.Duration;

/**
 * REACTIVE MESSAGING WITH SPRING WEBFLUX
 * 
 * Memory Aid: "Reactive Stream" - Data flows reactively, not pulled
 * 
 * Key Concepts:
 * 1. Reactive Streams - Non-blocking, backpressure-aware
 * 2. Mono - 0 or 1 element
 * 3. Flux - 0 to N elements
 * 4. Backpressure - Consumer controls producer
 * 5. Non-blocking I/O - Don't block threads
 */
@Service
public class ReactiveMessagingExample {
    
    /**
     * ✅ GOOD: Reactive Producer
     */
    public Mono<String> sendMessageReactive(String message) {
        // ✅ GOOD: Non-blocking send
        return Mono.fromCallable(() -> {
            // Simulate async operation
            return sendToBroker(message);
        })
        .subscribeOn(reactor.core.scheduler.Schedulers.boundedElastic())
        .doOnSuccess(result -> System.out.println("Sent: " + result))
        .doOnError(error -> System.err.println("Error: " + error.getMessage()));
    }
    
    /**
     * ✅ GOOD: Reactive Consumer
     */
    public Flux<String> consumeMessagesReactive() {
        // ✅ GOOD: Reactive stream
        return Flux.interval(Duration.ofSeconds(1))
            .map(i -> "Message " + i)
            .doOnNext(message -> System.out.println("Processing: " + message))
            .onBackpressureBuffer(100)  // ✅ Handle backpressure
            .doOnError(error -> System.err.println("Error: " + error.getMessage()));
    }
    
    /**
     * ✅ GOOD: Backpressure Handling
     */
    public Flux<String> handleBackpressure() {
        return Flux.range(1, 10000)
            .map(i -> "Message " + i)
            .onBackpressureBuffer(100)  // ✅ Buffer up to 100
            .onBackpressureDrop(dropped -> System.out.println("Dropped: " + dropped))  // ✅ Drop if buffer full
            .onBackpressureLatest()  // ✅ Keep only latest
            .doOnNext(message -> processMessage(message));
    }
    
    /**
     * ✅ GOOD: Reactive Error Handling
     */
    public Mono<String> handleErrorsReactive() {
        return Mono.just("data")
            .map(this::processData)
            .onErrorResume(error -> {
                // ✅ GOOD: Handle error reactively
                System.err.println("Error: " + error.getMessage());
                return Mono.just("default-value");
            })
            .onErrorReturn("fallback-value");
    }
    
    /**
     * ✅ GOOD: Combining Reactive Streams
     */
    public Mono<String> combineReactiveStreams() {
        Mono<String> user = fetchUserReactive();
        Mono<String> order = fetchOrderReactive();
        
        // ✅ GOOD: Combine reactively
        return Mono.zip(user, order)
            .map(tuple -> "User: " + tuple.getT1() + ", Order: " + tuple.getT2());
    }
    
    /**
     * ✅ GOOD: Reactive Retry
     */
    public Mono<String> retryReactive() {
        return Mono.fromCallable(() -> unreliableOperation())
            .retry(3)  // ✅ Retry 3 times
            .retryBackoff(3, Duration.ofSeconds(1))  // ✅ Retry with backoff
            .onErrorReturn("fallback");
    }
    
    /**
     * ✅ GOOD: Reactive Timeout
     */
    public Mono<String> timeoutReactive() {
        return Mono.fromCallable(() -> slowOperation())
            .timeout(Duration.ofSeconds(5))  // ✅ Timeout after 5 seconds
            .onErrorReturn("timeout");
    }
    
    private String sendToBroker(String message) {
        return "sent: " + message;
    }
    
    private void processMessage(String message) {
        // Process message
    }
    
    private String processData(String data) {
        if (data == null) {
            throw new RuntimeException("Data is null");
        }
        return "processed: " + data;
    }
    
    private Mono<String> fetchUserReactive() {
        return Mono.just("user-123");
    }
    
    private Mono<String> fetchOrderReactive() {
        return Mono.just("order-456");
    }
    
    private String unreliableOperation() {
        if (Math.random() > 0.5) {
            throw new RuntimeException("Operation failed");
        }
        return "success";
    }
    
    private String slowOperation() {
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "result";
    }
}

/**
 * REACTIVE WEB CONTROLLER EXAMPLE
 * 
 * @RestController
 * public class ReactiveController {
 *     
 *     @GetMapping("/messages")
 *     public Flux<Message> getMessages() {
 *         return messageService.getMessagesReactive();
 *     }
 *     
 *     @PostMapping("/messages")
 *     public Mono<ResponseEntity<Message>> createMessage(@RequestBody Mono<Message> message) {
 *         return messageService.createMessageReactive(message)
 *             .map(ResponseEntity::ok)
 *             .onErrorReturn(ResponseEntity.status(500).build());
 *     }
 * }
 * 
 * KEY CONCEPTS:
 * 
 * MONO:
 * - 0 or 1 element
 * - Use for: Single values, async operations
 * 
 * FLUX:
 * - 0 to N elements
 * - Use for: Streams, collections
 * 
 * BACKPRESSURE:
 * - Consumer controls producer
 * - Strategies: Buffer, Drop, Latest, Error
 * 
 * OPERATORS:
 * - map: Transform
 * - filter: Filter
 * - flatMap: Transform to another stream
 * - zip: Combine streams
 * - retry: Retry on error
 * - timeout: Add timeout
 * 
 * BEST PRACTICES:
 * 1. Use reactive streams for I/O-bound operations
 * 2. Handle backpressure properly
 * 3. Use appropriate schedulers
 * 4. Handle errors reactively
 * 5. Don't block reactive streams
 */

