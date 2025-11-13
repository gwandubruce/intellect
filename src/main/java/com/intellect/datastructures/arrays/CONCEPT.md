# Arrays - The Bookshelf Concept

## 🎯 Mental Model

**Think of Arrays as a Bookshelf with Numbered Slots**

- Bookshelf has numbered slots (indices 0, 1, 2, ...)
- You can directly access any slot by number (direct access)
- All slots are the same size (fixed type)
- Slots are next to each other (contiguous memory)

## 📚 Core Concept

**Array = Contiguous Memory Blocks with Direct Access**

A collection of elements stored in contiguous memory locations, accessible by index.

## 🧠 Memory Aids

- **"Bookshelf with numbered slots"**
- **"Direct access by index"**
- **"Contiguous memory"**
- **"Fixed size"**

## 🎨 Visual Representation

```
Array: [10, 20, 30, 40, 50]
Index:  0   1   2   3   4

Access: arr[2] → 30 (direct access, O(1))
```

## 📊 Time Complexity

| Operation | Time Complexity | Explanation |
|-----------|----------------|-------------|
| Access by index | O(1) | Direct memory access |
| Search | O(n) | Must check each element |
| Insert at end | O(1) | If space available |
| Insert at beginning | O(n) | Must shift all elements |
| Delete | O(n) | Must shift elements |

## 🔑 Key Characteristics

1. **Fixed Size**: Size determined at creation
2. **Contiguous Memory**: Elements stored next to each other
3. **Direct Access**: Access by index is O(1)
4. **Type Safety**: All elements same type

## 💡 When to Use

- ✅ When you know size in advance
- ✅ When you need fast random access
- ✅ When memory efficiency matters
- ✅ When you need simple data structure

