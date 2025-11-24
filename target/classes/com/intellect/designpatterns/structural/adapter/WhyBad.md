# Why Direct Integration of Incompatible Interfaces is Bad

## 🚫 Core Problems

### 1. **Can't Use Incompatible Classes**
- **Problem**: Client expects different interface than what's available
- **Impact**: Can't use existing classes
- **Example**: Client expects JSON, but only XML parser available

### 2. **Modifying Existing Code**
- **Problem**: Must modify existing classes to match interface
- **Impact**: Breaks existing code, violates Open/Closed
- **Example**: Changing legacy system interface breaks other code

### 3. **Code Duplication**
- **Problem**: Rewrite functionality to match interface
- **Impact**: Duplicate code, maintenance issues
- **Example**: Rewriting XML parser as JSON parser

### 4. **Tight Coupling**
- **Problem**: Client depends on incompatible interface
- **Impact**: Hard to change, test, maintain
- **Example**: Client tightly coupled to specific interface

## ✅ How Adapter Solves These

1. **Interface Translation**: Converts incompatible interface
2. **No Modification**: Doesn't modify existing classes
3. **Reuse**: Reuses existing functionality
4. **Loose Coupling**: Client depends on target interface

## 🎯 When to Use Adapter

- ✅ Need to use existing class with incompatible interface
- ✅ Integrating third-party libraries
- ✅ Working with legacy code
- ✅ Want to reuse classes without modifying

## 📊 Comparison

### Without Adapter (Incompatible)
```java
// ❌ Can't use - incompatible interface
LegacySystem legacy = new LegacySystem();
// Client expects modern interface, but legacy has old interface
```

### With Adapter (Compatible)
```java
// ✅ Adapter makes it work
ModernInterface adapter = new LegacyAdapter(legacy);
// Client can use modern interface
```

