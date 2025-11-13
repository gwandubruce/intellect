# Command Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Command = Encapsulates Requests as Objects**

Encapsulates a request as an object, thereby letting you parameterize clients with different requests, queue requests, and support undoable operations.

## 🧠 Memory Aids

- **"Command = Request as object"**
- **"Remote control"** - button press = command
- **"Undo/Redo"** - command history

## 📊 Structure

```
Invoker → Command → Receiver
```

## ✅ When to Use

- ✅ Need undo/redo functionality
- ✅ Need to queue operations
- ✅ Need to log operations
- ✅ Need to parameterize objects with operations

## 🚫 When NOT to Use

- ❌ Simple operations
- ❌ No need for undo/redo
- ❌ Over-engineering

## 🔑 Key Points

1. **Encapsulation**: Request encapsulated as object
2. **Undo/Redo**: Can undo operations
3. **Queue**: Can queue commands
4. **Logging**: Can log operations

## 💡 Common Mistakes

1. **No undo support**: Should implement undo()
2. **Tight coupling**: Command shouldn't know invoker
3. **State management**: Store state for undo

