# RabbitMQ Advanced Topics

## Overview

Advanced RabbitMQ concepts and patterns for production systems.

## Topics Covered

### 1. Advanced Producer
- Exchange types (Direct, Topic, Fanout, Headers)
- Routing keys and bindings
- Publisher confirms
- Message properties (TTL, priority, persistence)

### 2. Advanced Consumer
- Queue declaration and properties
- Queue bindings
- Manual acknowledgment
- Prefetch (QoS)
- Message rejection strategies
- Multiple consumers

### 3. Dead Letter Exchange
- DLX setup and configuration
- Message TTL
- Queue TTL
- Max queue length
- Error classification
- Message enrichment

### 4. Transactions
- Transactional publishing
- Publisher confirms (recommended)
- Async publisher confirms
- Transactional consumption

### 5. Clustering
- Cluster setup
- Mirrored queues
- High availability
- Disk vs RAM nodes
- Load balancing

### 6. Performance Tuning
- Connection pooling
- Channel reuse
- Prefetch tuning
- Message persistence strategy
- Queue configuration
- Batch publishing

### 7. Anti-Patterns
- Common mistakes
- What to avoid
- Best practices

## Key Concepts

### Exchange Types

**Direct**:
- Exact routing key match
- Point-to-point messaging
- One routing key → one queue

**Topic**:
- Pattern matching (*, #)
- Flexible routing
- Multiple queues can match

**Fanout**:
- Broadcast to all queues
- Routing key ignored
- Pub/Sub pattern

**Headers**:
- Header-based routing
- Complex routing logic
- Not just routing key

### Queue Properties

- **durable**: Survives broker restart
- **exclusive**: Only this connection
- **autoDelete**: Delete when unused
- **arguments**: Additional properties (TTL, DLX, etc.)

### Acknowledgment

- **Manual**: Ack after processing (recommended)
- **Auto**: Ack on delivery (risky)
- **Nack**: Reject message (with requeue option)

### Prefetch (QoS)

- Control unacked messages
- Fair distribution
- Prevent consumer overload
- Balance throughput and latency

## Best Practices

1. **Producer**:
   - Use appropriate exchange type
   - Enable publisher confirms
   - Use persistent messages for critical data
   - Set appropriate TTL

2. **Consumer**:
   - Use manual acknowledgment
   - Set appropriate prefetch
   - Handle errors properly
   - Use multiple consumers for load balancing

3. **Infrastructure**:
   - Use cluster for production
   - Mirror critical queues
   - Configure DLX
   - Use load balancer

4. **Error Handling**:
   - Always configure DLX
   - Limit retry attempts
   - Enrich DLQ messages
   - Monitor DLQ

## Related Topics

- Message Broker Fundamentals
- Kafka Advanced Topics
- Spring Boot Integration
- Real-World Scenarios
- Anti-Patterns

