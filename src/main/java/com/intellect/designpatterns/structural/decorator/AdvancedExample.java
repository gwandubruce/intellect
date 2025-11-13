package com.intellect.designpatterns.structural.decorator;

import java.util.*;

/**
 * ADVANCED EXAMPLE: Decorator with Caching and Performance Monitoring
 * 
 * Advanced scenario: HTTP Client with decorators
 * - Base HTTP client
 * - Decorators for caching, logging, retry, timeout
 * - Decorator composition
 * - Performance monitoring
 * 
 * This demonstrates advanced decorator patterns
 */
public class AdvancedExample {
    
    // Component interface
    interface HttpClient {
        String get(String url);
        String post(String url, String body);
    }
    
    // Concrete component
    static class BasicHttpClient implements HttpClient {
        @Override
        public String get(String url) {
            System.out.println("HTTP GET: " + url);
            return "Response from " + url;
        }
        
        @Override
        public String post(String url, String body) {
            System.out.println("HTTP POST: " + url + " Body: " + body);
            return "Response from POST " + url;
        }
    }
    
    // ✅ Base decorator
    abstract static class HttpClientDecorator implements HttpClient {
        protected HttpClient client;
        
        public HttpClientDecorator(HttpClient client) {
            this.client = client;
        }
        
        @Override
        public String get(String url) {
            return client.get(url);
        }
        
        @Override
        public String post(String url, String body) {
            return client.post(url, body);
        }
    }
    
    // Caching decorator
    static class CachingDecorator extends HttpClientDecorator {
        private final Map<String, String> cache = new HashMap<>();
        
        public CachingDecorator(HttpClient client) {
            super(client);
        }
        
        @Override
        public String get(String url) {
            if (cache.containsKey(url)) {
                System.out.println("Cache hit for: " + url);
                return cache.get(url);
            }
            String response = client.get(url);
            cache.put(url, response);
            return response;
        }
    }
    
    // Logging decorator
    static class LoggingDecorator extends HttpClientDecorator {
        public LoggingDecorator(HttpClient client) {
            super(client);
        }
        
        @Override
        public String get(String url) {
            long startTime = System.currentTimeMillis();
            String response = client.get(url);
            long duration = System.currentTimeMillis() - startTime;
            System.out.println("Request to " + url + " took " + duration + "ms");
            return response;
        }
        
        @Override
        public String post(String url, String body) {
            System.out.println("Logging POST request to " + url);
            return client.post(url, body);
        }
    }
    
    // Retry decorator
    static class RetryDecorator extends HttpClientDecorator {
        private final int maxRetries;
        
        public RetryDecorator(HttpClient client, int maxRetries) {
            super(client);
            this.maxRetries = maxRetries;
        }
        
        @Override
        public String get(String url) {
            for (int i = 0; i < maxRetries; i++) {
                try {
                    return client.get(url);
                } catch (Exception e) {
                    if (i == maxRetries - 1) {
                        throw e;
                    }
                    System.out.println("Retry " + (i + 1) + " for " + url);
                }
            }
            return null;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Decorator: HTTP Client ===");
        
        // ✅ Compose decorators
        HttpClient client = new BasicHttpClient();
        client = new LoggingDecorator(client);
        client = new CachingDecorator(client);
        client = new RetryDecorator(client, 3);
        
        // First request - goes to server
        String response1 = client.get("https://api.example.com/users");
        System.out.println("Response 1: " + response1);
        
        // Second request - from cache
        String response2 = client.get("https://api.example.com/users");
        System.out.println("Response 2: " + response2);
        
        // ✅ Benefits:
        // 1. Composable decorators
        // 2. Add behavior dynamically
        // 3. No class explosion
        // 4. Flexible combinations
    }
}

