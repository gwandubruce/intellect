# Singleton Pattern - Active Recall Exercises

## 🧠 Active Recall Questions

Answer these questions without looking at the code. This forces your brain to retrieve information, strengthening memory.

### Level 1: Basic Understanding

1. **What is the Singleton pattern?**
   - [ ] A pattern that creates multiple instances
   - [ ] A pattern that ensures only one instance exists
   - [ ] A pattern for creating families of objects
   - [ ] A pattern for cloning objects

2. **Why do we use a private constructor in Singleton?**
   - [ ] To make it faster
   - [ ] To prevent external instantiation
   - [ ] To reduce memory usage
   - [ ] Because Java requires it

3. **What is the purpose of getInstance() method?**
   - [ ] To create a new instance each time
   - [ ] To return the same instance every time
   - [ ] To delete the instance
   - [ ] To clone the instance

### Level 2: Application

4. **You need a database connection manager. Should you use Singleton?**
   - [ ] Yes, because you only want one connection pool
   - [ ] No, because you need multiple connections
   - [ ] Maybe, depends on requirements
   - [ ] Never use Singleton

5. **What's the problem with this Singleton implementation?**
   ```java
   class Singleton {
       private static Singleton instance;
       public static Singleton getInstance() {
           if (instance == null) {
               instance = new Singleton();
           }
           return instance;
       }
   }
   ```
   - [ ] Nothing, it's perfect
   - [ ] Not thread-safe
   - [ ] Constructor should be private
   - [ ] Both B and C

### Level 3: Analysis

6. **When should you NOT use Singleton?**
   - [ ] When you need only one instance
   - [ ] For utility classes (use static methods instead)
   - [ ] For global state management
   - [ ] For connection pools

7. **What's the best Singleton implementation in Java?**
   - [ ] Eager initialization
   - [ ] Lazy initialization with synchronized
   - [ ] Enum-based singleton
   - [ ] Double-check locking

## 💻 Coding Exercises

### Exercise 1: Basic Singleton
Create a Logger singleton class that:
- Has a private constructor
- Has a static getInstance() method
- Has a log(String message) method
- Ensures only one instance exists

**Solution:**
```java
class Logger {
    private static Logger instance;
    
    private Logger() {}
    
    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }
    
    public void log(String message) {
        System.out.println("Log: " + message);
    }
}
```

### Exercise 2: Thread-Safe Singleton
Make the Logger from Exercise 1 thread-safe using synchronized.

**Solution:**
```java
class Logger {
    private static Logger instance;
    private static final Object lock = new Object();
    
    private Logger() {}
    
    public static Logger getInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }
    
    public void log(String message) {
        System.out.println("Log: " + message);
    }
}
```

### Exercise 3: Enum Singleton
Convert the Logger to use enum-based singleton (best practice).

**Solution:**
```java
enum Logger {
    INSTANCE;
    
    public void log(String message) {
        System.out.println("Log: " + message);
    }
}
```

## 🎯 Real-World Scenarios

### Scenario 1: Configuration Manager
You need a configuration manager that loads settings from a file once and provides access throughout the application. Use Singleton pattern.

**Hint:** Consider lazy initialization and thread safety.

### Scenario 2: Cache Manager
Create a cache manager singleton that:
- Stores key-value pairs
- Has a maximum size limit
- Evicts old entries when full
- Is thread-safe

## ✅ Self-Check

After completing exercises, verify:
- [ ] Can explain Singleton pattern without looking at code
- [ ] Can implement basic Singleton
- [ ] Can implement thread-safe Singleton
- [ ] Know when to use and when NOT to use Singleton
- [ ] Understand different Singleton implementations

