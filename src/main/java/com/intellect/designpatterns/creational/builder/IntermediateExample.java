package com.intellect.designpatterns.creational.builder;

import java.util.ArrayList;
import java.util.List;

/**
 * INTERMEDIATE EXAMPLE: Builder Pattern with Validation and Fluent Interface
 * 
 * Real-world scenario: HTTP Request Builder
 * - Complex object with many optional parameters
 * - Validation of required fields
 * - Fluent interface for method chaining
 * - Immutable result object
 * 
 * This demonstrates builder in a production scenario
 */
public class IntermediateExample {
    
    // Complex HTTP Request object
    static class HttpRequest {
        private final String method;        // Required
        private final String url;           // Required
        private final String body;          // Optional
        private final java.util.Map<String, String> headers;  // Optional
        private final int timeout;          // Optional (default: 30)
        private final boolean followRedirects;  // Optional (default: true)
        
        // Private constructor - only Builder can create
        private HttpRequest(Builder builder) {
            this.method = builder.method;
            this.url = builder.url;
            this.body = builder.body;
            this.headers = new java.util.HashMap<>(builder.headers);
            this.timeout = builder.timeout;
            this.followRedirects = builder.followRedirects;
        }
        
        // Getters
        public String getMethod() { return method; }
        public String getUrl() { return url; }
        public String getBody() { return body; }
        public java.util.Map<String, String> getHeaders() { return new java.util.HashMap<>(headers); }
        public int getTimeout() { return timeout; }
        public boolean isFollowRedirects() { return followRedirects; }
        
        @Override
        public String toString() {
            return String.format("HttpRequest{method='%s', url='%s', headers=%d, timeout=%d}", 
                method, url, headers.size(), timeout);
        }
    }
    
    // ✅ Builder with fluent interface
    static class HttpRequestBuilder {
        // Required parameters
        private String method;
        private String url;
        
        // Optional parameters with defaults
        private String body = null;
        private java.util.Map<String, String> headers = new java.util.HashMap<>();
        private int timeout = 30;
        private boolean followRedirects = true;
        
        // ✅ Fluent interface methods
        public HttpRequestBuilder method(String method) {
            this.method = method.toUpperCase();
            return this;
        }
        
        public HttpRequestBuilder url(String url) {
            this.url = url;
            return this;
        }
        
        public HttpRequestBuilder body(String body) {
            this.body = body;
            return this;
        }
        
        public HttpRequestBuilder header(String key, String value) {
            this.headers.put(key, value);
            return this;
        }
        
        public HttpRequestBuilder timeout(int timeout) {
            this.timeout = timeout;
            return this;
        }
        
        public HttpRequestBuilder followRedirects(boolean follow) {
            this.followRedirects = follow;
            return this;
        }
        
        // ✅ Build method with validation
        public HttpRequest build() {
            // Validate required fields
            if (method == null || method.isEmpty()) {
                throw new IllegalStateException("Method is required");
            }
            if (url == null || url.isEmpty()) {
                throw new IllegalStateException("URL is required");
            }
            
            // Validate method
            List<String> validMethods = List.of("GET", "POST", "PUT", "DELETE", "PATCH");
            if (!validMethods.contains(method)) {
                throw new IllegalArgumentException("Invalid HTTP method: " + method);
            }
            
            // Validate timeout
            if (timeout < 0) {
                throw new IllegalArgumentException("Timeout must be non-negative");
            }
            
            return new HttpRequest(this);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Builder: HTTP Request ===");
        
        // ✅ Fluent interface - self-documenting
        HttpRequest request1 = new HttpRequestBuilder()
            .method("GET")
            .url("https://api.example.com/users")
            .header("Authorization", "Bearer token123")
            .header("Accept", "application/json")
            .timeout(60)
            .followRedirects(true)
            .build();
        
        System.out.println("Request 1: " + request1);
        
        // POST request with body
        HttpRequest request2 = new HttpRequestBuilder()
            .method("POST")
            .url("https://api.example.com/users")
            .header("Content-Type", "application/json")
            .body("{\"name\":\"John\",\"email\":\"john@example.com\"}")
            .timeout(30)
            .build();
        
        System.out.println("Request 2: " + request2);
        
        // ✅ Benefits:
        // 1. Self-documenting code
        // 2. Flexible - can set any combination
        // 3. Validation in build() method
        // 4. Immutable result object
        // 5. Fluent interface is elegant
    }
}

