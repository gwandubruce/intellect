# Adapter Pattern - The Power Adapter

## 🎯 Mental Model

**Think of Adapter Pattern as a Power Adapter**

- Your device has one plug type (interface)
- Wall outlet has different plug type (incompatible interface)
- Adapter converts one to work with the other
- Makes incompatible interfaces work together

## 📚 Core Concept

**Adapter = Makes Incompatible Interfaces Work Together**

Allows objects with incompatible interfaces to collaborate by wrapping one object to match the interface expected by another.

## 🧠 Memory Aids

- **"Adapter = Power adapter"** - converts one plug to another
- **"Wrapper pattern"** - wraps incompatible interface
- **"Translator"** - translates between interfaces
- **"Bridge between incompatible systems"**

## 🎨 Visual Representation

```
┌─────────────┐         ┌──────────────┐         ┌─────────────┐
│   Client    │────────▶│   Adapter    │────────▶│  Adaptee    │
│  (expects   │         │  (converts)  │         │ (incompatible│
│  interface) │         │              │         │  interface)  │
└─────────────┘         └──────────────┘         └─────────────┘
```

## 🔑 When to Use

- ✅ When you need to use existing class with incompatible interface
- ✅ When integrating third-party libraries
- ✅ When you want to reuse classes without modifying them
- ✅ When you need to work with legacy code

## 💡 Real-World Examples

- Media adapter (playing MP4 files in VLC player)
- Payment gateway adapter (different payment processors)
- Database adapter (different database drivers)

