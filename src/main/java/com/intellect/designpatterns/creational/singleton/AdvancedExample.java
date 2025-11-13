package com.intellect.designpatterns.creational.singleton;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * ADVANCED EXAMPLE: Singleton with Enum, Thread Pool, and Monitoring
 * 
 * Advanced scenario: Application-wide Logger with thread pool
 * - Enum-based singleton (most recommended approach)
 * - Thread pool for async logging
 * - Metrics and monitoring
 * - Graceful shutdown
 * 
 * This demonstrates singleton in enterprise application
 */
public class AdvancedExample {
    
    // ✅ BEST PRACTICE: Enum-based singleton (thread-safe, serialization-safe)
    enum ApplicationLogger {
        INSTANCE;
        
        private final ExecutorService executorService;
        private final BlockingQueue<LogEntry> logQueue;
        private final AtomicInteger logCount;
        private volatile boolean shutdown = false;
        
        // Enum constructor (called once)
        ApplicationLogger() {
            this.executorService = Executors.newFixedThreadPool(2);
            this.logQueue = new LinkedBlockingQueue<>();
            this.logCount = new AtomicInteger(0);
            startLogProcessor();
        }
        
        // Start background log processor
        private void startLogProcessor() {
            executorService.submit(() -> {
                while (!shutdown || !logQueue.isEmpty()) {
                    try {
                        LogEntry entry = logQueue.take();
                        processLog(entry);
                        logCount.incrementAndGet();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            });
        }
        
        // Async logging
        public void log(LogLevel level, String message) {
            if (!shutdown) {
                logQueue.offer(new LogEntry(level, message, System.currentTimeMillis()));
            }
        }
        
        // Process log entry
        private void processLog(LogEntry entry) {
            String timestamp = new java.util.Date(entry.timestamp).toString();
            System.out.println(String.format("[%s] %s: %s", timestamp, entry.level, entry.message));
        }
        
        // Get metrics
        public int getLogCount() {
            return logCount.get();
        }
        
        public int getPendingLogs() {
            return logQueue.size();
        }
        
        // Graceful shutdown
        public void shutdown() {
            shutdown = true;
            executorService.shutdown();
            try {
                if (!executorService.awaitTermination(5, TimeUnit.SECONDS)) {
                    executorService.shutdownNow();
                }
            } catch (InterruptedException e) {
                executorService.shutdownNow();
                Thread.currentThread().interrupt();
            }
            System.out.println("Logger shut down. Total logs processed: " + logCount.get());
        }
    }
    
    // Log entry
    static class LogEntry {
        final LogLevel level;
        final String message;
        final long timestamp;
        
        LogEntry(LogLevel level, String message, long timestamp) {
            this.level = level;
            this.message = message;
            this.timestamp = timestamp;
        }
    }
    
    enum LogLevel {
        INFO, WARN, ERROR, DEBUG
    }
    
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Advanced Singleton: Enum-based Logger ===");
        
        // ✅ Enum singleton - always same instance
        ApplicationLogger logger1 = ApplicationLogger.INSTANCE;
        ApplicationLogger logger2 = ApplicationLogger.INSTANCE;
        
        System.out.println("logger1 == logger2: " + (logger1 == logger2));
        
        // Log from different threads
        System.out.println("\n--- Concurrent Logging ---");
        ExecutorService executor = Executors.newFixedThreadPool(5);
        
        for (int i = 0; i < 10; i++) {
            final int taskId = i;
            executor.submit(() -> {
                ApplicationLogger.INSTANCE.log(LogLevel.INFO, "Task " + taskId + " started");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                ApplicationLogger.INSTANCE.log(LogLevel.INFO, "Task " + taskId + " completed");
            });
        }
        
        executor.shutdown();
        executor.awaitTermination(2, TimeUnit.SECONDS);
        
        // Wait for logs to process
        Thread.sleep(500);
        
        System.out.println("\n--- Metrics ---");
        System.out.println("Total logs processed: " + ApplicationLogger.INSTANCE.getLogCount());
        System.out.println("Pending logs: " + ApplicationLogger.INSTANCE.getPendingLogs());
        
        // Graceful shutdown
        ApplicationLogger.INSTANCE.shutdown();
        
        // ✅ Benefits:
        // 1. Enum singleton - thread-safe, serialization-safe
        // 2. Async processing - non-blocking logging
        // 3. Thread pool - efficient resource usage
        // 4. Metrics - monitoring capabilities
        // 5. Graceful shutdown - clean resource cleanup
    }
}

/**
 * KEY CONCEPTS:
 * 
 * 1. Enum Singleton: Best practice for Java singletons
 * 2. Thread Pool: Efficient async processing
 * 3. Producer-Consumer: Queue-based logging
 * 4. Metrics: Monitoring and observability
 * 5. Graceful Shutdown: Clean resource management
 */

