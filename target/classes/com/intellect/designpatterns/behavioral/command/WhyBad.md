# Why Direct Method Calls are Bad (When Command is Needed)

## 🚫 Core Problems

### 1. **No Undo/Redo Support**
- **Problem**: Can't undo operations
- **Impact**: No way to reverse actions
- **Example**: Can't undo text deletion

### 2. **Can't Queue Operations**
- **Problem**: Operations execute immediately
- **Impact**: Can't schedule or batch operations
- **Example**: Can't queue database operations

### 3. **No Operation Logging**
- **Problem**: Can't track operations
- **Impact**: No audit trail
- **Example**: Can't log user actions

### 4. **Tight Coupling**
- **Problem**: Invoker directly calls receiver
- **Impact**: Hard to change, test, maintain
- **Example**: UI directly calls business logic

## ✅ How Command Solves These

1. **Undo/Redo**: Commands can be undone
2. **Queue**: Commands can be queued
3. **Logging**: Commands can be logged
4. **Decoupling**: Invoker doesn't know receiver

## 🎯 When to Use Command

- ✅ Need undo/redo
- ✅ Need to queue operations
- ✅ Need to log operations
- ✅ Need to parameterize with operations

## 📊 Comparison

### Without Command (Direct Call)
```java
// ❌ No undo, no queue, no logging
light.turnOn();
light.turnOff();
```

### With Command (Encapsulated)
```java
// ✅ Undo, queue, logging support
Command onCommand = new LightOnCommand(light);
invoker.execute(onCommand);
invoker.undo();
```

