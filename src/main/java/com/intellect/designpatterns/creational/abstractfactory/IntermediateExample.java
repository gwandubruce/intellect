package com.intellect.designpatterns.creational.abstractfactory;

/**
 * INTERMEDIATE EXAMPLE: Abstract Factory with UI Theme System
 * 
 * Real-world scenario: Cross-platform UI component factory
 * - Different themes (Light, Dark, High Contrast)
 * - Each theme has matching components (Button, Menu, Window)
 * - Components must work together (same theme)
 * 
 * This demonstrates Abstract Factory in a production scenario
 */
public class IntermediateExample {
    
    // UI Component interfaces
    interface Button {
        void render();
        String getTheme();
    }
    
    interface Menu {
        void render();
        String getTheme();
    }
    
    interface Window {
        void render();
        String getTheme();
    }
    
    // Light theme components
    static class LightButton implements Button {
        @Override
        public void render() {
            System.out.println("Rendering light theme button");
        }
        @Override
        public String getTheme() { return "Light"; }
    }
    
    static class LightMenu implements Menu {
        @Override
        public void render() {
            System.out.println("Rendering light theme menu");
        }
        @Override
        public String getTheme() { return "Light"; }
    }
    
    static class LightWindow implements Window {
        @Override
        public void render() {
            System.out.println("Rendering light theme window");
        }
        @Override
        public String getTheme() { return "Light"; }
    }
    
    // Dark theme components
    static class DarkButton implements Button {
        @Override
        public void render() {
            System.out.println("Rendering dark theme button");
        }
        @Override
        public String getTheme() { return "Dark"; }
    }
    
    static class DarkMenu implements Menu {
        @Override
        public void render() {
            System.out.println("Rendering dark theme menu");
        }
        @Override
        public String getTheme() { return "Dark"; }
    }
    
    static class DarkWindow implements Window {
        @Override
        public void render() {
            System.out.println("Rendering dark theme window");
        }
        @Override
        public String getTheme() { return "Dark"; }
    }
    
    // Abstract Factory interface
    interface UIFactory {
        Button createButton();
        Menu createMenu();
        Window createWindow();
    }
    
    // Concrete factories
    static class LightThemeFactory implements UIFactory {
        @Override
        public Button createButton() {
            return new LightButton();
        }
        
        @Override
        public Menu createMenu() {
            return new LightMenu();
        }
        
        @Override
        public Window createWindow() {
            return new LightWindow();
        }
    }
    
    static class DarkThemeFactory implements UIFactory {
        @Override
        public Button createButton() {
            return new DarkButton();
        }
        
        @Override
        public Menu createMenu() {
            return new DarkMenu();
        }
        
        @Override
        public Window createWindow() {
            return new DarkWindow();
        }
    }
    
    // Application using factory
    static class Application {
        private Button button;
        private Menu menu;
        private Window window;
        
        public Application(UIFactory factory) {
            // ✅ Factory ensures all components match
            this.button = factory.createButton();
            this.menu = factory.createMenu();
            this.window = factory.createWindow();
        }
        
        public void render() {
            window.render();
            menu.render();
            button.render();
            
            // Verify all components match
            if (button.getTheme().equals(menu.getTheme()) && 
                menu.getTheme().equals(window.getTheme())) {
                System.out.println("✓ All components match theme: " + button.getTheme());
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Abstract Factory: UI Theme System ===");
        
        // Create light theme application
        System.out.println("\n--- Light Theme Application ---");
        UIFactory lightFactory = new LightThemeFactory();
        Application lightApp = new Application(lightFactory);
        lightApp.render();
        
        // Create dark theme application
        System.out.println("\n--- Dark Theme Application ---");
        UIFactory darkFactory = new DarkThemeFactory();
        Application darkApp = new Application(darkFactory);
        darkApp.render();
        
        // ✅ Benefits:
        // 1. Ensures component consistency
        // 2. Easy theme switching
        // 3. No mismatched components
        // 4. Extensible (add new themes easily)
    }
}

