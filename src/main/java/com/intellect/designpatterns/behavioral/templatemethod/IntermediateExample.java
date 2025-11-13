package com.intellect.designpatterns.behavioral.templatemethod;

/**
 * INTERMEDIATE EXAMPLE: Template Method with Data Processing Pipeline
 * 
 * Real-world scenario: Data processing with different formats
 * - Template method defines algorithm skeleton
 * - Subclasses implement specific steps
 * - Common steps in base class
 * - Hook methods for customization
 * 
 * This demonstrates template method in a production scenario
 */
public class IntermediateExample {
    
    // ✅ Abstract class with template method
    abstract static class DataProcessor {
        // ✅ Template method - defines algorithm skeleton
        public final void processData(String input) {
            // Step 1: Validate input
            if (!validateInput(input)) {
                System.out.println("Input validation failed");
                return;
            }
            
            // Step 2: Read data (abstract - subclasses implement)
            String rawData = readData(input);
            
            // Step 3: Parse data (abstract - subclasses implement)
            Object parsedData = parseData(rawData);
            
            // Step 4: Process data (abstract - subclasses implement)
            Object processedData = processData(parsedData);
            
            // Step 5: Save data (abstract - subclasses implement)
            saveData(processedData);
            
            // Step 6: Cleanup (hook method - optional)
            cleanup();
        }
        
        // Common step - implemented in base class
        protected boolean validateInput(String input) {
            return input != null && !input.isEmpty();
        }
        
        // ✅ Abstract methods - subclasses must implement
        protected abstract String readData(String input);
        protected abstract Object parseData(String rawData);
        protected abstract Object processData(Object data);
        protected abstract void saveData(Object data);
        
        // ✅ Hook method - subclasses can override
        protected void cleanup() {
            // Default: do nothing
        }
    }
    
    // Concrete implementation: CSV processor
    static class CSVProcessor extends DataProcessor {
        @Override
        protected String readData(String input) {
            System.out.println("Reading CSV file: " + input);
            return "id,name,email\n1,John,john@example.com\n2,Jane,jane@example.com";
        }
        
        @Override
        protected Object parseData(String rawData) {
            System.out.println("Parsing CSV data...");
            return rawData.split("\n");
        }
        
        @Override
        protected Object processData(Object data) {
            System.out.println("Processing CSV data...");
            String[] lines = (String[]) data;
            return lines.length - 1;  // Return record count
        }
        
        @Override
        protected void saveData(Object data) {
            System.out.println("Saving CSV processed data: " + data + " records");
        }
    }
    
    // Concrete implementation: JSON processor
    static class JSONProcessor extends DataProcessor {
        @Override
        protected String readData(String input) {
            System.out.println("Reading JSON file: " + input);
            return "{\"users\":[{\"id\":1,\"name\":\"John\"},{\"id\":2,\"name\":\"Jane\"}]}";
        }
        
        @Override
        protected Object parseData(String rawData) {
            System.out.println("Parsing JSON data...");
            return rawData;  // Simplified
        }
        
        @Override
        protected Object processData(Object data) {
            System.out.println("Processing JSON data...");
            return ((String) data).length();
        }
        
        @Override
        protected void saveData(Object data) {
            System.out.println("Saving JSON processed data: " + data + " bytes");
        }
        
        // ✅ Override hook method
        @Override
        protected void cleanup() {
            System.out.println("Cleaning up JSON processor resources");
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Template Method: Data Processing ===");
        
        // ✅ Same algorithm, different implementations
        DataProcessor csvProcessor = new CSVProcessor();
        csvProcessor.processData("data.csv");
        
        System.out.println("\n--- JSON Processing ---");
        DataProcessor jsonProcessor = new JSONProcessor();
        jsonProcessor.processData("data.json");
        
        // ✅ Benefits:
        // 1. Code reuse - common steps in base class
        // 2. Algorithm structure - template method defines flow
        // 3. Flexibility - subclasses implement specific steps
        // 4. Hook methods - optional customization
    }
}

