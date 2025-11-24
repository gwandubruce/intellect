# Encapsulation - Active Recall Exercises

## 🧠 Active Recall Questions

Answer these questions without looking at the code. This forces your brain to retrieve information, strengthening memory.

### Level 1: Basic Understanding

1. **What is encapsulation?**
   - [ ] Hiding data in private fields
   - [ ] Bundling data and methods together
   - [ ] Both of the above
   - [ ] None of the above

2. **Why do we use private fields?**
   - [ ] To make code faster
   - [ ] To protect data integrity and control access
   - [ ] To reduce memory usage
   - [ ] Because Java requires it

3. **What is the purpose of getters and setters?**
   - [ ] To make code longer
   - [ ] To provide controlled access to private fields
   - [ ] To improve performance
   - [ ] They are optional

### Level 2: Application

4. **You have a class with a public field `age`. How would you encapsulate it?**
   ```java
   // Write your answer here:
   ```

5. **What validation would you add to a `setAge(int age)` method?**
   ```java
   // Write your answer here:
   ```

6. **You have a method that returns a List. How can you prevent external code from modifying it?**
   ```java
   // Write your answer here:
   ```

### Level 3: Analysis

7. **Identify the problems in this code:**
   ```java
   public class Student {
       public String name;
       public int age;
       public List<String> courses;
       
       public List<String> getCourses() {
           return courses;
       }
   }
   ```
   **Problems:**
   - 
   - 
   - 

8. **Refactor this code to use proper encapsulation:**
   ```java
   public class BankAccount {
       public double balance;
       public String accountNumber;
       
       public void deposit(double amount) {
           balance += amount;
       }
   }
   ```
   **Your refactored code:**
   ```java
   
   ```

### Level 4: Design

9. **Design a `Temperature` class with proper encapsulation:**
   - Temperature should be in Celsius
   - Should not allow temperatures below absolute zero (-273.15°C)
   - Should provide methods to get temperature in Celsius and Fahrenheit
   - Temperature should be immutable after creation
   
   ```java
   // Write your design here:
   ```

10. **Design a `ShoppingCart` class:**
    - Should contain a list of items
    - Should not allow direct modification of the item list
    - Should provide methods to add/remove items
    - Should calculate total price
    - Should prevent adding null items
    
    ```java
    // Write your design here:
    ```

## 🎯 Interview Questions

### Question 1: Explain Encapsulation
**Answer Framework:**
1. Definition (bundling + hiding)
2. Why it's important (data protection, controlled access)
3. How to implement (private fields, getters/setters)
4. Benefits (maintainability, flexibility)

**Your Answer:**
```
Write your answer here (aim for 2-3 minutes of explanation):
```

---

### Question 2: What's the difference between private and public?
**Answer Framework:**
1. Visibility scope
2. When to use each
3. Examples

**Your Answer:**
```
Write your answer here:
```

---

### Question 3: Why use getters/setters instead of public fields?
**Answer Framework:**
1. Validation
2. Future flexibility
3. Logging/auditing
4. Computed properties

**Your Answer:**
```
Write your answer here:
```

---

### Question 4: What is defensive copying?
**Answer Framework:**
1. Problem it solves
2. How to implement
3. When to use

**Your Answer:**
```
Write your answer here:
```

## 🔍 Code Review Exercise

Review this code and identify all encapsulation violations:

```java
public class Employee {
    public String name;
    public int age;
    public double salary;
    public List<String> skills;
    public Department department;
    
    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.skills = new ArrayList<>();
    }
    
    public List<String> getSkills() {
        return skills;
    }
    
    public Department getDepartment() {
        return department;
    }
    
    public void setDepartment(Department dept) {
        this.department = dept;
    }
    
    public void addSkill(String skill) {
        skills.add(skill);
    }
}
```

**Issues Found:**
1. 
2. 
3. 
4. 
5. 

## 💡 Reflection Questions

1. **When would you make a field public instead of private?**
   - Answer: 

2. **What's the trade-off between making everything private vs having some public fields?**
   - Answer: 

3. **How does encapsulation relate to other OOP principles?**
   - Answer: 

## ✅ Self-Check

After completing exercises, check:
- [ ] I can explain encapsulation without looking at notes
- [ ] I can identify encapsulation violations in code
- [ ] I can refactor code to use proper encapsulation
- [ ] I understand when to use private vs public
- [ ] I know how to implement defensive copying
- [ ] I can design classes with proper encapsulation

## 📚 Further Practice

1. Find 3 classes in a real project and identify encapsulation issues
2. Refactor one of them to use proper encapsulation
3. Write unit tests that verify encapsulation is working (can't access private fields)
4. Design a new class from scratch using encapsulation principles

