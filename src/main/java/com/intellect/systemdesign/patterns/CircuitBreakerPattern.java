package com.intellect.systemdesign.patterns;

/**
 * CIRCUIT BREAKER PATTERN
 * 
 * Memory Aid: "Electrical Circuit Breaker" - Prevents overload, trips when too much current
 * 
 * Pattern: Prevents cascading failures by stopping calls to failing services
 * 
 * States:
 * 1. CLOSED - Normal operation, calls pass through
 * 2. OPEN - Service failing, calls fail fast
 * 3. HALF_OPEN - Testing if service recovered
 * 
 * Benefits:
 * - Prevents cascading failures
 * - Fast failure (no waiting for timeout)
 * - Automatic recovery
 */
public class CircuitBreakerPattern {
    
    /**
     * ✅ GOOD: Circuit Breaker Implementation
     */
    static class GoodCircuitBreaker {
        
        public class PaymentService {
            private final CircuitBreaker circuitBreaker;
            private final PaymentClient paymentClient;
            
            public PaymentResult processPayment(PaymentRequest request) {
                // ✅ GOOD: Use circuit breaker
                return circuitBreaker.execute(() -> {
                    return paymentClient.processPayment(request);
                });
            }
        }
        
        public class CircuitBreaker {
            private State state = State.CLOSED;
            private int failureCount = 0;
            private long lastFailureTime = 0;
            private static final int FAILURE_THRESHOLD = 5;
            private static final long TIMEOUT = 60000; // 1 minute
            
            public <T> T execute(java.util.function.Supplier<T> operation) {
                if (state == State.OPEN) {
                    if (System.currentTimeMillis() - lastFailureTime > TIMEOUT) {
                        state = State.HALF_OPEN;  // Try again
                    } else {
                        throw new CircuitBreakerOpenException("Circuit breaker is OPEN");
                    }
                }
                
                try {
                    T result = operation.get();
                    onSuccess();
                    return result;
                } catch (Exception e) {
                    onFailure();
                    throw e;
                }
            }
            
            private void onSuccess() {
                failureCount = 0;
                if (state == State.HALF_OPEN) {
                    state = State.CLOSED;  // Service recovered
                }
            }
            
            private void onFailure() {
                failureCount++;
                lastFailureTime = System.currentTimeMillis();
                
                if (failureCount >= FAILURE_THRESHOLD) {
                    state = State.OPEN;  // Trip the circuit
                }
            }
            
            enum State {
                CLOSED,   // Normal operation
                OPEN,     // Failing, reject calls
                HALF_OPEN // Testing recovery
            }
        }
        
        // ✅ BENEFITS:
        // - Fast failure when service is down
        // - Prevents cascading failures
        // - Automatic recovery
        // - Reduces load on failing service
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Circuit Breaker
     */
    static class NoCircuitBreakerAntiPattern {
        
        public class OrderService {
            private final PaymentService paymentService;
            
            public void createOrder(Order order) {
                // ❌ BAD: No circuit breaker
                try {
                    paymentService.processPayment(order);  // Waits for timeout
                } catch (Exception e) {
                    // ❌ PROBLEM: Waits full timeout (30 seconds)
                    // ❌ PROBLEM: All requests wait, system becomes slow
                    // ❌ PROBLEM: Cascading failures
                }
            }
        }
        
        // ❌ PROBLEMS:
        // - Slow failure (waits for timeout)
        // - Cascading failures
        // - System becomes unresponsive
        // - No automatic recovery
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Circuit Breaker Never Opens
     */
    static class CircuitBreakerNeverOpensAntiPattern {
        
        public class CircuitBreaker {
            private int failureCount = 0;
            private static final int FAILURE_THRESHOLD = 1000;  // ❌ BAD: Too high
            
            // ❌ PROBLEM: Threshold too high, circuit never opens
            // System keeps trying even when service is clearly down
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Circuit Breaker Opens Too Quickly
     */
    static class CircuitBreakerOpensTooQuicklyAntiPattern {
        
        public class CircuitBreaker {
            private int failureCount = 0;
            private static final int FAILURE_THRESHOLD = 1;  // ❌ BAD: Too low
            
            // ❌ PROBLEM: Opens on first failure
            // Temporary network glitch trips circuit
            // Service is healthy but circuit is open
        }
    }
    
    // Helper classes
    static class PaymentRequest {}
    static class PaymentResult {}
    static class PaymentClient {
        PaymentResult processPayment(PaymentRequest r) { return null; }
    }
    static class Order {}
    static class PaymentService {
        void processPayment(Order o) {}
    }
    static class CircuitBreakerOpenException extends RuntimeException {
        CircuitBreakerOpenException(String msg) { super(msg); }
    }
}

/**
 * KEY POINTS TO REMEMBER:
 * 
 * 1. Three states: CLOSED, OPEN, HALF_OPEN
 * 2. Opens when failure threshold reached
 * 3. Fails fast when OPEN (no waiting)
 * 4. Automatically tries recovery (HALF_OPEN)
 * 5. Closes when service recovers
 * 
 * WHEN TO USE:
 * - Calling external services
 * - Network calls
 * - Services that might fail
 * - Need to prevent cascading failures
 * - Want fast failure
 * 
 * WHEN NOT TO USE:
 * - Internal method calls
 * - Operations that must always succeed
 * - Simple, reliable operations
 * 
 * COMMON MISTAKES:
 * 1. Not using circuit breaker for external calls
 * 2. Threshold too high or too low
 * 3. Not handling OPEN state properly
 * 4. Not implementing fallback
 * 5. Ignoring HALF_OPEN state
 */

