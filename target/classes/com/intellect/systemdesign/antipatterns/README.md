# System Design Anti-Patterns

Common mistakes in system design and architecture that lead to unmaintainable, unscalable, and insecure systems.

## 📚 Categories

### 1. Architecture Anti-Patterns
- **Big Ball of Mud**: No recognizable structure
- **God Service**: Service does everything
- **Spaghetti Architecture**: Circular dependencies
- **Monolithic Mess**: Everything in one application
- **Shared Database**: Multiple services share database
- **God Controller**: Controller handles too much
- **Copy-Paste Programming**: Code duplication
- **Hardcoded Configuration**: Magic values everywhere

**See**: `ArchitectureAntiPatterns.java`

### 2. Scalability Anti-Patterns
- **Database as Queue**: Using database tables as queues
- **N+1 Query Problem**: Executing N+1 queries instead of one
- **Synchronous Blocking**: Blocking calls that wait
- **No Caching**: Repeated database queries
- **In-Memory State**: Can't scale horizontally
- **Single Point of Failure**: No redundancy
- **Tight Coupling**: Direct service dependencies
- **No Rate Limiting**: Resource exhaustion
- **Synchronous File I/O**: Blocking operations
- **No Connection Pooling**: Connection overhead

**See**: `ScalabilityAntiPatterns.java`

### 3. Security Anti-Patterns
- **SQL Injection**: String concatenation in SQL
- **Hardcoded Secrets**: Secrets in source code
- **No Input Validation**: Unvalidated user input
- **Weak Authentication**: No password policies
- **IDOR**: No authorization checks
- **Sensitive Data in Logs**: Logging passwords/CCs
- **No HTTPS**: Unencrypted communication
- **Weak Encryption**: Deprecated algorithms
- **No Rate Limiting**: Brute force vulnerability
- **Exposed Error Messages**: Information disclosure

**See**: `SecurityAntiPatterns.java`

### 4. Performance Anti-Patterns
- **Memory Leaks**: Objects not garbage collected
- **String Concatenation in Loops**: O(n²) complexity
- **Eager Loading**: Loading everything upfront
- **Over-Synchronization**: Unnecessary locking
- **Object Creation in Loops**: High allocation
- **No Connection Pooling**: Connection overhead
- **Blocking I/O**: Thread blocking
- **Inefficient Collections**: Wrong data structure
- **No Caching**: Repeated computations
- **Premature Optimization**: Optimizing without measuring

**See**: `PerformanceAntiPatterns.java`

### 5. Real-World Bad Systems
- **E-Commerce System from Hell**: Everything wrong
- **Microservice Monolith**: Fake microservices
- **It Works on My Machine**: No configuration
- **Copy-Paste Architecture**: Code duplication
- **Performance Through Obscurity**: Over-optimization
- **Security Through Obscurity**: Fake security

**See**: `RealWorldBadSystems.java`

## 🎯 How to Identify Anti-Patterns

### Code Smells
- Classes with 1000+ lines
- Methods with 100+ lines
- Circular dependencies
- High coupling, low cohesion
- Code duplication
- Magic numbers/strings

### Architecture Issues
- Can't deploy independently
- One change requires full deployment
- Long deployment times
- Can't scale components independently

### Performance Issues
- Response time increases with load
- Throughput plateaus early
- Resource utilization spikes
- Memory leaks
- High database load

### Security Issues
- Secrets in code
- No input validation
- SQL injection vulnerabilities
- Weak authentication
- No authorization checks

## ✅ Solutions

### Architecture
1. Apply SOLID principles
2. Use Domain-Driven Design
3. Implement proper layering
4. Use dependency injection
5. Extract services and modules
6. Implement proper boundaries

### Scalability
1. Use proper message queues
2. Implement caching strategies
3. Use async/await patterns
4. Use connection pooling
5. Use external state stores
6. Add redundancy and failover
7. Implement rate limiting
8. Optimize database queries

### Security
1. Always use parameterized queries
2. Store secrets in environment variables
3. Validate all input
4. Use strong password hashing
5. Implement proper authorization
6. Never log sensitive data
7. Always use HTTPS
8. Use strong encryption
9. Implement rate limiting
10. Return generic error messages

### Performance
1. Measure first, optimize later
2. Use profiling tools
3. Optimize bottlenecks only
4. Use appropriate data structures
5. Avoid premature optimization
6. Cache frequently accessed data
7. Minimize object creation
8. Use async I/O

## 📊 Common Themes

Bad systems typically have:
1. No separation of concerns
2. Tight coupling
3. No error handling
4. Security vulnerabilities
5. Performance issues
6. Hardcoded values
7. No testing
8. Poor documentation
9. Code duplication
10. No monitoring/logging

## 🚀 Best Practices

1. **Start Simple**: Don't over-engineer
2. **Measure**: Profile before optimizing
3. **Refactor**: Continuously improve code
4. **Test**: Write tests for critical paths
5. **Monitor**: Implement logging and monitoring
6. **Document**: Document design decisions
7. **Review**: Code reviews catch issues early
8. **Learn**: Study good architectures
9. **Iterate**: Improve incrementally
10. **Security First**: Security by design

## 📖 Related Topics

- Design Patterns (and their anti-patterns)
- SOLID Principles
- Clean Architecture
- Domain-Driven Design
- Microservices Architecture
- System Design Patterns

