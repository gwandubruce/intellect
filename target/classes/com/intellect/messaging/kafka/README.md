# Kafka Advanced Topics

## Overview

Advanced Kafka concepts and patterns for production systems.

## Topics Covered

### 1. Advanced Producer
- Partition keys and ordering
- Custom partitioners
- Idempotent producers
- Batching and compression
- Callbacks and error handling
- Transactions

### 2. Advanced Consumer
- Consumer groups
- Offset management
- Rebalancing
- Commit strategies
- Prefetch and backpressure
- Multi-threaded consumers

### 3. Transactions
- Exactly-once semantics
- Transactional producers
- Transactional consumers
- Read-committed isolation
- Atomic operations

### 4. Kafka Streams
- Stream processing
- KStream vs KTable
- Transformations
- Windowing
- State stores
- Exactly-once processing

### 5. Schema Registry
- Avro schemas
- Schema evolution
- Compatibility modes
- Schema Registry integration

### 6. Dead Letter Queue
- Error handling
- Retry logic
- Message enrichment
- DLQ patterns

### 7. Performance Tuning
- Producer tuning
- Consumer tuning
- Partitioning strategy
- Compression strategy
- Replication factor

### 8. Anti-Patterns
- Common mistakes
- What to avoid
- Best practices

## Key Concepts

### Partitions
- Divide topic into multiple partitions
- Enable parallelism
- Partition key determines partition
- Same key → same partition → ordering

### Consumer Groups
- Multiple consumers share partitions
- Each partition consumed by one consumer
- Rebalancing when consumers join/leave

### Offset Management
- Track which messages have been read
- Manual commit: Control when to commit
- Auto commit: Automatic commits
- Commit after processing (at-least-once)

### Exactly-Once Semantics
- Each message processed exactly once
- Requires transactions
- Read-committed isolation
- Idempotent producer

## Best Practices

1. **Producer**:
   - Always use partition keys for ordering
   - Enable idempotence
   - Use batching for throughput
   - Handle errors with callbacks

2. **Consumer**:
   - Use manual commit for critical processing
   - Handle rebalancing properly
   - Use appropriate prefetch settings
   - Monitor consumer lag

3. **Topics**:
   - Use 2-3x consumer count partitions
   - Replication factor of 3
   - Appropriate retention policy

4. **Error Handling**:
   - Always have a DLQ
   - Retry transient failures
   - Enrich DLQ messages
   - Monitor failures

## Related Topics

- Message Broker Fundamentals
- RabbitMQ Advanced Topics
- Spring Boot Integration
- Real-World Scenarios
- Anti-Patterns

