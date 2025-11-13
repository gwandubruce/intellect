# Dependency Inversion Principle (DIP) - Depend on Abstractions

## 🎯 Mental Model

**Think of DIP as "Depend on Abstractions, Not Concretions"**

- High-level modules (business logic) shouldn't depend on low-level modules (database, file system)
- Both should depend on abstractions (interfaces)
- Like a remote control - works with any TV through the interface, not specific TV brand

## 📚 Core Concept

**DIP = Depend on Abstractions**

High-level modules should not depend on low-level modules. Both should depend on abstractions.

## 🧠 Memory Aids

- **"DIP = Dependency Inversion = Depend on Abstractions"**
- **"High-level shouldn't depend on low-level"**
- **"Both depend on abstractions"**
- **"Remote control"** - works through interface

## 🎯 Key Points

1. **Abstractions**: Depend on interfaces, not concrete classes
2. **Inversion**: Dependency direction is inverted
3. **Flexibility**: Easy to swap implementations
4. **Testability**: Easy to mock dependencies

## 💡 Real-World Example

**Bad**: Service depends on MySQLDatabase directly
**Good**: Service depends on Database interface, MySQLDatabase implements it

