# Chain of Responsibility Pattern - Customer Service Escalation Chain

## 🎯 Mental Model

**Think of Chain of Responsibility as Customer Service Escalation**

- Customer calls with issue (request)
- First-level support tries to handle (handler 1)
- If can't handle, escalates to supervisor (handler 2)
- If supervisor can't handle, escalates to manager (handler 3)
- Request passes through chain until handled

## 📚 Core Concept

**Chain of Responsibility = Pass Request Along Chain = Decouple Sender and Receiver**

Gives more than one object a chance to handle a request by passing it along a chain of handlers.

## 🧠 Memory Aids

- **"Chain of Responsibility = Escalation chain"** - pass request up the chain
- **"Customer service"** - first level, supervisor, manager
- **"Try next handler"** - if can't handle, pass to next
- **"Decouple sender and receiver"** - sender doesn't know who handles

## 🎨 Visual Representation

```
        Request
          │
          ▼
    ┌─────────────┐
    │  Handler 1  │  ← Try to handle
    │ (Level 1)   │
    └──────┬──────┘
           │ Can't handle?
           ▼
    ┌─────────────┐
    │  Handler 2  │  ← Try to handle
    │ (Level 2)   │
    └──────┬──────┘
           │ Can't handle?
           ▼
    ┌─────────────┐
    │  Handler 3  │  ← Handle or reject
    │ (Level 3)   │
    └─────────────┘
```

## 🔑 When to Use

- ✅ When multiple objects can handle a request
- ✅ When you want to decouple sender and receiver
- ✅ When you want to specify handlers dynamically
- ✅ When you don't know which handler will process request
- ✅ When you want to add/remove handlers easily

## 💡 Real-World Examples

- **Logger Chain**: Console → File → Database → Email
- **Exception Handling**: Try-catch chain
- **Event Handling**: UI event propagation
- **Middleware**: Request processing pipeline

## 🆚 Chain of Responsibility vs Decorator

- **Chain of Responsibility**: Behavioral, request handling chain
- **Decorator**: Structural, adds behavior, wrapper pattern

