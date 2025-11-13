# Why Direct State Access for Undo/Redo is Bad

## 🚫 Core Problems

### 1. **Violates Encapsulation**
- **Problem**: Must expose internal state for undo/redo
- **Impact**: Breaks encapsulation, exposes implementation
- **Example**: Must make private fields public

### 2. **No State History**
- **Problem**: Can't save multiple states
- **Impact**: Can only undo one step
- **Example**: No way to save checkpoints

### 3. **State Management Complexity**
- **Problem**: Client must manage state
- **Impact**: Complex, error-prone
- **Example**: Client must track all state changes

### 4. **No Selective Restore**
- **Problem**: Must restore entire state
- **Impact**: Can't restore specific fields
- **Example**: Must restore all fields even if only one changed

## ✅ How Memento Solves These

1. **Encapsulation**: Memento hides state, only originator accesses
2. **State History**: Caretaker manages multiple mementos
3. **Simple Management**: Caretaker handles state management
4. **Selective Restore**: Can restore specific fields

## 🎯 When to Use Memento

- ✅ Need undo/redo functionality
- ✅ Need to save checkpoints
- ✅ Need to restore previous state
- ✅ Want to preserve encapsulation

## 📊 Comparison

### Without Memento (Exposed State)
```java
// ❌ Must expose state
class Editor {
    public String text;  // Exposed!
    public int cursor;   // Exposed!
}
```

### With Memento (Encapsulated)
```java
// ✅ State hidden in memento
class Editor {
    private String text;
    Memento save() { return new Memento(text); }
    void restore(Memento m) { text = m.getText(); }
}
```
