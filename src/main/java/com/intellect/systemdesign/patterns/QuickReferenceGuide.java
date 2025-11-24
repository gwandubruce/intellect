package com.intellect.systemdesign.patterns;

/**
 * SYSTEM DESIGN PATTERNS - QUICK REFERENCE GUIDE
 * 
 * Easy-to-remember guide for system design patterns
 * 
 * Use this as a cheat sheet for interviews and system design discussions
 */
public class QuickReferenceGuide {
    
    /**
     * ============================================
     * ARCHITECTURE PATTERNS
     * ============================================
     */
    
    /*
     * LAYERED ARCHITECTURE
     * Memory: "Building Floors"
     * When: Traditional web apps, CRUD apps
     * Layers: Presentation → Business → Data Access → Database
     * Anti-Pattern: Skipping layers, circular dependencies
     */
    
    /*
     * MICROSERVICES
     * Memory: "Specialized Shops"
     * When: Large apps, independent scaling, multiple teams
     * Key: Independent services, own database, API communication
     * Anti-Pattern: Distributed monolith, nanoservices, shared DB
     */
    
    /**
     * ============================================
     * COMMUNICATION PATTERNS
     * ============================================
     */
    
    /*
     * EVENT-DRIVEN
     * Memory: "Newspaper Subscription"
     * When: Loose coupling, async processing, multiple consumers
     * Key: Publisher → Event Broker → Consumers
     * Anti-Pattern: Synchronous events, lost events
     */
    
    /*
     * API GATEWAY
     * Memory: "Reception Desk"
     * When: Microservices, unified API, centralized auth
     * Key: Single entry point, routing, auth, rate limiting
     * Anti-Pattern: Business logic in gateway, single point of failure
     */
    
    /**
     * ============================================
     * DATA PATTERNS
     * ============================================
     */
    
    /*
     * CQRS (Command Query Responsibility Segregation)
     * Memory: "Separate Doors"
     * When: High read/write ratio, optimize differently
     * Key: Separate read/write models, commands vs queries
     * Anti-Pattern: Commands returning data, queries modifying data
     */
    
    /*
     * DATABASE SHARDING
     * Memory: "Library Sections"
     * When: Large datasets, horizontal scaling
     * Key: Split data by shard key, distribute across servers
     * Anti-Pattern: Poor shard key, cross-shard queries
     */
    
    /*
     * READ REPLICAS
     * Memory: "Book Copies"
     * When: Read-heavy workloads, scale reads
     * Key: Master for writes, replicas for reads
     * Anti-Pattern: Reading from master, replication lag
     */
    
    /**
     * ============================================
     * RESILIENCE PATTERNS
     * ============================================
     */
    
    /*
     * CIRCUIT BREAKER
     * Memory: "Electrical Circuit Breaker"
     * When: External services, network calls
     * States: CLOSED → OPEN → HALF_OPEN
     * Anti-Pattern: No circuit breaker, wrong thresholds
     */
    
    /*
     * RETRY PATTERN
     * Memory: "Try Again"
     * When: Transient failures, network issues
     * Key: Exponential backoff, max retries
     * Anti-Pattern: Infinite retries, no backoff
     */
    
    /*
     * BULKHEAD PATTERN
     * Memory: "Ship Compartments"
     * When: Fault isolation, resource management
     * Key: Isolate resources, prevent cascading failures
     * Anti-Pattern: Shared resources, no isolation
     */
    
    /*
     * TIMEOUT PATTERN
     * Memory: "Stopwatch"
     * When: External calls, long operations
     * Key: Set max wait time, fail fast
     * Anti-Pattern: No timeout, timeout too long/short
     */
    
    /**
     * ============================================
     * SCALABILITY PATTERNS
     * ============================================
     */
    
    /*
     * LOAD BALANCER
     * Memory: "Traffic Director"
     * When: High traffic, high availability
     * Strategies: Round-robin, least connections, IP hash
     * Anti-Pattern: Single load balancer, sticky session issues
     */
    
    /*
     * CACHING
     * Memory: "Quick Access Drawer"
     * When: Repeated queries, expensive computations
     * Strategies: Cache-aside, write-through, write-behind
     * Anti-Pattern: No invalidation, cache stampede, caching everything
     */
    
    /*
     * MESSAGE QUEUE
     * Memory: "Post Office"
     * When: Async processing, decoupling, buffering
     * Key: Producer → Queue → Consumer
     * Anti-Pattern: Database as queue, no ordering
     */
    
    /**
     * ============================================
     * PATTERN SELECTION GUIDE
     * ============================================
     */
    
    /*
     * Need to organize code?
     * → Layered Architecture
     * 
     * Need independent services?
     * → Microservices
     * 
     * Need async communication?
     * → Event-Driven Architecture
     * 
     * Need to separate read/write?
     * → CQRS
     * 
     * Need to prevent failures?
     * → Circuit Breaker
     * 
     * Need to scale horizontally?
     * → Load Balancer, Sharding
     * 
     * Need fast reads?
     * → Caching, Read Replicas
     * 
     * Need to handle failures?
     * → Retry, Timeout, Bulkhead
     */
    
    /**
     * ============================================
     * COMMON COMBINATIONS
     * ============================================
     */
    
    /*
     * Microservices + API Gateway
     * → Single entry point for multiple services
     * 
     * Microservices + Event-Driven
     * → Loose coupling between services
     * 
     * CQRS + Event Sourcing
     * → Separate read/write with event history
     * 
     * Load Balancer + Health Checks
     * → Distribute load, remove unhealthy instances
     * 
     * Caching + Cache Invalidation
     * → Fast reads, consistent data
     * 
     * Circuit Breaker + Retry
     * → Handle failures gracefully
     */
    
    /**
     * ============================================
     * ANTI-PATTERN CHECKLIST
     * ============================================
     */
    
    /*
     * Architecture:
     * ❌ Skipping layers
     * ❌ Circular dependencies
     * ❌ Shared database in microservices
     * ❌ Distributed monolith
     * 
     * Communication:
     * ❌ Synchronous events
     * ❌ Lost events
     * ❌ Business logic in gateway
     * 
     * Data:
     * ❌ Commands returning data
     * ❌ Queries modifying data
     * ❌ Poor shard key
     * 
     * Resilience:
     * ❌ No circuit breaker
     * ❌ Infinite retries
     * ❌ No timeout
     * 
     * Scalability:
     * ❌ No caching
     * ❌ Database as queue
     * ❌ Single load balancer
     */
    
    /**
     * ============================================
     * INTERVIEW TIPS
     * ============================================
     */
    
    /*
     * 1. Start with requirements
     * 2. Identify constraints (scale, latency, etc.)
     * 3. Choose appropriate patterns
     * 4. Explain trade-offs
     * 5. Discuss alternatives
     * 6. Mention anti-patterns to avoid
     * 7. Consider monitoring and observability
     */
    
    public static void main(String[] args) {
        System.out.println("=== System Design Patterns Quick Reference ===\n");
        System.out.println("Use this guide as a cheat sheet for:");
        System.out.println("1. System design interviews");
        System.out.println("2. Architecture discussions");
        System.out.println("3. Pattern selection");
        System.out.println("4. Anti-pattern identification");
    }
}

/**
 * MEMORY TECHNIQUES:
 * 
 * 1. Use Memory Aids: Each pattern has a simple analogy
 * 2. Group by Category: Architecture, Communication, Data, etc.
 * 3. Remember When to Use: Not every pattern fits every situation
 * 4. Know Anti-Patterns: What NOT to do is as important as what to do
 * 5. Practice: Draw diagrams, explain to others
 * 
 * STUDY PLAN:
 * 
 * Week 1: Architecture Patterns (Layered, Microservices)
 * Week 2: Communication Patterns (Event-Driven, API Gateway)
 * Week 3: Data Patterns (CQRS, Sharding, Read Replicas)
 * Week 4: Resilience Patterns (Circuit Breaker, Retry, Timeout)
 * Week 5: Scalability Patterns (Load Balancer, Caching, Message Queue)
 * Week 6: Review and Practice
 */

