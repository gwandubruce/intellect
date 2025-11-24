# Flyweight Pattern - Character Pool in Text Editor

## 🎯 Mental Model

**Think of Flyweight Pattern as a Character Pool in Text Editor**

- Text editor has millions of characters (A, B, C, etc.)
- Instead of creating new object for each 'A', reuse the same 'A' object
- Only store intrinsic state (the letter 'A') once
- Store extrinsic state (position, color) separately
- Saves massive memory!

## 📚 Core Concept

**Flyweight = Share Objects to Reduce Memory = Reuse Instead of Create**

Uses sharing to support large numbers of fine-grained objects efficiently by sharing intrinsic state.

## 🧠 Memory Aids

- **"Flyweight = Share objects"** - reuse instead of create
- **"Character pool"** - same 'A' object used everywhere
- **"Intrinsic vs Extrinsic"** - shared state vs unique state
- **"Memory optimization"** - reduce object creation

## 🎨 Visual Representation

```
    Without Flyweight          With Flyweight
    ┌─────────┐               ┌─────────┐
    │ Char A  │               │ Char A  │ ← Shared
    │ pos: 0  │               └────┬────┘
    └─────────┘                    │
    ┌─────────┐                    │
    │ Char A  │                    │
    │ pos: 5  │                    │
    └─────────┘                    │
    ┌─────────┐                    │
    │ Char A  │                    │
    │ pos: 10 │                    │
    └─────────┘                    │
                                   │
                    ┌──────────────┼──────────────┐
                    │              │              │
                pos: 0         pos: 5         pos: 10
                (extrinsic)    (extrinsic)    (extrinsic)
```

## 🔑 When to Use

- ✅ When you need large number of similar objects
- ✅ When object creation is expensive
- ✅ When memory usage is a concern
- ✅ When objects have shared intrinsic state
- ✅ When extrinsic state can be computed or stored externally

## 💡 Real-World Examples

- **Text Editor**: Character objects (A, B, C shared, position stored separately)
- **Game Sprites**: Enemy sprites (same sprite, different positions)
- **Tree Rendering**: Tree objects (same tree model, different positions)
- **Font Rendering**: Character glyphs (same glyph, different sizes/colors)

## 🆚 Flyweight vs Singleton

- **Flyweight**: Multiple instances, shared intrinsic state
- **Singleton**: Only one instance ever

## ⚠️ Intrinsic vs Extrinsic State

- **Intrinsic**: Shared, immutable (the letter 'A')
- **Extrinsic**: Unique, mutable (position, color, size)

