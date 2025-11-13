package com.intellect.designpatterns.behavioral.mediator;

import java.util.*;

/**
 * INTERMEDIATE EXAMPLE: Mediator with Event Bus
 * 
 * Real-world scenario: Component communication in UI framework
 * - Multiple UI components (Button, TextField, Checkbox)
 * - Components communicate through mediator
 * - Event-based communication
 * - Decoupled components
 * 
 * This demonstrates mediator in a production scenario
 */
public class IntermediateExample {
    
    // Mediator interface
    interface UIMediator {
        void notify(UIComponent component, String event, Object data);
        void register(UIComponent component);
    }
    
    // Component interface
    abstract static class UIComponent {
        protected UIMediator mediator;
        protected String name;
        
        public UIComponent(UIMediator mediator, String name) {
            this.mediator = mediator;
            this.name = name;
            mediator.register(this);
        }
        
        public abstract void handleEvent(String event, Object data);
        public String getName() { return name; }
    }
    
    // Concrete components
    static class Button extends UIComponent {
        private boolean enabled = true;
        
        public Button(UIMediator mediator, String name) {
            super(mediator, name);
        }
        
        public void click() {
            if (enabled) {
                System.out.println(name + " clicked");
                mediator.notify(this, "click", null);
            }
        }
        
        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }
        
        @Override
        public void handleEvent(String event, Object data) {
            if ("textChanged".equals(event)) {
                // Enable button when text field has content
                setEnabled(data != null && !data.toString().isEmpty());
            }
        }
    }
    
    static class TextField extends UIComponent {
        private String text = "";
        
        public TextField(UIMediator mediator, String name) {
            super(mediator, name);
        }
        
        public void setText(String text) {
            this.text = text;
            System.out.println(name + " text changed: " + text);
            mediator.notify(this, "textChanged", text);
        }
        
        public String getText() {
            return text;
        }
        
        @Override
        public void handleEvent(String event, Object data) {
            // Handle events from other components
        }
    }
    
    static class Checkbox extends UIComponent {
        private boolean checked = false;
        
        public Checkbox(UIMediator mediator, String name) {
            super(mediator, name);
        }
        
        public void toggle() {
            checked = !checked;
            System.out.println(name + " toggled: " + checked);
            mediator.notify(this, "toggled", checked);
        }
        
        public boolean isChecked() {
            return checked;
        }
        
        @Override
        public void handleEvent(String event, Object data) {
            // Handle events from other components
        }
    }
    
    // ✅ Concrete mediator
    static class FormMediator implements UIMediator {
        private Map<String, UIComponent> components = new HashMap<>();
        
        @Override
        public void register(UIComponent component) {
            components.put(component.getName(), component);
        }
        
        @Override
        public void notify(UIComponent component, String event, Object data) {
            // ✅ Mediator coordinates communication
            if ("click".equals(event) && "submitButton".equals(component.getName())) {
                // Submit button clicked - validate form
                TextField emailField = (TextField) components.get("emailField");
                Checkbox termsCheckbox = (Checkbox) components.get("termsCheckbox");
                
                if (emailField.getText().isEmpty()) {
                    System.out.println("Error: Email is required");
                } else if (!termsCheckbox.isChecked()) {
                    System.out.println("Error: Must accept terms");
                } else {
                    System.out.println("Form submitted successfully!");
                }
            } else if ("textChanged".equals(event)) {
                // Notify button to enable/disable
                Button submitButton = (Button) components.get("submitButton");
                if (submitButton != null) {
                    submitButton.handleEvent(event, data);
                }
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Mediator: UI Form ===");
        
        UIMediator mediator = new FormMediator();
        
        TextField emailField = new TextField(mediator, "emailField");
        Checkbox termsCheckbox = new Checkbox(mediator, "termsCheckbox");
        Button submitButton = new Button(mediator, "submitButton");
        
        // ✅ Components communicate through mediator
        emailField.setText("user@example.com");
        termsCheckbox.toggle();
        submitButton.click();
        
        // ✅ Benefits:
        // 1. Decoupled components - don't know each other
        // 2. Centralized communication - mediator coordinates
        // 3. Easy to add new components
        // 4. Single point of control
    }
}

