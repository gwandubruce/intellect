# Singleton Pattern - The President Concept

## 🎯 Mental Model

**Think of Singleton as "The President" - Only One Exists**

- There's only one President of a country
- Everyone accesses the same President instance
- You can't create a new President - there's already one
- All requests go to the same instance

## 📚 Core Concept

**Singleton = One Instance Only**

Ensures a class has only one instance and provides global access to it.

## 🧠 Memory Aids

- **"Single + Instance = Singleton"**
- **"One and only one"**
- **"Global access point"**
- **"The President"** - only one exists

## 🎨 Visual Representation

```
        ┌──────────────┐
        │   Client 1   │
        └──────┬───────┘
               │
               │ getInstance()
               ▼
        ┌──────────────┐
        │   Client 2   │      ┌──────────────┐
        └──────┬───────┘      │              │
               │              │   Singleton  │
               │ getInstance()│   Instance   │
               ▼              │  (Only One!) │
        ┌──────────────┐      │              │
        │   Client 3   │      └──────────────┘
        └──────┬───────┘              ▲
               │                      │
               │ getInstance()        │
               └──────────────────────┘
```

## 🔑 When to Use

- ✅ When you need exactly one instance (database connection, logger, config)
- ✅ When you need global access point
- ✅ When you want to control resource usage

## 🚫 When NOT to Use

- ❌ Just to avoid passing parameters (use dependency injection)
- ❌ For stateless utilities (use static methods)
- ❌ When you need multiple instances later

## 💡 Real-World Examples

- Database connection pool manager
- Logger instance
- Configuration manager
- Cache manager

