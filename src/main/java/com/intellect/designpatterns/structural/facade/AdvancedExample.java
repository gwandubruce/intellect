package com.intellect.designpatterns.structural.facade;

import java.util.*;

/**
 * ADVANCED EXAMPLE: Facade with Caching and Circuit Breaker
 * 
 * Advanced scenario: Microservices API Gateway
 * - Multiple microservices behind facade
 * - Caching layer
 * - Circuit breaker pattern
 * - Request routing and load balancing
 * 
 * This demonstrates advanced facade patterns
 */
public class AdvancedExample {
    
    // Microservices
    interface UserService {
        Map<String, Object> getUser(String userId);
    }
    
    interface OrderService {
        List<Map<String, Object>> getOrders(String userId);
    }
    
    interface ProductService {
        Map<String, Object> getProduct(String productId);
    }
    
    // Concrete services
    static class UserServiceImpl implements UserService {
        @Override
        public Map<String, Object> getUser(String userId) {
            System.out.println("UserService: Fetching user " + userId);
            return Map.of("id", userId, "name", "John Doe", "email", "john@example.com");
        }
    }
    
    static class OrderServiceImpl implements OrderService {
        @Override
        public List<Map<String, Object>> getOrders(String userId) {
            System.out.println("OrderService: Fetching orders for user " + userId);
            return List.of(
                Map.of("id", "ORD-1", "total", 100.0),
                Map.of("id", "ORD-2", "total", 200.0)
            );
        }
    }
    
    static class ProductServiceImpl implements ProductService {
        @Override
        public Map<String, Object> getProduct(String productId) {
            System.out.println("ProductService: Fetching product " + productId);
            return Map.of("id", productId, "name", "Product", "price", 50.0);
        }
    }
    
    // ✅ Advanced Facade with caching and circuit breaker
    static class APIGatewayFacade {
        private final UserService userService;
        private final OrderService orderService;
        private final ProductService productService;
        private final Map<String, Object> cache = new HashMap<>();
        private final Map<String, Integer> failureCount = new HashMap<>();
        private static final int FAILURE_THRESHOLD = 3;
        
        public APIGatewayFacade() {
            this.userService = new UserServiceImpl();
            this.orderService = new OrderServiceImpl();
            this.productService = new ProductServiceImpl();
        }
        
        // ✅ Facade method with caching
        public Map<String, Object> getUserProfile(String userId) {
            String cacheKey = "user:" + userId;
            
            // Check cache
            if (cache.containsKey(cacheKey)) {
                System.out.println("Cache hit for user: " + userId);
                return (Map<String, Object>) cache.get(cacheKey);
            }
            
            // Check circuit breaker
            if (isCircuitOpen("userService")) {
                System.out.println("Circuit breaker open for UserService");
                return Map.of("error", "Service unavailable");
            }
            
            try {
                Map<String, Object> user = userService.getUser(userId);
                List<Map<String, Object>> orders = orderService.getOrders(userId);
                
                Map<String, Object> profile = new HashMap<>(user);
                profile.put("orders", orders);
                
                // Cache result
                cache.put(cacheKey, profile);
                resetFailureCount("userService");
                
                return profile;
            } catch (Exception e) {
                recordFailure("userService");
                throw e;
            }
        }
        
        private boolean isCircuitOpen(String service) {
            return failureCount.getOrDefault(service, 0) >= FAILURE_THRESHOLD;
        }
        
        private void recordFailure(String service) {
            failureCount.put(service, failureCount.getOrDefault(service, 0) + 1);
        }
        
        private void resetFailureCount(String service) {
            failureCount.put(service, 0);
        }
        
        public void clearCache() {
            cache.clear();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Facade: API Gateway ===");
        
        APIGatewayFacade gateway = new APIGatewayFacade();
        
        // ✅ Simple interface to complex microservices
        Map<String, Object> profile = gateway.getUserProfile("user-123");
        System.out.println("Profile: " + profile);
        
        // Second call - from cache
        Map<String, Object> profile2 = gateway.getUserProfile("user-123");
        System.out.println("Profile (cached): " + profile2);
        
        // ✅ Benefits:
        // 1. Simple interface - hides microservices complexity
        // 2. Caching - improves performance
        // 3. Circuit breaker - handles failures
        // 4. Unified API - single entry point
    }
}

