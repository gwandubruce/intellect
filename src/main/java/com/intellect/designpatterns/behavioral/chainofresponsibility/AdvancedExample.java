package com.intellect.designpatterns.behavioral.chainofresponsibility;

import java.util.*;
import java.util.function.Predicate;

/**
 * ADVANCED EXAMPLE: Chain of Responsibility with Dynamic Chain Building
 * 
 * Advanced scenario: Request processing pipeline
 * - Dynamic chain building based on configuration
 * - Handler priority and ordering
 * - Conditional chain execution
 * - Handler statistics and monitoring
 * 
 * This demonstrates advanced chain of responsibility patterns
 */
public class AdvancedExample {
    
    // Request
    static class HttpRequest {
        private String method;
        private String path;
        private Map<String, String> headers;
        private String body;
        private String clientIp;
        
        public HttpRequest(String method, String path, String clientIp) {
            this.method = method;
            this.path = path;
            this.clientIp = clientIp;
            this.headers = new HashMap<>();
            this.body = "";
        }
        
        public String getMethod() { return method; }
        public String getPath() { return path; }
        public String getClientIp() { return clientIp; }
        public Map<String, String> getHeaders() { return headers; }
    }
    
    // Handler interface
    interface RequestHandler {
        void handle(HttpRequest request, RequestContext context);
        boolean canHandle(HttpRequest request);
        int getPriority();  // Lower priority = handled first
        String getName();
    }
    
    // Context for passing data through chain
    static class RequestContext {
        private Map<String, Object> attributes = new HashMap<>();
        private boolean shouldContinue = true;
        
        public void setAttribute(String key, Object value) {
            attributes.put(key, value);
        }
        
        public Object getAttribute(String key) {
            return attributes.get(key);
        }
        
        public void stopProcessing() {
            shouldContinue = false;
        }
        
        public boolean shouldContinue() {
            return shouldContinue;
        }
    }
    
    // Concrete handlers
    static class AuthenticationHandler implements RequestHandler {
        @Override
        public void handle(HttpRequest request, RequestContext context) {
            System.out.println("[AUTH] Authenticating request from " + request.getClientIp());
            String token = request.getHeaders().get("Authorization");
            if (token == null || !token.startsWith("Bearer ")) {
                context.stopProcessing();
                context.setAttribute("error", "Unauthorized");
                return;
            }
            context.setAttribute("user", "authenticated-user");
        }
        
        @Override
        public boolean canHandle(HttpRequest request) {
            return true;  // All requests need authentication
        }
        
        @Override
        public int getPriority() {
            return 1;  // High priority - handle first
        }
        
        @Override
        public String getName() {
            return "Authentication";
        }
    }
    
    static class RateLimitingHandler implements RequestHandler {
        private final Map<String, Integer> requestCounts = new HashMap<>();
        
        @Override
        public void handle(HttpRequest request, RequestContext context) {
            String ip = request.getClientIp();
            int count = requestCounts.getOrDefault(ip, 0);
            if (count >= 100) {
                context.stopProcessing();
                context.setAttribute("error", "Rate limit exceeded");
                return;
            }
            requestCounts.put(ip, count + 1);
            System.out.println("[RATE_LIMIT] Request count for " + ip + ": " + (count + 1));
        }
        
        @Override
        public boolean canHandle(HttpRequest request) {
            return true;
        }
        
        @Override
        public int getPriority() {
            return 2;
        }
        
        @Override
        public String getName() {
            return "RateLimiting";
        }
    }
    
    static class LoggingHandler implements RequestHandler {
        @Override
        public void handle(HttpRequest request, RequestContext context) {
            System.out.println("[LOG] " + request.getMethod() + " " + request.getPath() + 
                             " from " + request.getClientIp());
        }
        
        @Override
        public boolean canHandle(HttpRequest request) {
            return true;
        }
        
        @Override
        public int getPriority() {
            return 10;  // Low priority - handle last
        }
        
        @Override
        public String getName() {
            return "Logging";
        }
    }
    
    // ✅ Chain manager with dynamic building
    static class RequestProcessor {
        private List<RequestHandler> handlers = new ArrayList<>();
        
        public void addHandler(RequestHandler handler) {
            handlers.add(handler);
            // Sort by priority
            handlers.sort(Comparator.comparingInt(RequestHandler::getPriority));
        }
        
        public void process(HttpRequest request) {
            RequestContext context = new RequestContext();
            
            for (RequestHandler handler : handlers) {
                if (!context.shouldContinue()) {
                    break;
                }
                
                if (handler.canHandle(request)) {
                    handler.handle(request, context);
                }
            }
            
            if (context.getAttribute("error") != null) {
                System.out.println("Request failed: " + context.getAttribute("error"));
            } else {
                System.out.println("Request processed successfully");
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Chain of Responsibility: Request Pipeline ===");
        
        RequestProcessor processor = new RequestProcessor();
        
        // ✅ Dynamic chain building
        processor.addHandler(new AuthenticationHandler());
        processor.addHandler(new RateLimitingHandler());
        processor.addHandler(new LoggingHandler());
        
        // Process requests
        HttpRequest request1 = new HttpRequest("GET", "/api/users", "192.168.1.1");
        request1.getHeaders().put("Authorization", "Bearer token123");
        processor.process(request1);
        
        System.out.println("\n--- Request without Auth ---");
        HttpRequest request2 = new HttpRequest("GET", "/api/users", "192.168.1.2");
        processor.process(request2);
        
        // ✅ Benefits:
        // 1. Dynamic chain - add/remove handlers
        // 2. Priority-based ordering
        // 3. Conditional execution - can stop chain
        // 4. Flexible - build chain at runtime
    }
}

