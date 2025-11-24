# System Design Patterns - Easy Memory Guide

A comprehensive guide to system design patterns with memory aids, examples, and anti-patterns.

## 📚 Pattern Categories

### 1. Architecture Patterns

#### Layered Architecture
**Memory Aid**: "Building Floors" - Each floor has a specific purpose

- **Pattern**: Organize system into layers (Presentation → Business → Data Access → Database)
- **When to Use**: Traditional web applications, CRUD apps
- **Anti-Patterns**: Skipping layers, circular dependencies
- **See**: `LayeredArchitecturePattern.java`

#### Microservices
**Memory Aid**: "Specialized Shops" - Each shop does one thing well

- **Pattern**: Break application into small, independent services
- **When to Use**: Large applications, need independent scaling, multiple teams
- **Anti-Patterns**: Distributed monolith, nanoservices, chatty services
- **See**: `MicroservicesPattern.java`

### 2. Communication Patterns

#### Event-Driven Architecture
**Memory Aid**: "Newspaper Subscription" - Publisher publishes, subscribers receive

- **Pattern**: Services communicate through events (asynchronous)
- **When to Use**: Need loose coupling, asynchronous processing, multiple consumers
- **Anti-Patterns**: Synchronous events, lost events, ordering issues
- **See**: `EventDrivenPattern.java`

#### API Gateway
**Memory Aid**: "Reception Desk" - Single entry point, routes to different departments

- **Pattern**: Single entry point for all client requests
- **When to Use**: Microservices, need unified API, authentication/authorization
- **Anti-Patterns**: Gateway doing business logic, single point of failure

#### Service Mesh
**Memory Aid**: "Traffic Control" - Manages communication between services

- **Pattern**: Infrastructure layer for service-to-service communication
- **When to Use**: Complex microservices, need observability, security

### 3. Data Patterns

#### CQRS (Command Query Responsibility Segregation)
**Memory Aid**: "Separate Doors" - Different doors for entering (write) and exiting (read)

- **Pattern**: Separate read and write operations
- **When to Use**: High read/write ratio, need to optimize differently
- **Anti-Patterns**: Commands returning data, queries modifying data
- **See**: `CQRSPattern.java`

#### Database Sharding
**Memory Aid**: "Library Sections" - Books divided into sections for easier access

- **Pattern**: Split database into smaller, manageable pieces
- **When to Use**: Large datasets, need horizontal scaling
- **Anti-Patterns**: Poor sharding key, cross-shard queries

#### Read Replicas
**Memory Aid**: "Book Copies" - Multiple copies for reading, one original for writing

- **Pattern**: Replicate database for read operations
- **When to Use**: Read-heavy workloads, need to scale reads
- **Anti-Patterns**: Reading from master, replication lag issues

### 4. Resilience Patterns

#### Circuit Breaker
**Memory Aid**: "Electrical Circuit Breaker" - Prevents overload, trips when too much current

- **Pattern**: Prevents cascading failures by stopping calls to failing services
- **When to Use**: External service calls, network calls
- **Anti-Patterns**: No circuit breaker, wrong thresholds
- **See**: `CircuitBreakerPattern.java`

#### Retry Pattern
**Memory Aid**: "Try Again" - Retry failed operations with backoff

- **Pattern**: Automatically retry failed operations
- **When to Use**: Transient failures, network issues
- **Anti-Patterns**: Infinite retries, no backoff, retrying non-retryable errors

#### Bulkhead Pattern
**Memory Aid**: "Ship Compartments" - Isolate failures to prevent sinking

- **Pattern**: Isolate resources to prevent cascading failures
- **When to Use**: Need fault isolation, resource management
- **Anti-Patterns**: Shared resources, no isolation

#### Timeout Pattern
**Memory Aid**: "Stopwatch" - Don't wait forever

- **Pattern**: Set maximum time to wait for operation
- **When to Use**: External calls, long-running operations
- **Anti-Patterns**: No timeout, timeout too long/short

### 5. Scalability Patterns

#### Load Balancer
**Memory Aid**: "Traffic Director" - Distributes traffic evenly

- **Pattern**: Distribute requests across multiple servers
- **When to Use**: High traffic, need high availability
- **Anti-Patterns**: Single load balancer, sticky sessions issues

#### Caching
**Memory Aid**: "Quick Access Drawer" - Store frequently used items nearby

- **Pattern**: Store frequently accessed data in fast storage
- **When to Use**: Repeated queries, expensive computations
- **Anti-Patterns**: No caching, cache invalidation issues, cache stampede

#### Message Queue
**Memory Aid**: "Post Office" - Messages wait in queue for delivery

- **Pattern**: Asynchronous message processing
- **When to Use**: Async processing, decoupling, buffering
- **Anti-Patterns**: Using database as queue, no message ordering

### 6. Security Patterns

#### API Gateway Authentication
**Memory Aid**: "Security Checkpoint" - Check credentials at entry

- **Pattern**: Centralized authentication at gateway
- **When to Use**: Multiple services, need unified auth
- **Anti-Patterns**: No authentication, authentication in each service

#### Rate Limiting
**Memory Aid**: "Speed Limit" - Limit requests per time period

- **Pattern**: Limit number of requests from client
- **When to Use**: Prevent abuse, ensure fair usage
- **Anti-Patterns**: No rate limiting, wrong limits

## 🎯 Quick Reference

### Pattern Selection Guide

| Need | Pattern |
|------|---------|
| Organize code | Layered Architecture |
| Independent services | Microservices |
| Async communication | Event-Driven |
| Separate read/write | CQRS |
| Prevent failures | Circuit Breaker |
| Scale horizontally | Load Balancer, Sharding |
| Fast reads | Caching, Read Replicas |
| Handle failures | Retry, Timeout, Bulkhead |

### Memory Aids Summary

- **Layered Architecture**: Building Floors
- **Microservices**: Specialized Shops
- **Event-Driven**: Newspaper Subscription
- **CQRS**: Separate Doors
- **Circuit Breaker**: Electrical Circuit Breaker
- **Load Balancer**: Traffic Director
- **Caching**: Quick Access Drawer
- **Message Queue**: Post Office
- **Sharding**: Library Sections
- **Read Replicas**: Book Copies

## ✅ Best Practices

1. **Start Simple**: Don't over-engineer
2. **Measure First**: Profile before optimizing
3. **Use Patterns Appropriately**: Not every pattern fits every situation
4. **Consider Trade-offs**: Every pattern has pros and cons
5. **Document Decisions**: Why you chose a pattern
6. **Refactor Incrementally**: Don't rewrite everything at once

## ❌ Common Mistakes

1. **Over-engineering**: Using patterns when not needed
2. **Under-engineering**: Not using patterns when needed
3. **Wrong Pattern**: Using pattern that doesn't fit
4. **Ignoring Trade-offs**: Not considering downsides
5. **No Monitoring**: Not measuring pattern effectiveness
6. **Copy-Paste**: Using pattern without understanding

## 📖 Related Topics

- System Design Anti-Patterns
- Design Patterns (GoF)
- SOLID Principles
- Clean Architecture
- Domain-Driven Design

