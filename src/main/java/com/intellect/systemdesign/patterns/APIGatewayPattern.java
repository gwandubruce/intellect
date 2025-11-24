package com.intellect.systemdesign.patterns;

/**
 * API GATEWAY PATTERN
 * 
 * Memory Aid: "Reception Desk" - Single entry point, routes to different departments
 * 
 * Pattern: Single entry point for all client requests to microservices
 * 
 * Responsibilities:
 * 1. Request Routing - Route requests to appropriate services
 * 2. Authentication/Authorization - Centralized security
 * 3. Rate Limiting - Control request rate
 * 4. Load Balancing - Distribute load
 * 5. Request/Response Transformation - Adapt data formats
 * 6. Monitoring/Logging - Centralized observability
 */
public class APIGatewayPattern {
    
    /**
     * ✅ GOOD: API Gateway Implementation
     */
    static class GoodAPIGateway {
        
        public class APIGateway {
            private final AuthenticationService authService;
            private final RateLimiter rateLimiter;
            private final ServiceRouter serviceRouter;
            
            public Response handleRequest(Request request) {
                // ✅ GOOD: Centralized authentication
                if (!authService.authenticate(request.getToken())) {
                    return Response.unauthorized();
                }
                
                // ✅ GOOD: Centralized rate limiting
                if (!rateLimiter.allow(request.getClientId())) {
                    return Response.rateLimited();
                }
                
                // ✅ GOOD: Route to appropriate service
                String serviceName = determineService(request.getPath());
                return serviceRouter.route(serviceName, request);
            }
            
            private String determineService(String path) {
                if (path.startsWith("/users")) return "user-service";
                if (path.startsWith("/orders")) return "order-service";
                if (path.startsWith("/payments")) return "payment-service";
                return "unknown-service";
            }
        }
        
        // ✅ BENEFITS:
        // - Single entry point
        // - Centralized security
        // - Unified API
        // - Request routing
        // - Monitoring/logging
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No API Gateway
     */
    static class NoAPIGatewayAntiPattern {
        
        // ❌ BAD: Clients call services directly
        public class Client {
            public void makeRequest() {
                // ❌ BAD: Client needs to know all service endpoints
                userService.call("/users/123");
                orderService.call("/orders/456");
                paymentService.call("/payments/789");
                
                // ❌ PROBLEM:
                // - Client coupled to services
                // - No centralized authentication
                // - No rate limiting
                // - Hard to change services
            }
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Gateway Doing Business Logic
     */
    static class GatewayBusinessLogicAntiPattern {
        
        public class APIGateway {
            public Response handleRequest(Request request) {
                // ❌ BAD: Business logic in gateway
                if (request.getPath().equals("/users")) {
                    User user = userRepository.findById(request.getUserId());
                    if (user.getBalance() > 1000) {
                        user.setPremium(true);  // ❌ Business logic
                        userRepository.save(user);
                    }
                }
                
                // ❌ PROBLEM:
                // - Gateway should only route, not do business logic
                // - Business logic belongs in services
            }
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Single Point of Failure
     */
    static class SingleGatewayAntiPattern {
        
        // ❌ BAD: Only one gateway instance
        public class APIGateway {
            // ❌ PROBLEM: If gateway fails, entire system is down
        }
        
        // ✅ GOOD: Multiple gateway instances with load balancer
    }
    
    // Helper classes
    static class Request {
        String getToken() { return null; }
        String getPath() { return null; }
        String getClientId() { return null; }
        Long getUserId() { return null; }
    }
    static class Response {
        static Response unauthorized() { return null; }
        static Response rateLimited() { return null; }
    }
    static class AuthenticationService {
        boolean authenticate(String token) { return false; }
    }
    static class RateLimiter {
        boolean allow(String clientId) { return false; }
    }
    static class ServiceRouter {
        Response route(String service, Request req) { return null; }
    }
    static class UserService {
        void call(String path) {}
    }
    static class OrderService {
        void call(String path) {}
    }
    static class PaymentService {
        void call(String path) {}
    }
    static class User {
        double getBalance() { return 0; }
        void setPremium(boolean p) {}
    }
    static class UserRepository {
        User findById(Long id) { return null; }
        void save(User u) {}
    }
}

/**
 * KEY POINTS TO REMEMBER:
 * 
 * 1. Single entry point for all clients
 * 2. Routes requests to appropriate services
 * 3. Centralized authentication/authorization
 * 4. Rate limiting and throttling
 * 5. Request/response transformation
 * 6. Monitoring and logging
 * 
 * WHEN TO USE:
 * - Microservices architecture
 * - Need unified API
 * - Multiple clients (web, mobile, etc.)
 * - Need centralized security
 * - Need request routing
 * 
 * WHEN NOT TO USE:
 * - Simple monolithic application
 * - Single service
 * - Can't handle gateway overhead
 * 
 * COMMON MISTAKES:
 * 1. Gateway doing business logic
 * 2. Single gateway (no redundancy)
 * 3. No rate limiting
 * 4. No authentication
 * 5. Gateway becomes bottleneck
 */

