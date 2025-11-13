# Why Exposing Internal Structure is Bad

## 🚫 Core Problems

### 1. **Exposes Internal Structure**
- **Problem**: Client knows collection is a List, Array, etc.
- **Impact**: Tight coupling, hard to change
- **Example**: Client uses `channels.get(i)` - knows it's a List

### 2. **Tight Coupling**
- **Problem**: Client depends on specific implementation
- **Impact**: Can't change implementation without breaking client
- **Example**: Can't change from List to Tree without changing client code

### 3. **Hard to Change**
- **Problem**: Can't change collection structure easily
- **Impact**: Violates Open/Closed Principle
- **Example**: Changing from List to Array requires changing all client code

### 4. **No Encapsulation**
- **Problem**: Client can modify internal structure
- **Impact**: Data integrity issues, unexpected behavior
- **Example**: Client can call `channels.clear()` directly

### 5. **Violates Encapsulation**
- **Problem**: Should hide implementation details
- **Impact**: Breaks encapsulation principle
- **Example**: Internal structure should be private

## ✅ How Iterator Solves These

1. **Encapsulation**: Collection structure hidden from client
2. **Loose Coupling**: Client depends on iterator interface, not implementation
3. **Easy to Change**: Can change collection structure without affecting client
4. **Data Protection**: Client can't modify internal structure directly
5. **Abstraction**: Client works with abstraction, not implementation

## 🎯 When to Use Iterator

- ✅ Want to traverse a collection
- ✅ Want to hide collection structure
- ✅ Want to support multiple traversal methods
- ✅ Want to provide uniform interface for different collections
- ✅ Collection structure may change

## 🚫 When NOT to Use

- ❌ Simple iteration with for-each is sufficient
- ❌ Collection structure is fixed and won't change
- ❌ Don't need to hide collection structure
- ❌ Over-engineering for simple cases

## 📊 Comparison

### Without Iterator (Exposed Structure)
```java
// ❌ Client knows it's a List
for (int i = 0; i < tv.channels.size(); i++) {
    System.out.println(tv.channels.get(i));
}
```

### With Iterator (Encapsulated)
```java
// ✅ Client doesn't know structure
Iterator<String> it = tv.createIterator();
while (it.hasNext()) {
    System.out.println(it.next());
}
```

