# Single Responsibility Principle - Active Recall Exercises

## 🧠 Active Recall Questions

### Level 1: Basic Understanding

1. **What does SRP stand for?**
   - [ ] Single Resource Pattern
   - [ ] Single Responsibility Principle
   - [ ] Simple Resource Protocol
   - [ ] None of the above

2. **What is the core idea of SRP?**
   - [ ] One class should do one thing
   - [ ] One class should have one reason to change
   - [ ] Both of the above
   - [ ] None of the above

3. **What is a good analogy for SRP?**
   - [ ] Restaurant staff - each person has one job
   - [ ] Swiss Army knife - does everything
   - [ ] Library - all books together
   - [ ] None of the above

### Level 2: Application

4. **Identify SRP violations in this code:**
   ```java
   class Order {
       void calculateTotal() { }
       void saveToDatabase() { }
       void sendEmail() { }
       void printReceipt() { }
       void validatePayment() { }
   }
   ```
   **Violations:**
   - 
   - 
   - 

5. **How would you refactor the Order class to follow SRP?**
   ```java
   // Write your refactored code:
   ```

### Level 3: Analysis

6. **Does this class violate SRP? Why or why not?**
   ```java
   class Calculator {
       int add(int a, int b) { return a + b; }
       int subtract(int a, int b) { return a - b; }
       int multiply(int a, int b) { return a * b; }
       int divide(int a, int b) { return a / b; }
   }
   ```
   **Answer:**
   - 

7. **How many responsibilities does this class have?**
   ```java
   class UserManager {
       void createUser() { }
       void validateUser() { }
       void saveUser() { }
       void sendWelcomeEmail() { }
       void logUserCreation() { }
       void generateUserReport() { }
   }
   ```
   **Answer:**
   - 

## 🎯 Interview Questions

### Question 1: Explain SRP
**Your Answer:**
```
Write your answer here (2-3 minutes):
```

### Question 2: How do you identify SRP violations?
**Your Answer:**
```
Write your answer here:
```

### Question 3: What are the benefits of following SRP?
**Your Answer:**
```
Write your answer here:
```

## ✅ Self-Check
- [ ] I can explain SRP without notes
- [ ] I can identify SRP violations in code
- [ ] I can refactor code to follow SRP
- [ ] I understand the benefits of SRP

