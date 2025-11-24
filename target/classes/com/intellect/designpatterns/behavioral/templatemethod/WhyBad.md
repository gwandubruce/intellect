# Why Code Duplication in Algorithms is Bad

## 🚫 Core Problems

### 1. **Code Duplication**
- **Problem**: Same algorithm steps repeated in multiple classes
- **Impact**: Violates DRY principle, hard to maintain
- **Example**: Same validation, processing, saving logic in multiple classes

### 2. **Inconsistent Algorithm Structure**
- **Problem**: Algorithm steps in different order
- **Impact**: Bugs, inconsistent behavior
- **Example**: Some classes validate before processing, others after

### 3. **Hard to Maintain**
- **Problem**: Changes require updating multiple places
- **Impact**: Time-consuming, error-prone
- **Example**: Changing validation logic requires updating all classes

### 4. **No Algorithm Control**
- **Problem**: Can't enforce algorithm structure
- **Impact**: Subclasses can change algorithm flow
- **Example**: Subclass skips validation step

## ✅ How Template Method Solves These

1. **Code Reuse**: Common steps in base class
2. **Consistent Structure**: Template method enforces structure
3. **Easy Maintenance**: Change common steps in one place
4. **Algorithm Control**: Final template method prevents changes

## 🎯 When to Use Template Method

- ✅ Algorithm with common steps
- ✅ Want to avoid code duplication
- ✅ Want to control algorithm structure
- ✅ Subclasses implement specific steps

## 📊 Comparison

### Without Template Method (Duplication)
```java
// ❌ Code duplication
class CSVProcessor {
    void process() {
        validate();  // Duplicated
        readCSV();
        processCSV();
        save();  // Duplicated
    }
}

class JSONProcessor {
    void process() {
        validate();  // Duplicated
        readJSON();
        processJSON();
        save();  // Duplicated
    }
}
```

### With Template Method (Reuse)
```java
// ✅ Code reuse
abstract class Processor {
    final void process() {
        validate();  // Common
        read();
        processData();
        save();  // Common
    }
    abstract void read();
    abstract void processData();
}
```

