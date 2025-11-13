package com.intellect.designpatterns.behavioral.command;

import java.util.*;
import java.util.concurrent.*;
import java.util.function.Supplier;

/**
 * ADVANCED EXAMPLE: Command with Queue, Thread Pool, and Logging
 * 
 * Advanced scenario: Task Queue System
 * - Command queue for async execution
 * - Thread pool for concurrent execution
 * - Command logging and auditing
 * - Retry mechanism
 * 
 * This demonstrates advanced command patterns
 */
public class AdvancedExample {
    
    // Command interface
    interface TaskCommand {
        void execute() throws Exception;
        void undo();
        String getTaskId();
        int getRetryCount();
        void incrementRetry();
    }
    
    // Concrete commands
    static class DatabaseBackupCommand implements TaskCommand {
        private final String taskId;
        private final String database;
        private int retryCount = 0;
        
        public DatabaseBackupCommand(String taskId, String database) {
            this.taskId = taskId;
            this.database = database;
        }
        
        @Override
        public void execute() throws Exception {
            System.out.println("Backing up database: " + database);
            // Simulate potential failure
            if (Math.random() < 0.3) {
                throw new Exception("Backup failed");
            }
            System.out.println("Backup completed: " + database);
        }
        
        @Override
        public void undo() {
            System.out.println("Rolling back backup: " + database);
        }
        
        @Override
        public String getTaskId() {
            return taskId;
        }
        
        @Override
        public int getRetryCount() {
            return retryCount;
        }
        
        @Override
        public void incrementRetry() {
            retryCount++;
        }
    }
    
    // ✅ Command Queue with thread pool
    static class TaskQueue {
        private final BlockingQueue<TaskCommand> queue = new LinkedBlockingQueue<>();
        private final ExecutorService executor = Executors.newFixedThreadPool(3);
        private final List<String> executionLog = new CopyOnWriteArrayList<>();
        private volatile boolean running = true;
        
        public TaskQueue() {
            startProcessor();
        }
        
        private void startProcessor() {
            executor.submit(() -> {
                while (running || !queue.isEmpty()) {
                    try {
                        TaskCommand command = queue.take();
                        executeWithRetry(command);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            });
        }
        
        public void addCommand(TaskCommand command) {
            queue.offer(command);
            executionLog.add("Queued: " + command.getTaskId());
        }
        
        private void executeWithRetry(TaskCommand command) {
            int maxRetries = 3;
            while (command.getRetryCount() < maxRetries) {
                try {
                    command.execute();
                    executionLog.add("Executed: " + command.getTaskId());
                    return;
                } catch (Exception e) {
                    command.incrementRetry();
                    if (command.getRetryCount() >= maxRetries) {
                        executionLog.add("Failed: " + command.getTaskId() + " after " + maxRetries + " retries");
                    } else {
                        executionLog.add("Retrying: " + command.getTaskId() + " (attempt " + command.getRetryCount() + ")");
                    }
                }
            }
        }
        
        public List<String> getExecutionLog() {
            return new ArrayList<>(executionLog);
        }
        
        public void shutdown() {
            running = false;
            executor.shutdown();
        }
    }
    
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Advanced Command: Task Queue ===");
        
        TaskQueue queue = new TaskQueue();
        
        // Add commands to queue
        queue.addCommand(new DatabaseBackupCommand("task-1", "users_db"));
        queue.addCommand(new DatabaseBackupCommand("task-2", "orders_db"));
        queue.addCommand(new DatabaseBackupCommand("task-3", "products_db"));
        
        // Wait for processing
        Thread.sleep(2000);
        
        System.out.println("\n--- Execution Log ---");
        queue.getExecutionLog().forEach(System.out::println);
        
        queue.shutdown();
        
        // ✅ Benefits:
        // 1. Async execution - non-blocking
        // 2. Retry mechanism - handles failures
        // 3. Command queue - decouples execution
        // 4. Logging - audit trail
    }
}

