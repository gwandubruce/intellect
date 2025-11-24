# Chain of Responsibility Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Chain of Responsibility = Pass Request Along Chain**

Gives more than one object a chance to handle a request by passing it along a chain of handlers.

## 🧠 Memory Aids

- **"Chain of Responsibility = Escalation chain"**
- **"Customer service"** - first level, supervisor, manager
- **"Try next handler"**

## 📊 Structure

```
Request → Handler1 → Handler2 → Handler3
```

## ✅ When to Use

- ✅ Multiple objects can handle request
- ✅ Want to decouple sender and receiver
- ✅ Want dynamic handler specification
- ✅ Don't know which handler will process

## 🚫 When NOT to Use

- ❌ Only one handler can process
- ❌ Request must be handled by specific handler
- ❌ Over-engineering

## 🔑 Key Points

1. **Chain**: Handlers linked together
2. **Pass Along**: Request passes through chain
3. **Decoupling**: Sender doesn't know handlers
4. **Dynamic**: Can build chain at runtime

## 💡 Common Mistakes

1. **Breaking chain**: Handler doesn't pass to next
2. **Circular references**: Chain forms loop
3. **No handler**: Request not handled

