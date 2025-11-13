# Why Adding Operations to Structure is Bad

## 🚫 Core Problems

### 1. **Violates Open/Closed Principle**
- **Problem**: Must modify structure to add operations
- **Impact**: Open for modification, not extension
- **Example**: Adding export operation requires modifying all element classes

### 2. **Operations Mixed with Structure**
- **Problem**: Operations scattered across element classes
- **Impact**: Hard to maintain, understand
- **Example**: Export logic in Text, Image, Table classes

### 3. **Hard to Add New Operations**
- **Problem**: Must modify all element classes
- **Impact**: Time-consuming, error-prone
- **Example**: Adding validation requires changing all classes

### 4. **No Type-Safe Operations**
- **Problem**: Operations must check element type
- **Impact**: Runtime type checking, unsafe
- **Example**: if (element instanceof Text) { ... }

## ✅ How Visitor Solves These

1. **Open/Closed**: Add operations without modifying structure
2. **Separation**: Operations in visitor classes
3. **Easy Extension**: Add new visitors easily
4. **Type-Safe**: Visitor methods for each element type

## 🎯 When to Use Visitor

- ✅ Need to add operations without modifying structure
- ✅ Structure is stable, operations vary
- ✅ Need type-safe operations
- ✅ Operations on complex structure

## 📊 Comparison

### Without Visitor (Operations in Structure)
```java
// ❌ Operations in element classes
class Text {
    void exportToPDF() { ... }
    void exportToHTML() { ... }
    void validate() { ... }
}
```

### With Visitor (Operations Separated)
```java
// ✅ Operations in visitors
class Text {
    void accept(Visitor v) { v.visit(this); }
}
class PDFExporter implements Visitor {
    void visit(Text t) { ... }
}
```
