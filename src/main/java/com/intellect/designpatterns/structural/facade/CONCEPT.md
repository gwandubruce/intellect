# Facade Pattern - The Hotel Reception

## 🎯 Mental Model

**Think of Facade Pattern as Hotel Reception**

- Hotel has many services (kitchen, housekeeping, maintenance, etc.)
- Reception provides simple interface to all services
- You don't need to know about all departments
- One point of contact for everything

## 📚 Core Concept

**Facade = Simple Interface to Complex Subsystem**

Provides a simplified interface to a complex subsystem, hiding its complexity.

## 🧠 Memory Aids

- **"Facade = Hotel reception"** - one point of contact
- **"Simplified interface"** - hides complexity
- **"Single entry point"** - unified access
- **"Wrapper for complex system"**

## 🎨 Visual Representation

```
        Client
          │
          │ Simple interface
          ▼
    ┌─────────────┐
    │   Facade    │  ← Simple interface
    └──────┬──────┘
           │
    ┌──────┼──────┐
    │      │      │
┌───┴──┐ ┌─┴──┐ ┌┴───┐
│Subsys│ │Sub │ │Sub │  ← Complex subsystems
│tem 1 │ │tem2│ │tem3│
└──────┘ └────┘ └────┘
```

## 🔑 When to Use

- ✅ When you want to simplify complex subsystem
- ✅ When you need to provide simple API
- ✅ When you want to decouple client from subsystem
- ✅ When you need to layer your system

## 💡 Real-World Examples

- JDBC (simplifies database operations)
- Spring Framework (simplifies enterprise Java)
- Computer startup (hides BIOS, bootloader complexity)

