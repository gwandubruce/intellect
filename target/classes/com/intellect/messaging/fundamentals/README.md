# Message Broker Fundamentals

## Overview

Core concepts and patterns for message brokers and asynchronous programming.

## Topics Covered

### 1. Message Broker Concepts
- **Producer**: Sends messages to broker
- **Consumer**: Receives messages from broker
- **Queue**: Point-to-point messaging (one consumer)
- **Topic**: Pub/Sub messaging (multiple consumers)
- **Exchange**: Routes messages (RabbitMQ)
- **Broker**: Central message handler

### 2. Async Programming Patterns
- **CompletableFuture**: Advanced async operations
- **Reactive Streams**: Backpressure handling
- **Non-blocking I/O**: Async I/O operations
- **Virtual Threads**: Lightweight threads (Java 21+)
- **Error Handling**: Async error propagation
- **Testing**: Testing async code

## Key Concepts

### Queue vs Topic

**Queue (Point-to-Point)**:
- One message → one consumer
- Used for task distribution
- Messages removed after consumption
- Example: Order processing queue

**Topic (Pub/Sub)**:
- One message → multiple consumers
- Used for event notifications
- Messages broadcast to all subscribers
- Example: Order created event

### Exchange Types (RabbitMQ)

1. **Direct**: Routes based on exact routing key match
2. **Topic**: Routes based on pattern matching (e.g., "order.*")
3. **Fanout**: Routes to all bound queues
4. **Headers**: Routes based on message headers

## Async Programming Patterns

### CompletableFuture Patterns

- **Chaining**: `thenApply`, `thenCompose`
- **Parallel**: `allOf`, `anyOf`
- **Combining**: `thenCombine`
- **Error Handling**: `handle`, `exceptionally`
- **Timeout**: `orTimeout`

### Backpressure Strategies

1. **Buffer**: Store items (memory risk)
2. **Drop**: Drop items when buffer full
3. **Latest**: Keep only latest item
4. **Error**: Signal error when buffer full

## When to Use

### Message Brokers
- Decouple services
- Handle high message volumes  // handle high message volumes
- Asynchronous processing  // async processing
- Event-driven architecture // event-driven
- Task distribution// task distribution

### Async Programming
- Long-running operations
- I/O-bound tasks
- Parallel processing
- Non-blocking operations
- High-throughput streams

## Best Practices

1. **Message Brokers**:
   - Use queues for task distribution
   - Use topics for event notifications
   - Handle message failures
   - Implement idempotency
   - Monitor message queues

2. **Async Programming**:
   - Always handle errors
   - Use timeouts
   - Don't block async operations
   - Use appropriate thread pools
   - Monitor async operations

## Related Topics

- Kafka Advanced Topics
- RabbitMQ Advanced Topics
- Spring Boot Integration
- Real-World Scenarios
- Anti-Patterns

