# Command Pattern - Restaurant Order Slip

## 🎯 Mental Model

**Think of Command Pattern as Restaurant Order Slip**

- Order slip (command) encapsulates the request
- Can queue orders, undo orders, log orders
- Waiter (invoker) doesn't know what kitchen does
- Kitchen (receiver) executes the order

## 📚 Core Concept

**Command = Request Encapsulated as Object**

Encapsulates a request as an object, allowing you to parameterize clients with different requests, queue requests, and support undo operations.

## 🧠 Memory Aids

- **"Command = Order slip"** - request as object
- **"Encapsulate request"** - request becomes object
- **"Queue and undo"** - can queue and undo operations
- **"Decouple invoker and receiver"**

## 🎨 Visual Representation

```
    Client
      │
      │ creates
      ▼
┌─────────────┐
│   Command   │  ← Encapsulates request
│  Interface  │
└──────┬──────┘
       │
┌──────┼──────┐
│      │      │
│Command│Command│  ← Concrete commands
│   A   │   B   │
└───┬───┴───┬───┘
    │       │
    │       │ executes
    ▼       ▼
┌─────────────┐
│  Receiver   │  ← Performs action
└─────────────┘
```

## 🔑 When to Use

- ✅ When you need to queue operations
- ✅ When you need undo/redo functionality
- ✅ When you need to log operations
- ✅ When you want to decouple invoker and receiver

## 💡 Real-World Examples

- GUI buttons (button click = command)
- Undo/redo in text editors
- Macro recording
- Transaction systems

