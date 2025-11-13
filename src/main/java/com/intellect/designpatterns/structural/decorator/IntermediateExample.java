package com.intellect.designpatterns.structural.decorator;

/**
 * INTERMEDIATE EXAMPLE: Decorator with Multiple Decorators and Ordering
 * 
 * Real-world scenario: Text formatting with multiple decorators
 * - Base text component
 * - Multiple decorators (Bold, Italic, Underline, Color)
 * - Decorators can be stacked
 * - Order matters (decorators applied in sequence)
 * 
 * This demonstrates decorator in a production scenario
 */
public class IntermediateExample {
    
    // Component interface
    interface TextComponent {
        String render();
        String getText();
    }
    
    // Concrete component
    static class PlainText implements TextComponent {
        private String text;
        
        public PlainText(String text) {
            this.text = text;
        }
        
        @Override
        public String render() {
            return text;
        }
        
        @Override
        public String getText() {
            return text;
        }
    }
    
    // ✅ Base decorator
    abstract static class TextDecorator implements TextComponent {
        protected TextComponent component;
        
        public TextDecorator(TextComponent component) {
            this.component = component;
        }
        
        @Override
        public String getText() {
            return component.getText();
        }
    }
    
    // Concrete decorators
    static class BoldDecorator extends TextDecorator {
        public BoldDecorator(TextComponent component) {
            super(component);
        }
        
        @Override
        public String render() {
            return "<b>" + component.render() + "</b>";
        }
    }
    
    static class ItalicDecorator extends TextDecorator {
        public ItalicDecorator(TextComponent component) {
            super(component);
        }
        
        @Override
        public String render() {
            return "<i>" + component.render() + "</i>";
        }
    }
    
    static class UnderlineDecorator extends TextDecorator {
        public UnderlineDecorator(TextComponent component) {
            super(component);
        }
        
        @Override
        public String render() {
            return "<u>" + component.render() + "</u>";
        }
    }
    
    static class ColorDecorator extends TextDecorator {
        private String color;
        
        public ColorDecorator(TextComponent component, String color) {
            super(component);
            this.color = color;
        }
        
        @Override
        public String render() {
            return "<span style='color:" + color + "'>" + component.render() + "</span>";
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Decorator: Text Formatting ===");
        
        // ✅ Stack decorators - order matters
        TextComponent text = new PlainText("Hello World");
        
        // Apply multiple decorators
        text = new BoldDecorator(text);
        text = new ItalicDecorator(text);
        text = new ColorDecorator(text, "red");
        
        System.out.println("Formatted text: " + text.render());
        
        // ✅ Different order = different result
        TextComponent text2 = new PlainText("Hello World");
        text2 = new ColorDecorator(text2, "blue");
        text2 = new ItalicDecorator(text2);
        text2 = new BoldDecorator(text2);
        
        System.out.println("Different order: " + text2.render());
        
        // ✅ Benefits:
        // 1. Dynamic behavior addition
        // 2. Stackable decorators
        // 3. Flexible combinations
        // 4. No class explosion
    }
}

