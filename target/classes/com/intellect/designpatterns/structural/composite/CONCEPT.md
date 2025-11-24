# Composite Pattern - File System: Files and Folders

## 🎯 Mental Model

**Think of Composite Pattern as a File System**

- Files and folders are treated the same way
- Folder can contain files AND other folders
- You can perform operations on both (delete, move, get size)
- Client doesn't need to know if it's a file or folder - same interface

## 📚 Core Concept

**Composite = Treat Individual and Group Uniformly = Tree Structure**

Composes objects into tree structures to represent part-whole hierarchies. Lets clients treat individual objects and compositions uniformly.

## 🧠 Memory Aids

- **"Composite = Tree structure"** - parent-child relationships
- **"File system"** - files and folders treated the same
- **"Uniform interface"** - same operations on leaf and composite
- **"Recursive composition"** - composite contains composites

## 🎨 Visual Representation

```
        Component (File/Folder)
              │
        ┌─────┴─────┐
        │           │
      Leaf        Composite
     (File)      (Folder)
                      │
              ┌───────┼───────┐
              │       │       │
            Leaf   Leaf   Composite
           (File) (File)  (Folder)
```

## 🔑 When to Use

- ✅ When you want to represent part-whole hierarchies
- ✅ When you want clients to ignore difference between individual and composite
- ✅ When you have tree structure
- ✅ When you want to apply same operations to individual and groups

## 💡 Real-World Examples

- **File System**: Files and folders
- **Organization Chart**: Employees and departments
- **UI Components**: Buttons, panels, windows (all are components)
- **Menu System**: Menu items and submenus

## 🆚 Composite vs Decorator

- **Composite**: Structural, tree structure, part-whole hierarchy
- **Decorator**: Structural, adds behavior, wrapper pattern

