package com.intellect.designpatterns.behavioral.templatemethod;

/**
 * TEMPLATE METHOD PATTERN
 * 
 * Story: Recipe template - fixed steps, variable ingredients
 */
public class SimpleExample {
    
    // Abstract class with template method
    abstract static class DataProcessor {
        // Template method - defines algorithm structure
        public final void process() {
            readData();
            processData();
            saveData();
        }
        
        // Fixed step
        private void readData() {
            System.out.println("Reading data from source...");
        }
        
        // Variable step - subclasses implement
        protected abstract void processData();
        
        // Fixed step
        private void saveData() {
            System.out.println("Saving processed data...");
        }
    }
    
    // Concrete implementation 1
    static class CSVProcessor extends DataProcessor {
        @Override
        protected void processData() {
            System.out.println("Processing CSV data...");
        }
    }
    
    // Concrete implementation 2
    static class XMLProcessor extends DataProcessor {
        @Override
        protected void processData() {
            System.out.println("Processing XML data...");
        }
    }
    
    public static void main(String[] args) {
        DataProcessor csv = new CSVProcessor();
        csv.process();
        
        System.out.println();
        
        DataProcessor xml = new XMLProcessor();
        xml.process();
    }
}

