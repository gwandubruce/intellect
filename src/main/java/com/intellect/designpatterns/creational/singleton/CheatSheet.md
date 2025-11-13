# Singleton Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Singleton = One Instance Only = Global Access Point**

Ensures a class has only one instance and provides global access to it.

## 🧠 Memory Aids

- **"Single + Instance"** = Singleton = One instance
- **"The President"** = Only one exists, everyone accesses the same one
- **"Private Constructor"** = No one else can create it
- **"getInstance()"** = The only way to get it

## 📊 Implementation Patterns

### 1. Eager Initialization
```java
class Singleton {
    private static final Singleton instance = new Singleton();
    private Singleton() {}
    public static Singleton getInstance() {
        return instance;
    }
}
```
**Pros:** Simple, thread-safe  
**Cons:** Created even if not used

### 2. Lazy Initialization
```java
class Singleton {
    private static Singleton instance;
    private Singleton() {}
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
```
**Pros:** Created only when needed  
**Cons:** Not thread-safe

### 3. Thread-Safe (Synchronized)
```java
class Singleton {
    private static Singleton instance;
    private static final Object lock = new Object();
    private Singleton() {}
    public static Singleton getInstance() {
        synchronized (lock) {
            if (instance == null) {
                instance = new Singleton();
            }
            return instance;
        }
    }
}
```
**Pros:** Thread-safe  
**Cons:** Performance overhead

### 4. Double-Check Locking
```java
class Singleton {
    private static volatile Singleton instance;
    private static final Object lock = new Object();
    private Singleton() {}
    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}
```
**Pros:** Thread-safe, efficient  
**Cons:** More complex

### 5. Enum Singleton (BEST)
```java
enum Singleton {
    INSTANCE;
    // methods here
}
```
**Pros:** Thread-safe, serialization-safe, simple  
**Cons:** None (best practice)

## ✅ When to Use

- ✅ Need exactly one instance
- ✅ Global access point needed
- ✅ Expensive resource (database connection, logger)
- ✅ Shared state management

## 🚫 When NOT to Use

- ❌ Utility classes (use static methods)
- ❌ Need multiple instances
- ❌ Testing difficulties (hard to mock)
- ❌ Hidden dependencies (use dependency injection)

## 🔑 Key Points

1. **Private Constructor**: Prevents external instantiation
2. **Static Instance**: Single instance stored statically
3. **getInstance()**: Global access point
4. **Thread Safety**: Consider concurrent access
5. **Enum is Best**: Use enum for Java singletons

## 📝 Quick Checklist

- [ ] Private constructor
- [ ] Static instance variable
- [ ] Static getInstance() method
- [ ] Thread safety considered
- [ ] Lazy or eager initialization chosen
- [ ] Consider enum implementation

## 💡 Common Mistakes

1. **Not thread-safe**: Use synchronization or enum
2. **Public constructor**: Should be private
3. **Multiple instances**: Check instance == null
4. **Overuse**: Don't use for everything
5. **Testing issues**: Consider dependency injection

## 🎯 Interview Questions

1. **What is Singleton pattern?**
   - Ensures one instance, global access

2. **How do you make Singleton thread-safe?**
   - Synchronized, double-check locking, or enum

3. **What's the best Singleton implementation in Java?**
   - Enum-based singleton

4. **When should you avoid Singleton?**
   - Utility classes, testing, multiple instances needed

5. **What are the drawbacks of Singleton?**
   - Hard to test, hidden dependencies, global state

