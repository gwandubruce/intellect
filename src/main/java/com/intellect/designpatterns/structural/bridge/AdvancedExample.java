package com.intellect.designpatterns.structural.bridge;

import java.util.*;

/**
 * ADVANCED EXAMPLE: Bridge with Plugin Architecture
 * 
 * Advanced scenario: Cross-platform rendering engine
 * - Different platforms (Windows, Mac, Linux)
 * - Different rendering APIs (OpenGL, DirectX, Vulkan)
 * - Abstraction and implementation vary independently
 * - Plugin system for extensibility
 * 
 * This demonstrates advanced bridge patterns
 */
public class AdvancedExample {
    
    // Implementation hierarchy - Rendering APIs
    interface RenderingAPI {
        void initialize();
        void renderShape(String shape, double x, double y);
        void setColor(String color);
        void cleanup();
        String getAPIName();
    }
    
    static class OpenGLAPI implements RenderingAPI {
        @Override
        public void initialize() {
            System.out.println("OpenGL: Initializing");
        }
        
        @Override
        public void renderShape(String shape, double x, double y) {
            System.out.println("OpenGL: Rendering " + shape + " at (" + x + ", " + y + ")");
        }
        
        @Override
        public void setColor(String color) {
            System.out.println("OpenGL: Setting color to " + color);
        }
        
        @Override
        public void cleanup() {
            System.out.println("OpenGL: Cleaning up");
        }
        
        @Override
        public String getAPIName() {
            return "OpenGL";
        }
    }
    
    static class DirectXAPI implements RenderingAPI {
        @Override
        public void initialize() {
            System.out.println("DirectX: Initializing");
        }
        
        @Override
        public void renderShape(String shape, double x, double y) {
            System.out.println("DirectX: Rendering " + shape + " at (" + x + ", " + y + ")");
        }
        
        @Override
        public void setColor(String color) {
            System.out.println("DirectX: Setting color to " + color);
        }
        
        @Override
        public void cleanup() {
            System.out.println("DirectX: Cleaning up");
        }
        
        @Override
        public String getAPIName() {
            return "DirectX";
        }
    }
    
    // Abstraction hierarchy - Shapes
    abstract static class Shape {
        // ✅ Bridge: Reference to implementation
        protected RenderingAPI api;
        protected double x, y;
        protected String color;
        
        public Shape(RenderingAPI api, double x, double y) {
            this.api = api;
            this.x = x;
            this.y = y;
            this.color = "black";
        }
        
        public void setColor(String color) {
            this.color = color;
            api.setColor(color);
        }
        
        public abstract void draw();
        public abstract void resize(double factor);
    }
    
    static class Circle extends Shape {
        private double radius;
        
        public Circle(RenderingAPI api, double x, double y, double radius) {
            super(api, x, y);
            this.radius = radius;
        }
        
        @Override
        public void draw() {
            api.renderShape("Circle (radius=" + radius + ")", x, y);
        }
        
        @Override
        public void resize(double factor) {
            radius *= factor;
        }
    }
    
    static class Rectangle extends Shape {
        private double width, height;
        
        public Rectangle(RenderingAPI api, double x, double y, double width, double height) {
            super(api, x, y);
            this.width = width;
            this.height = height;
        }
        
        @Override
        public void draw() {
            api.renderShape("Rectangle (" + width + "x" + height + ")", x, y);
        }
        
        @Override
        public void resize(double factor) {
            width *= factor;
            height *= factor;
        }
    }
    
    // ✅ Shape renderer using bridge
    static class ShapeRenderer {
        private RenderingAPI api;
        
        public ShapeRenderer(RenderingAPI api) {
            this.api = api;
            api.initialize();
        }
        
        public void render(Shape shape) {
            shape.draw();
        }
        
        public void cleanup() {
            api.cleanup();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Bridge: Rendering Engine ===");
        
        // ✅ Any shape can use any rendering API
        RenderingAPI opengl = new OpenGLAPI();
        RenderingAPI directx = new DirectXAPI();
        
        Shape circle1 = new Circle(opengl, 10, 20, 5);
        circle1.setColor("red");
        circle1.draw();
        
        Shape circle2 = new Circle(directx, 30, 40, 5);
        circle2.setColor("blue");
        circle2.draw();
        
        Shape rect1 = new Rectangle(opengl, 50, 60, 10, 20);
        rect1.draw();
        
        // ✅ Benefits:
        // 1. Platform independence - shapes work with any API
        // 2. API independence - APIs work with any shape
        // 3. No class explosion
        // 4. Runtime binding
    }
}

