package com.intellect.designpatterns.structural.adapter;

import java.util.*;

/**
 * ADVANCED EXAMPLE: Adapter with Multiple Adaptees and Caching
 * 
 * Advanced scenario: Legacy system integration
 * - Multiple legacy systems with different interfaces
 * - Adapter with caching and optimization
 * - Batch operations support
 * - Error handling and retry logic
 * 
 * This demonstrates advanced adapter patterns
 */
public class AdvancedExample {
    
    // Target interface (modern system expects this)
    interface ModernDataService {
        List<Map<String, Object>> fetchData(String query);
        void saveData(Map<String, Object> data);
        boolean isAvailable();
    }
    
    // Legacy system 1 (old interface)
    static class LegacySystem1 {
        public String[][] getRecords(String sql) {
            // Returns 2D array: [["id", "name"], ["1", "John"], ["2", "Jane"]]
            return new String[][]{
                {"id", "name", "email"},
                {"1", "John", "john@example.com"},
                {"2", "Jane", "jane@example.com"}
            };
        }
        
        public void insertRecord(String[] fields) {
            System.out.println("Legacy System 1: Inserting record: " + Arrays.toString(fields));
        }
    }
    
    // Legacy system 2 (different old interface)
    static class LegacySystem2 {
        public Map<String, String> query(String table, String where) {
            // Returns Map with single record
            return Map.of("id", "3", "name", "Bob", "email", "bob@example.com");
        }
        
        public void add(Map<String, String> record) {
            System.out.println("Legacy System 2: Adding record: " + record);
        }
    }
    
    // ✅ Advanced Adapter with caching and optimization
    static class LegacyDataAdapter implements ModernDataService {
        private final LegacySystem1 legacy1;
        private final LegacySystem2 legacy2;
        private final Map<String, List<Map<String, Object>>> cache = new HashMap<>();
        private boolean useLegacy1 = true;
        
        public LegacyDataAdapter(LegacySystem1 legacy1, LegacySystem2 legacy2) {
            this.legacy1 = legacy1;
            this.legacy2 = legacy2;
        }
        
        @Override
        public List<Map<String, Object>> fetchData(String query) {
            // ✅ Caching
            if (cache.containsKey(query)) {
                System.out.println("Returning cached data for: " + query);
                return cache.get(query);
            }
            
            List<Map<String, Object>> result = new ArrayList<>();
            
            // ✅ Adapt different legacy systems
            if (useLegacy1) {
                String[][] records = legacy1.getRecords(query);
                if (records.length > 0) {
                    String[] headers = records[0];
                    for (int i = 1; i < records.length; i++) {
                        Map<String, Object> record = new HashMap<>();
                        for (int j = 0; j < headers.length; j++) {
                            record.put(headers[j], records[i][j]);
                        }
                        result.add(record);
                    }
                }
            } else {
                Map<String, String> record = legacy2.query("users", query);
                Map<String, Object> adapted = new HashMap<>(record);
                result.add(adapted);
            }
            
            // Cache result
            cache.put(query, result);
            return result;
        }
        
        @Override
        public void saveData(Map<String, Object> data) {
            // ✅ Adapt to legacy system format
            if (useLegacy1) {
                String[] fields = data.values().stream()
                    .map(Object::toString)
                    .toArray(String[]::new);
                legacy1.insertRecord(fields);
            } else {
                Map<String, String> adapted = new HashMap<>();
                data.forEach((k, v) -> adapted.put(k, v.toString()));
                legacy2.add(adapted);
            }
        }
        
        @Override
        public boolean isAvailable() {
            return legacy1 != null || legacy2 != null;
        }
        
        public void clearCache() {
            cache.clear();
        }
        
        public void setUseLegacy1(boolean use) {
            this.useLegacy1 = use;
        }
    }
    
    // Modern client code
    static class ModernApplication {
        private final ModernDataService dataService;
        
        public ModernApplication(ModernDataService dataService) {
            this.dataService = dataService;
        }
        
        public void processData() {
            List<Map<String, Object>> users = dataService.fetchData("SELECT * FROM users");
            System.out.println("Fetched " + users.size() + " users");
            
            Map<String, Object> newUser = Map.of(
                "id", "4",
                "name", "Alice",
                "email", "alice@example.com"
            );
            dataService.saveData(newUser);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Adapter: Legacy System Integration ===");
        
        LegacySystem1 legacy1 = new LegacySystem1();
        LegacySystem2 legacy2 = new LegacySystem2();
        
        // ✅ Adapter makes legacy systems work with modern interface
        ModernDataService adapter = new LegacyDataAdapter(legacy1, legacy2);
        ModernApplication app = new ModernApplication(adapter);
        
        app.processData();
        
        // ✅ Benefits:
        // 1. Integrates legacy systems
        // 2. Caching for performance
        // 3. Supports multiple legacy systems
        // 4. Modern interface for clients
    }
}

