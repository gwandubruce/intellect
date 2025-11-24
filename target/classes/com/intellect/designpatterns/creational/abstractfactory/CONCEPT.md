# Abstract Factory Pattern - The Furniture Showroom

## 🎯 Mental Model

**Think of Abstract Factory as a Furniture Showroom**

- You want a "Modern Living Room Set" (family of related objects)
- Showroom (abstract factory) creates matching furniture: modern sofa, modern table, modern chair
- All pieces match the same style (related objects work together)
- You can switch to "Vintage Set" - everything changes together (different factory, same interface)

## 📚 Core Concept

**Abstract Factory = Factory of Factories = Creates Families of Related Objects**

Provides an interface for creating families of related or dependent objects without specifying their concrete classes.

## 🧠 Memory Aids

- **"Abstract Factory = Factory of Factories"**
- **"Creates matching sets"** - not just one object, but a family
- **"Furniture showroom"** - matching sofa, table, chair
- **"UI theme factory"** - matching button, window, menu for same OS

## 🎨 Visual Representation

```
        Client
          │
          │ createModernSet()
          ▼
    ┌─────────────────┐
    │ Abstract Factory│  ← Showroom Manager
    └────────┬────────┘
             │
      ┌──────┴──────┐
      │             │
  Modern Factory  Vintage Factory  ← Different factories
      │             │
      │             │
  ┌───┴───┐    ┌───┴───┐
  │ Sofa  │    │ Sofa  │
  │ Table │    │ Table │  ← Matching sets
  │ Chair │    │ Chair │
```

## 🔑 When to Use

- ✅ When you need families of related objects
- ✅ When objects must work together (same theme, same OS)
- ✅ When you want to switch entire families at runtime
- ✅ When you want to ensure objects are compatible

## 💡 Real-World Examples

- UI components for different OS (Windows buttons + Windows menus, Mac buttons + Mac menus)
- Database abstraction (MySQL connection + MySQL query, PostgreSQL connection + PostgreSQL query)
- Theme systems (Dark theme: dark button + dark window, Light theme: light button + light window)

## 🆚 Factory vs Abstract Factory

- **Factory**: Creates one type of object (Pizza OR Burger)
- **Abstract Factory**: Creates families of related objects (Modern Sofa + Modern Table + Modern Chair)

