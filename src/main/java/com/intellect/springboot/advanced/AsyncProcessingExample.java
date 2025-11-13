package com.intellect.springboot.advanced;

import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;

/**
 * ASYNC PROCESSING - Non-blocking Operations
 * 
 * Demonstrates asynchronous method execution in Spring Boot
 * 
 * Analogy: Async = Order food, do other things while waiting
 * 
 * Use Cases:
 * - Long-running operations
 * - External API calls
 * - File processing
 * - Email sending
 */
@Service
public class AsyncProcessingExample {
    
    /**
     * @Async - Execute method asynchronously
     * 
     * Returns immediately, method runs in background thread
     */
    @Async
    public CompletableFuture<String> processAsync(String data) {
        System.out.println("Processing asynchronously: " + data + 
            " on thread: " + Thread.currentThread().getName());
        
        // Simulate long-running operation
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        return CompletableFuture.completedFuture("Processed: " + data);
    }
    
    /**
     * @Async with Future return type
     */
    @Async
    public Future<String> processWithFuture(String data) {
        System.out.println("Processing with Future: " + data);
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        return new AsyncResult<>("Result: " + data);
    }
    
    /**
     * @Async void method - Fire and forget
     */
    @Async
    public void sendEmailAsync(String to, String subject, String body) {
        System.out.println("Sending email to: " + to);
        // Simulate email sending
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Email sent to: " + to);
    }
    
    /**
     * Parallel processing with multiple async calls
     */
    public CompletableFuture<String> processInParallel() {
        CompletableFuture<String> task1 = processAsync("Task 1");
        CompletableFuture<String> task2 = processAsync("Task 2");
        CompletableFuture<String> task3 = processAsync("Task 3");
        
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
     * Async with exception handling
     */
    @Async
    public CompletableFuture<String> processWithException(String data) {
        if (data == null || data.isEmpty()) {
            throw new IllegalArgumentException("Data cannot be empty");
        }
        
        return CompletableFuture.completedFuture("Processed: " + data);
    }
    
    /**
     * Async with custom executor
     */
    @Async("customExecutor")
    public CompletableFuture<String> processWithCustomExecutor(String data) {
        System.out.println("Processing with custom executor: " + 
            Thread.currentThread().getName());
        return CompletableFuture.completedFuture("Processed: " + data);
    }
}

/**
 * ASYNC CONFIGURATION
 * 
 * @Configuration
 * @EnableAsync
 * public class AsyncConfig implements AsyncConfigurer {
 *     
 *     @Override
 *     @Bean(name = "taskExecutor")
 *     public Executor getAsyncExecutor() {
 *         ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
 *         executor.setCorePoolSize(5);
 *         executor.setMaxPoolSize(10);
 *         executor.setQueueCapacity(100);
 *         executor.setThreadNamePrefix("async-");
 *         executor.initialize();
 *         return executor;
 *     }
 *     
 *     @Override
 *     public AsyncUncaughtExceptionHandler getAsyncUncaughtExceptionHandler() {
 *         return new CustomAsyncExceptionHandler();
 *     }
 *     
 *     // Custom executor bean
 *     @Bean(name = "customExecutor")
 *     public Executor customExecutor() {
 *         ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
 *         executor.setCorePoolSize(2);
 *         executor.setMaxPoolSize(5);
 *         executor.setQueueCapacity(50);
 *         executor.setThreadNamePrefix("custom-");
 *         executor.initialize();
 *         return executor;
 *     }
 * }
 * 
 * KEY ANNOTATIONS:
 * 
 * @EnableAsync - Enable async processing
 * @Async - Mark method as asynchronous
 * 
 * BEST PRACTICES:
 * 
 * 1. Use CompletableFuture for better control
 * 2. Configure thread pool size appropriately
 * 3. Handle exceptions properly
 * 4. Don't use @Async on private methods
 * 5. Consider using @AsyncResult for Future return types
 * 6. Monitor thread pool usage
 */

