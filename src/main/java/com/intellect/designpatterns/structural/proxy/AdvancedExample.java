package com.intellect.designpatterns.structural.proxy;

import java.util.*;
import java.util.concurrent.*;
import java.util.function.Supplier;

/**
 * ADVANCED EXAMPLE: Proxy with Virtual Proxy and Remote Proxy
 * 
 * Advanced scenario: Remote service proxy
 * - Virtual proxy for lazy loading
 * - Remote proxy for network calls
 * - Caching and retry logic
 * - Circuit breaker pattern
 * 
 * This demonstrates advanced proxy patterns
 */
public class AdvancedExample {
    
    // Subject interface
    interface RemoteService {
        String fetchData(String key);
        void updateData(String key, String value);
    }
    
    // Real subject - expensive remote service
    static class RemoteServiceImpl implements RemoteService {
        @Override
        public String fetchData(String key) {
            System.out.println("RemoteService: Fetching data for key: " + key);
            // Simulate network call
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Data for " + key;
        }
        
        @Override
        public void updateData(String key, String value) {
            System.out.println("RemoteService: Updating " + key + " = " + value);
        }
    }
    
    // ✅ Advanced Proxy with multiple features
    static class RemoteServiceProxy implements RemoteService {
        private RemoteService realService;
        private final Map<String, String> cache = new ConcurrentHashMap<>();
        private final Map<String, Long> cacheTimestamps = new ConcurrentHashMap<>();
        private final long cacheTTL = 5000;  // 5 seconds
        private int failureCount = 0;
        private static final int FAILURE_THRESHOLD = 3;
        private final ExecutorService executor = Executors.newCachedThreadPool();
        
        // ✅ Virtual proxy - lazy initialization
        private RemoteService getRealService() {
            if (realService == null) {
                synchronized (this) {
                    if (realService == null) {
                        System.out.println("Initializing remote service connection...");
                        realService = new RemoteServiceImpl();
                    }
                }
            }
            return realService;
        }
        
        @Override
        public String fetchData(String key) {
            // ✅ Check cache with TTL
            if (cache.containsKey(key)) {
                long age = System.currentTimeMillis() - cacheTimestamps.get(key);
                if (age < cacheTTL) {
                    System.out.println("Cache hit for: " + key);
                    return cache.get(key);
                } else {
                    cache.remove(key);
                    cacheTimestamps.remove(key);
                }
            }
            
            // ✅ Circuit breaker
            if (failureCount >= FAILURE_THRESHOLD) {
                System.out.println("Circuit breaker open - returning cached/stale data");
                return cache.getOrDefault(key, "Service unavailable");
            }
            
            try {
                // ✅ Lazy loading
                String data = getRealService().fetchData(key);
                cache.put(key, data);
                cacheTimestamps.put(key, System.currentTimeMillis());
                failureCount = 0;  // Reset on success
                return data;
            } catch (Exception e) {
                failureCount++;
                System.err.println("Error fetching data: " + e.getMessage());
                return cache.getOrDefault(key, "Error: " + e.getMessage());
            }
        }
        
        @Override
        public void updateData(String key, String value) {
            // ✅ Async update
            executor.submit(() -> {
                try {
                    getRealService().updateData(key, value);
                    // Invalidate cache
                    cache.remove(key);
                    cacheTimestamps.remove(key);
                } catch (Exception e) {
                    System.err.println("Error updating data: " + e.getMessage());
                }
            });
        }
        
        public void shutdown() {
            executor.shutdown();
        }
    }
    
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Advanced Proxy: Remote Service ===");
        
        RemoteService proxy = new RemoteServiceProxy();
        
        // ✅ First call - lazy loads service
        String data1 = proxy.fetchData("key1");
        System.out.println("Data 1: " + data1);
        
        // ✅ Second call - from cache
        String data2 = proxy.fetchData("key1");
        System.out.println("Data 2: " + data2);
        
        // ✅ Async update
        proxy.updateData("key1", "new value");
        
        Thread.sleep(1000);
        proxy.shutdown();
        
        // ✅ Benefits:
        // 1. Virtual proxy - lazy loading
        // 2. Caching with TTL
        // 3. Circuit breaker - handles failures
        // 4. Async operations - non-blocking
    }
}

