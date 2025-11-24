# Bridge Pattern - Remote Control for Different Devices

## 🎯 Mental Model

**Think of Bridge Pattern as a Universal Remote Control**

- Remote control (abstraction) can work with different devices (implementation)
- TV remote, Radio remote, AC remote (different abstractions)
- Each can work with different brands: Samsung TV, Sony TV, LG TV (different implementations)
- Abstraction and implementation vary independently
- Add new device type? Just add new abstraction. Add new brand? Just add new implementation.

## 📚 Core Concept

**Bridge = Separates Abstraction from Implementation = Decouples Interface from Implementation**

Decouples an abstraction from its implementation so that the two can vary independently.

## 🧠 Memory Aids

- **"Bridge = Separates abstraction from implementation"**
- **"Universal remote"** - one remote works with many devices
- **"Two hierarchies"** - abstraction hierarchy and implementation hierarchy
- **"Prevents class explosion"** - avoids creating class for every combination

## 🎨 Visual Representation

```
        Abstraction Hierarchy          Implementation Hierarchy
              (Remote)                      (Device)
                  │                              │
        ┌─────────┼─────────┐          ┌────────┼────────┐
        │         │         │          │        │        │
    TV Remote  Radio    AC Remote   Samsung  Sony    LG
        │         │         │          │        │        │
        └─────────┼─────────┘          └────────┼────────┘
                  │                              │
                  └────────── Bridge ────────────┘
                  
Any abstraction can work with any implementation!
```

## 🔑 When to Use

- ✅ When you want to avoid permanent binding between abstraction and implementation
- ✅ When both abstraction and implementation should be extensible
- ✅ When changes in implementation should not affect clients
- ✅ When you want to hide implementation details from clients
- ✅ When you have a "class explosion" problem (many combinations)

## 💡 Real-World Examples

- **Shape Rendering**: Circle, Rectangle (abstraction) × Vector, Raster (implementation)
- **Database Drivers**: JDBC (abstraction) × MySQL, PostgreSQL, Oracle (implementation)
- **UI Frameworks**: Window, Button (abstraction) × Windows, Mac, Linux (implementation)

## 🆚 Bridge vs Adapter

- **Adapter**: Makes incompatible interfaces work together (after design)
- **Bridge**: Separates abstraction from implementation (during design)

## 🆚 Bridge vs Strategy

- **Bridge**: Structural pattern, about composition and structure
- **Strategy**: Behavioral pattern, about algorithms and behavior

