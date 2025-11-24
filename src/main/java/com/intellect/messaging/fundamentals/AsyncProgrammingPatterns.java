package com.intellect.messaging.fundamentals;

import java.util.concurrent.*;
import java.util.function.Consumer;
import java.util.stream.Stream;

/**
 * ADVANCED ASYNC PROGRAMMING PATTERNS
 * 
 * Memory Aid: "Restaurant Order" - Place order, do other things, get notified when ready
 * 
 * Patterns Covered:
 * 1. CompletableFuture - Advanced async operations
 * 2. Reactive Streams - Backpressure handling
 * 3. Non-blocking I/O - Async I/O operations
 * 4. Virtual Threads - Lightweight threads (Java 21+)
 * 5. Error Handling - Async error propagation
 */
public class AsyncProgrammingPatterns {
    
    /**
     * COMPLETABLEFUTURE - Advanced Async Operations
     * 
     * Memory Aid: "Promise" - Promise to deliver result in future
     */
    static class CompletableFuturePatterns {
        
        /**
         * ✅ GOOD: Chaining async operations
         */
        public CompletableFuture<String> processAsync(String input) {
            return CompletableFuture
                .supplyAsync(() -> fetchData(input))  // Async operation 1
                .thenApply(data -> transformData(data))  // Transform result
                .thenCompose(transformed -> saveDataAsync(transformed))  // Another async operation
                .thenApply(saved -> "Processed: " + saved)
                .exceptionally(ex -> "Error: " + ex.getMessage());  // Error handling
        }
        
        /**
         * ✅ GOOD: Parallel execution
         */
        public CompletableFuture<String> processInParallel() {
            CompletableFuture<String> task1 = CompletableFuture.supplyAsync(() -> "Task 1");
            CompletableFuture<String> task2 = CompletableFuture.supplyAsync(() -> "Task 2");
            CompletableFuture<String> task3 = CompletableFuture.supplyAsync(() -> "Task 3");
            
            // Wait for all to complete
            return CompletableFuture.allOf(task1, task2, task3)
                .thenApply(v -> {
                    try {
                        return task1.get() + ", " + task2.get() + ", " + task3.get();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                });
        }
        
        /**
         * ✅ GOOD: Combining results
         */
        public CompletableFuture<String> combineResults() {
            CompletableFuture<String> user = CompletableFuture.supplyAsync(() -> fetchUser());
            CompletableFuture<String> order = CompletableFuture.supplyAsync(() -> fetchOrder());
            
            // Combine when both complete
            return user.thenCombine(order, (u, o) -> "User: " + u + ", Order: " + o);
        }
        
        /**
         * ✅ GOOD: Timeout handling
         */
        public CompletableFuture<String> withTimeout() {
            return CompletableFuture
                .supplyAsync(() -> slowOperation())
                .orTimeout(5, TimeUnit.SECONDS)  // Timeout after 5 seconds
                .exceptionally(ex -> "Operation timed out");
        }
        
        private String fetchData(String input) { return "data"; }
        private String transformData(String data) { return "transformed"; }
        private CompletableFuture<String> saveDataAsync(String data) {
            return CompletableFuture.completedFuture("saved");
        }
        private String fetchUser() { return "user"; }
        private String fetchOrder() { return "order"; }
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
     * REACTIVE STREAMS - Backpressure Handling
     * 
     * Memory Aid: "Water Flow Control" - Control flow rate to prevent overflow
     * 
     * Backpressure: Consumer controls how fast producer sends data
     */
    static class ReactiveStreamsPatterns {
        
        /**
         * ✅ GOOD: Using Project Reactor (Mono/Flux)
         * 
         * Note: This is a conceptual example. Actual implementation requires
         * reactor-core dependency
         */
        public void reactiveExample() {
            // Mono: 0 or 1 element
            // Flux: 0 to N elements
            
            // ✅ GOOD: Reactive stream with backpressure
            // Mono<String> mono = Mono.just("Hello")
            //     .map(String::toUpperCase)
            //     .doOnNext(System.out::println)
            //     .subscribe();
            
            // ✅ GOOD: Flux with backpressure control
            // Flux<Integer> flux = Flux.range(1, 1000)
            //     .onBackpressureBuffer(100)  // Buffer up to 100 items
            //     .onBackpressureDrop()  // Drop items if buffer full
            //     .onBackpressureLatest()  // Keep only latest
            //     .subscribe();
        }
        
        /**
         * ✅ GOOD: Backpressure strategies
         */
        public enum BackpressureStrategy {
            BUFFER,      // Buffer items (memory risk)
            DROP,        // Drop items when buffer full
            LATEST,      // Keep only latest item
            ERROR        // Signal error when buffer full
        }
    }
    
    /**
     * NON-BLOCKING I/O - Async I/O Operations
     * 
     * Memory Aid: "Multi-tasking" - Do multiple things without waiting
     */
    static class NonBlockingIOPatterns {
        
        /**
         * ✅ GOOD: Using NIO for non-blocking I/O
         */
        public void nonBlockingIO() {
            // ✅ GOOD: Asynchronous file operations
            java.nio.file.Path path = java.nio.file.Paths.get("file.txt");
            
            // Asynchronous file read
            java.nio.channels.AsynchronousFileChannel channel = null;
            try {
                channel = java.nio.channels.AsynchronousFileChannel.open(
                    path,
                    java.nio.file.StandardOpenOption.READ
                );
                
                java.nio.ByteBuffer buffer = java.nio.ByteBuffer.allocate(1024);
                
                // ✅ Non-blocking read
                channel.read(buffer, 0, buffer, new java.nio.channels.CompletionHandler<Integer, java.nio.ByteBuffer>() {
                    @Override
                    public void completed(Integer result, java.nio.ByteBuffer attachment) {
                        // Handle completed read
                        System.out.println("Read " + result + " bytes");
                    }
                    
                    @Override
                    public void failed(Throwable exc, java.nio.ByteBuffer attachment) {
                        // Handle error
                        System.err.println("Read failed: " + exc.getMessage());
                    }
                });
                
            } catch (java.io.IOException e) {
                e.printStackTrace();
            } finally {
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (java.io.IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
    
    /**
     * VIRTUAL THREADS - Lightweight Threads (Java 21+)
     * 
     * Memory Aid: "Lightweight Workers" - Many workers, low overhead
     * 
     * Benefits:
     * - Millions of threads possible
     * - Low memory overhead
     * - Automatic blocking detection
     * 
     * Note: Requires Java 21+
     */
    static class VirtualThreadsPatterns {
        
        /**
         * ✅ GOOD: Using virtual threads (Java 21+)
         */
        public void virtualThreadExample() {
            // ✅ GOOD: Create virtual thread (Java 21+)
            // Thread virtualThread = Thread.ofVirtual()
            //     .name("virtual-thread-", 0)
            //     .start(() -> {
            //         System.out.println("Running in virtual thread: " + Thread.currentThread().getName());
            //         // I/O operations automatically yield
            //     });
            // 
            // // ✅ GOOD: Virtual thread executor (Java 21+)
            // try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            //     for (int i = 0; i < 10000; i++) {
            //         final int taskId = i;
            //         executor.submit(() -> {
            //             System.out.println("Task " + taskId + " in thread: " + Thread.currentThread().getName());
            //             // Can create millions of these
            //         });
            //     }
            // }
            
            // ✅ Benefits:
            // - Millions of threads possible
            // - Low memory overhead
            // - Automatic blocking detection
        }
    }
    
    /**
     * ERROR HANDLING - Async Error Propagation
     * 
     * Memory Aid: "Error Chain" - Errors propagate through async chain
     */
    static class AsyncErrorHandling {
        
        /**
         * ✅ GOOD: Error handling in CompletableFuture
         */
        public CompletableFuture<String> handleErrors() {
            return CompletableFuture
                .supplyAsync(() -> {
                    if (Math.random() > 0.5) {
                        throw new RuntimeException("Random error");
                    }
                    return "Success";
                })
                .handle((result, ex) -> {
                    if (ex != null) {
                        // ✅ Handle error
                        System.err.println("Error occurred: " + ex.getMessage());
                        return "Default value";
                    }
                    return result;
                })
                .exceptionally(ex -> {
                    // ✅ Alternative error handling
                    return "Fallback value";
                });
        }
        
        /**
         * ✅ GOOD: Retry pattern with exponential backoff
         */
        public CompletableFuture<String> retryWithBackoff(int maxRetries) {
            return retryAsync(() -> unreliableOperation(), maxRetries, 1);
        }
        
        private CompletableFuture<String> retryAsync(
                java.util.function.Supplier<String> operation,
                int maxRetries,
                int attempt) {
            
            return CompletableFuture
                .supplyAsync(operation)
                .exceptionally(ex -> {
                    if (attempt < maxRetries) {
                        try {
                            // ✅ Exponential backoff
                            Thread.sleep((long) Math.pow(2, attempt) * 1000);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                        return retryAsync(operation, maxRetries, attempt + 1).join();
                    }
                    throw new RuntimeException("Max retries exceeded", ex);
                });
        }
        
        private String unreliableOperation() {
            if (Math.random() > 0.3) {
                throw new RuntimeException("Operation failed");
            }
            return "Success";
        }
    }
    
    /**
     * TESTING ASYNC CODE
     * 
     * Memory Aid: "Wait for Result" - Test must wait for async operations
     */
    static class TestingAsyncCode {
        
        /**
         * ✅ GOOD: Testing CompletableFuture
         */
        public void testAsyncCode() {
            CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> "Result");
            
            // ✅ GOOD: Wait for completion in test
            String result = future.join();  // Blocks until complete
            assert "Result".equals(result);
            
            // ✅ GOOD: Or use timeout
            try {
                result = future.get(5, TimeUnit.SECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Async Programming Patterns ===\n");
        System.out.println("1. CompletableFuture - Chaining, parallel execution");
        System.out.println("2. Reactive Streams - Backpressure handling");
        System.out.println("3. Non-blocking I/O - Async I/O operations");
        System.out.println("4. Virtual Threads - Lightweight threads (Java 21+)");
        System.out.println("5. Error Handling - Async error propagation");
        System.out.println("6. Testing - Testing async code");
    }
}

/**
 * KEY PATTERNS SUMMARY:
 * 
 * COMPLETABLEFUTURE:
 * - thenApply: Transform result
 * - thenCompose: Chain async operations
 * - thenCombine: Combine two futures
 * - allOf: Wait for all
 * - anyOf: Wait for any
 * - orTimeout: Add timeout
 * 
 * REACTIVE STREAMS:
 * - Backpressure: Consumer controls producer
 * - Strategies: Buffer, Drop, Latest, Error
 * - Use for high-throughput streams
 * 
 * NON-BLOCKING I/O:
 * - Use NIO for async I/O
 * - CompletionHandler for callbacks
 * - Don't block threads on I/O
 * 
 * VIRTUAL THREADS:
 * - Java 21+ feature
 * - Millions of threads possible
 * - Automatic blocking detection
 * - Use for I/O-bound tasks
 * 
 * ERROR HANDLING:
 * - Use handle() or exceptionally()
 * - Implement retry with backoff
 * - Don't swallow exceptions
 * 
 * BEST PRACTICES:
 * 1. Always handle errors in async code
 * 2. Use timeouts for async operations
 * 3. Don't block async operations
 * 4. Use appropriate thread pools
 * 5. Monitor async operations
 */

