package com.intellect.principles.solid.open.closed;

/**
 * BAD EXAMPLE: Violating Open/Closed Principle
 * 
 * Story: Modifying existing code every time you need a new feature
 * - Like rebuilding a house to add a room instead of adding an extension
 * 
 * Must modify existing code to add new functionality - risky and error-prone!
 */
public class BadExample {
    
    // ❌ BAD: Must modify this class to add new shapes
    static class AreaCalculator {
        public double calculateArea(String shapeType, double... dimensions) {
            // ❌ PROBLEM: Must modify this method to add new shapes
            return switch (shapeType.toLowerCase()) {
                case "rectangle" -> {
                    double width = dimensions[0];
                    double height = dimensions[1];
                    yield width * height;
                }
                case "circle" -> {
                    double radius = dimensions[0];
                    yield Math.PI * radius * radius;
                }
                // ❌ To add triangle, must modify this method!
                // case "triangle" -> { ... }
                default -> throw new IllegalArgumentException("Unknown shape: " + shapeType);
            };
        }
    }
    
    // ❌ BAD: Must modify this class to add new payment methods
    static class PaymentProcessor {
        public void processPayment(String paymentType, double amount) {
            // ❌ PROBLEM: Must modify this method to add new payment types
            switch (paymentType.toLowerCase()) {
                case "creditcard":
                    System.out.println("Processing credit card payment: $" + amount);
                    // Credit card processing logic
                    break;
                case "paypal":
                    System.out.println("Processing PayPal payment: $" + amount);
                    // PayPal processing logic
                    break;
                // ❌ To add Bitcoin, must modify this method!
                // case "bitcoin": ...
                default:
                    throw new IllegalArgumentException("Unknown payment type: " + paymentType);
            }
        }
    }
    
    // ❌ BAD: Must modify this class to add new discount types
    static class DiscountCalculator {
        public double calculateDiscount(String customerType, double amount) {
            // ❌ PROBLEM: Must modify this method to add new customer types
            return switch (customerType.toLowerCase()) {
                case "regular" -> amount * 0.0;  // No discount
                case "premium" -> amount * 0.1;  // 10% discount
                case "vip" -> amount * 0.2;      // 20% discount
                // ❌ To add "gold" customer, must modify this method!
                default -> throw new IllegalArgumentException("Unknown customer type: " + customerType);
            };
        }
    }
    
    public static void main(String[] args) {
        AreaCalculator calculator = new AreaCalculator();
        
        // Works for existing shapes
        double rectArea = calculator.calculateArea("rectangle", 5.0, 4.0);
        double circleArea = calculator.calculateArea("circle", 3.0);
        
        System.out.println("Rectangle area: " + rectArea);
        System.out.println("Circle area: " + circleArea);
        
        // ❌ PROBLEM: To add triangle, must modify AreaCalculator class!
        // This breaks existing code, requires retesting everything
        // Risk of introducing bugs in existing functionality
        
        System.out.println("\n❌ Problems with this design:");
        System.out.println("1. Must modify existing code to add new features");
        System.out.println("2. Risk of breaking existing functionality");
        System.out.println("3. Must retest all existing code");
        System.out.println("4. Violates Open/Closed Principle");
        System.out.println("5. Code becomes harder to maintain over time");
    }
}

/**
 * SUMMARY OF PROBLEMS:
 * 
 * 1. ❌ Must Modify Existing Code: Can't add features without changing working code
 * 2. ❌ Risk of Breaking Things: Changes might break existing functionality
 * 3. ❌ Requires Retesting: All existing code must be retested
 * 4. ❌ Violates OCP: Not open for extension, requires modification
 * 5. ❌ Hard to Maintain: Code becomes complex with many if/switch statements
 */

