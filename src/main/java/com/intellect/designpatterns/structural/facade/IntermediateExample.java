package com.intellect.designpatterns.structural.facade;

/**
 * INTERMEDIATE EXAMPLE: Facade with API Gateway Pattern
 * 
 * Real-world scenario: E-commerce API Gateway
 * - Complex subsystems (Payment, Inventory, Shipping, Notification)
 * - Facade provides simple unified API
 * - Transaction management
 * - Error handling and rollback
 * 
 * This demonstrates facade in a production scenario
 */
public class IntermediateExample {
    
    // Complex subsystems
    static class PaymentService {
        public boolean processPayment(String orderId, double amount) {
            System.out.println("Processing payment for order " + orderId + ": $" + amount);
            return true;
        }
        
        public void refund(String orderId) {
            System.out.println("Refunding payment for order " + orderId);
        }
    }
    
    static class InventoryService {
        public boolean checkAvailability(String productId, int quantity) {
            System.out.println("Checking availability: " + productId + " x" + quantity);
            return true;
        }
        
        public void reserveItems(String productId, int quantity) {
            System.out.println("Reserving items: " + productId + " x" + quantity);
        }
        
        public void releaseItems(String productId, int quantity) {
            System.out.println("Releasing items: " + productId + " x" + quantity);
        }
    }
    
    static class ShippingService {
        public String createShipment(String orderId, String address) {
            System.out.println("Creating shipment for order " + orderId + " to " + address);
            return "SHIP-" + orderId;
        }
        
        public void cancelShipment(String shipmentId) {
            System.out.println("Cancelling shipment " + shipmentId);
        }
    }
    
    static class NotificationService {
        public void sendEmail(String email, String message) {
            System.out.println("Sending email to " + email + ": " + message);
        }
        
        public void sendSMS(String phone, String message) {
            System.out.println("Sending SMS to " + phone + ": " + message);
        }
    }
    
    // ✅ Facade - simple interface to complex subsystems
    static class OrderFacade {
        private PaymentService paymentService;
        private InventoryService inventoryService;
        private ShippingService shippingService;
        private NotificationService notificationService;
        
        public OrderFacade() {
            this.paymentService = new PaymentService();
            this.inventoryService = new InventoryService();
            this.shippingService = new ShippingService();
            this.notificationService = new NotificationService();
        }
        
        // ✅ Simple method hides complexity
        public boolean placeOrder(String orderId, String productId, int quantity, 
                                 double amount, String email, String address) {
            try {
                // Step 1: Check inventory
                if (!inventoryService.checkAvailability(productId, quantity)) {
                    return false;
                }
                
                // Step 2: Reserve items
                inventoryService.reserveItems(productId, quantity);
                
                // Step 3: Process payment
                if (!paymentService.processPayment(orderId, amount)) {
                    inventoryService.releaseItems(productId, quantity);
                    return false;
                }
                
                // Step 4: Create shipment
                String shipmentId = shippingService.createShipment(orderId, address);
                
                // Step 5: Send notifications
                notificationService.sendEmail(email, "Order " + orderId + " placed successfully");
                
                return true;
            } catch (Exception e) {
                // Rollback on error
                rollbackOrder(orderId, productId, quantity);
                return false;
            }
        }
        
        private void rollbackOrder(String orderId, String productId, int quantity) {
            System.out.println("Rolling back order " + orderId);
            paymentService.refund(orderId);
            inventoryService.releaseItems(productId, quantity);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Facade: Order Processing ===");
        
        // ✅ Client uses simple facade interface
        OrderFacade facade = new OrderFacade();
        
        boolean success = facade.placeOrder(
            "ORD-001",
            "PROD-123",
            2,
            99.99,
            "customer@example.com",
            "123 Main St"
        );
        
        System.out.println("Order placed: " + success);
        
        // ✅ Benefits:
        // 1. Simple interface - hides complexity
        // 2. Transaction management - handles rollback
        // 3. Error handling - centralized
        // 4. Easy to use - one method call
    }
}

