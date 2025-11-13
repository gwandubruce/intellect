package com.intellect.designpatterns.behavioral.templatemethod;

import java.util.*;

/**
 * ADVANCED EXAMPLE: Template Method with Strategy and Hooks
 * 
 * Advanced scenario: Build pipeline with multiple stages
 * - Template method with strategy integration
 * - Multiple hook points
 * - Conditional steps
 * - Pipeline composition
 * 
 * This demonstrates advanced template method patterns
 */
public class AdvancedExample {
    
    // Strategy for different build types
    interface BuildStrategy {
        void compile();
        void test();
        void packageArtifact();
    }
    
    // ✅ Abstract build pipeline with template method
    abstract static class BuildPipeline {
        protected BuildStrategy strategy;
        
        public BuildPipeline(BuildStrategy strategy) {
            this.strategy = strategy;
        }
        
        // ✅ Template method - defines build process
        public final void build() {
            System.out.println("=== Starting Build Pipeline ===");
            
            // Step 1: Pre-build hook
            preBuild();
            
            // Step 2: Fetch dependencies
            fetchDependencies();
            
            // Step 3: Compile (uses strategy)
            strategy.compile();
            
            // Step 4: Run tests (conditional)
            if (shouldRunTests()) {
                strategy.test();
            }
            
            // Step 5: Package (uses strategy)
            strategy.packageArtifact();
            
            // Step 6: Post-build hook
            postBuild();
            
            System.out.println("=== Build Pipeline Complete ===\n");
        }
        
        // Common step
        protected void fetchDependencies() {
            System.out.println("Fetching dependencies...");
        }
        
        // ✅ Hook methods - subclasses can override
        protected void preBuild() {
            // Default: do nothing
        }
        
        protected boolean shouldRunTests() {
            return true;  // Default: run tests
        }
        
        protected void postBuild() {
            // Default: do nothing
        }
    }
    
    // Concrete pipeline: Development build
    static class DevelopmentBuild extends BuildPipeline {
        public DevelopmentBuild(BuildStrategy strategy) {
            super(strategy);
        }
        
        @Override
        protected void preBuild() {
            System.out.println("Development build: Skipping optimizations");
        }
        
        @Override
        protected boolean shouldRunTests() {
            return false;  // Skip tests in dev build
        }
        
        @Override
        protected void postBuild() {
            System.out.println("Development build: Deploying to dev server");
        }
    }
    
    // Concrete pipeline: Production build
    static class ProductionBuild extends BuildPipeline {
        public ProductionBuild(BuildStrategy strategy) {
            super(strategy);
        }
        
        @Override
        protected void preBuild() {
            System.out.println("Production build: Enabling optimizations");
        }
        
        @Override
        protected boolean shouldRunTests() {
            return true;  // Always run tests in production
        }
        
        @Override
        protected void postBuild() {
            System.out.println("Production build: Running security scans");
            System.out.println("Production build: Deploying to production");
        }
    }
    
    // Concrete strategies
    static class JavaBuildStrategy implements BuildStrategy {
        @Override
        public void compile() {
            System.out.println("Compiling Java code...");
        }
        
        @Override
        public void test() {
            System.out.println("Running JUnit tests...");
        }
        
        @Override
        public void packageArtifact() {
            System.out.println("Packaging JAR file...");
        }
    }
    
    static class JavaScriptBuildStrategy implements BuildStrategy {
        @Override
        public void compile() {
            System.out.println("Transpiling TypeScript...");
        }
        
        @Override
        public void test() {
            System.out.println("Running Jest tests...");
        }
        
        @Override
        public void packageArtifact() {
            System.out.println("Bundling with Webpack...");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Template Method: Build Pipeline ===");
        
        // ✅ Template method with strategy
        BuildPipeline devBuild = new DevelopmentBuild(new JavaBuildStrategy());
        devBuild.build();
        
        BuildPipeline prodBuild = new ProductionBuild(new JavaScriptBuildStrategy());
        prodBuild.build();
        
        // ✅ Benefits:
        // 1. Algorithm structure - template method defines flow
        // 2. Strategy integration - different build strategies
        // 3. Hook methods - customizable steps
        // 4. Code reuse - common steps in base class
    }
}

