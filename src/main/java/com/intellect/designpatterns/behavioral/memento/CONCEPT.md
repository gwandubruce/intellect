# Memento Pattern - Undo/Redo in Text Editor

## 🎯 Mental Model

**Think of Memento Pattern as Undo/Redo in Text Editor**

- You type text (originator state)
- You press Ctrl+Z to undo (restore previous state)
- Editor saves snapshots (mementos) of your text
- You can restore any previous snapshot
- Memento stores state without exposing it

## 📚 Core Concept

**Memento = Save and Restore State = Undo/Redo Functionality**

Captures and externalizes an object's internal state so it can be restored later without violating encapsulation.

## 🧠 Memory Aids

- **"Memento = Save state"** - like a snapshot
- **"Undo/Redo"** - restore previous states
- **"Encapsulation"** - state stored without exposing it
- **"Snapshot pattern"** - save and restore snapshots

## 🎨 Visual Representation

```
    Originator          Caretaker
         │                  │
         │ save()           │
         ▼                  │
    ┌─────────┐            │
    │ Memento │────────────┘
    │(state)  │
    └─────────┘
         │
         │ restore()
         ▼
    Originator
    (restored)
```

## 🔑 When to Use

- ✅ When you need undo/redo functionality
- ✅ When you need to save and restore object state
- ✅ When direct access to state would break encapsulation
- ✅ When you need snapshots of object state
- ✅ When state is complex and expensive to recreate

## 💡 Real-World Examples

- **Text Editor**: Undo/Redo functionality
- **Game Save States**: Save and restore game progress
- **Database Transactions**: Rollback to previous state
- **Configuration Management**: Save and restore configurations

## 🆚 Memento vs Prototype

- **Memento**: Saves state for restoration
- **Prototype**: Clones object for reuse

