# Memento Pattern - Quick Reference Cheat Sheet

## 🎯 Core Definition

**Memento = Save and Restore State = Undo/Redo**

Without violating encapsulation, captures and externalizes an object's internal state so that the object can be restored to this state later.

## 🧠 Memory Aids

- **"Memento = Save state"**
- **"Snapshot"** - take picture of state
- **"Undo/Redo"**

## 📊 Structure

```
Originator → Memento ← Caretaker
```

## ✅ When to Use

- ✅ Need undo/redo functionality
- ✅ Need to save checkpoints
- ✅ Need to restore previous state
- ✅ Want to preserve encapsulation

## 🚫 When NOT to Use

- ❌ State is too large
- ❌ State changes frequently
- ❌ Over-engineering

## 🔑 Key Points

1. **Encapsulation**: Memento hides state
2. **Originator Access**: Only originator can access memento state
3. **Caretaker**: Manages mementos
4. **Immutable**: Memento should be immutable

## 💡 Common Mistakes

1. **Exposing state**: Memento should hide state
2. **Mutable memento**: Should be immutable
3. **Large state**: Can cause memory issues

