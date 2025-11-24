# Why Creating New Objects Every Time is Bad

## 🚫 Core Problems

### 1. **Memory Waste**
- **Problem**: Creating duplicate objects for same intrinsic state
- **Impact**: Wastes memory, especially with large numbers of objects
- **Example**: Creating new 'A' object for every 'A' in text (millions of 'A's)

### 2. **Poor Performance**
- **Problem**: Object creation is expensive (memory allocation, initialization)
- **Impact**: Slower application, especially with many objects
- **Example**: Creating 1 million character objects vs reusing 26 character objects

### 3. **Not Scalable**
- **Problem**: Memory usage grows linearly with number of objects
- **Impact**: Application runs out of memory with large datasets
- **Example**: 1 million characters = 1 million objects (even if only 26 unique)

### 4. **No Sharing**
- **Problem**: Same intrinsic state stored multiple times
- **Impact**: Redundant data, inefficient memory usage
- **Example**: Letter 'A' stored in thousands of objects

### 5. **Inefficient Design**
- **Problem**: Mixing intrinsic (shared) and extrinsic (unique) state
- **Impact**: Can't optimize for sharing
- **Example**: Can't share 'A' objects because position is stored in object

## ✅ How Flyweight Solves These

1. **Memory Efficient**: Share objects with same intrinsic state
2. **Performance**: Reuse objects instead of creating new ones
3. **Scalable**: Memory usage depends on unique objects, not total objects
4. **Sharing**: Same intrinsic state stored once, reused many times
5. **Separation**: Intrinsic state (shared) vs Extrinsic state (unique)

## 🎯 When to Use Flyweight

- ✅ Need large number of similar objects
- ✅ Object creation is expensive
- ✅ Memory usage is a concern
- ✅ Objects have shared intrinsic state
- ✅ Extrinsic state can be computed or stored externally

## 🚫 When NOT to Use

- ❌ Small number of objects
- ❌ Objects are all unique (no shared state)
- ❌ Extrinsic state is complex or expensive to compute
- ❌ Over-engineering for simple cases

## ⚠️ Important: Intrinsic vs Extrinsic State

### Intrinsic State (Shared)
- Stored in flyweight object
- Immutable
- Same for all instances
- Example: The letter 'A', tree model, sprite image

### Extrinsic State (Unique)
- Passed as parameters or stored externally
- Mutable
- Different for each usage
- Example: Position (x, y), color, size

## 📊 Comparison

### Without Flyweight
```
1 million characters = 1 million objects
Memory: O(n) where n = total objects
```

### With Flyweight
```
1 million characters = 26 objects (for letters)
Memory: O(m) where m = unique objects
```

## 💡 Real-World Example

**Text Editor with 1 million characters:**
- Without Flyweight: 1,000,000 Character objects
- With Flyweight: 26 Character objects (for letters)
- Memory saved: ~99.997%!

