# Observer Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Observer = One-to-Many Dependency = Publish-Subscribe**

Defines a one-to-many dependency between objects so that when one object changes state, all its dependents are notified and updated automatically.

## 🧠 Memory Aids

- **"Observer = Newsletter subscription"**
- **"Publisher-Subscriber"** - subject publishes, observers subscribe
- **"One-to-many"** - one subject, many observers

## 📊 Structure

```
Subject → Observer1, Observer2, Observer3
```

## ✅ When to Use

- ✅ One-to-many dependency
- ✅ Change in one object affects multiple objects
- ✅ Loose coupling needed
- ✅ Event-driven systems

## 🚫 When NOT to Use

- ❌ Tight coupling acceptable
- ❌ Performance critical (notification overhead)
- ❌ Circular dependencies

## 🔑 Key Points

1. **Loose Coupling**: Subject doesn't know concrete observers
2. **Dynamic**: Add/remove observers at runtime
3. **Broadcast**: Notify all observers
4. **Push/Pull**: Push data or let observers pull

## 🆚 Observer vs Mediator

- **Observer**: One-to-many, subject notifies observers
- **Mediator**: Many-to-many, mediator coordinates

