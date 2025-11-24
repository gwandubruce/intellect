package com.intellect.messaging.kafka;

import java.util.*;

/**
 * KAFKA SCHEMA REGISTRY
 * 
 * Memory Aid: "Data Dictionary" - Centralized schema definitions
 * 
 * Key Concepts:
 * 1. Schema Registry - Centralized schema storage
 * 2. Avro Schemas - Binary format with schema
 * 3. Schema Evolution - Schema changes over time
 * 4. Compatibility - Backward/forward compatibility
 * 5. Serialization/Deserialization - Convert to/from Avro
 */
public class KafkaSchemaRegistry {
    
    /**
     * ✅ GOOD: Avro Schema Definition
     * 
     * Define schema for messages
     */
    static class AvroSchemaExample {
        
        public void defineAvroSchema() {
            // ✅ GOOD: Avro schema definition (JSON format)
            String schemaJson = """
                {
                  "type": "record",
                  "name": "User",
                  "fields": [
                    {"name": "id", "type": "long"},
                    {"name": "name", "type": "string"},
                    {"name": "email", "type": "string"},
                    {"name": "age", "type": ["int", "null"]}
                  ]
                }
                """;
            
            // ✅ Benefits:
            // - Type safety
            // - Compact binary format
            // - Schema evolution support
            // - Language agnostic
        }
    }
    
    /**
     * ✅ GOOD: Schema Evolution - Backward Compatible
     * 
     * Add optional fields (backward compatible)
     */
    static class BackwardCompatibleSchemaExample {
        
        public void backwardCompatibleSchema() {
            // ✅ GOOD: Original schema
            String originalSchema = """
                {
                  "type": "record",
                  "name": "User",
                  "fields": [
                    {"name": "id", "type": "long"},
                    {"name": "name", "type": "string"}
                  ]
                }
                """;
            
            // ✅ GOOD: Evolved schema (backward compatible)
            String evolvedSchema = """
                {
                  "type": "record",
                  "name": "User",
                  "fields": [
                    {"name": "id", "type": "long"},
                    {"name": "name", "type": "string"},
                    {"name": "email", "type": ["string", "null"]}  // ✅ Optional field
                  ]
                }
                """;
            
            // ✅ Benefits:
            // - Old consumers can read new messages
            // - New field is optional
            // - No breaking changes
        }
    }
    
    /**
     * ✅ GOOD: Schema Evolution - Forward Compatible
     * 
     * Remove optional fields (forward compatible)
     */
    static class ForwardCompatibleSchemaExample {
        
        public void forwardCompatibleSchema() {
            // ✅ GOOD: Original schema
            String originalSchema = """
                {
                  "type": "record",
                  "name": "User",
                  "fields": [
                    {"name": "id", "type": "long"},
                    {"name": "name", "type": "string"},
                    {"name": "email", "type": ["string", "null"]}
                  ]
                }
                """;
            
            // ✅ GOOD: Evolved schema (forward compatible)
            String evolvedSchema = """
                {
                  "type": "record",
                  "name": "User",
                  "fields": [
                    {"name": "id", "type": "long"},
                    {"name": "name", "type": "string"}
                    // ✅ Removed optional field
                  ]
                }
                """;
            
            // ✅ Benefits:
            // - New consumers can read old messages
            // - Removed field was optional
            // - No breaking changes
        }
    }
    
    /**
     * ✅ GOOD: Schema Registry Integration
     * 
     * Use Schema Registry with Kafka
     */
    static class SchemaRegistryIntegrationExample {
        
        public void schemaRegistryIntegration() {
            Map<String, Object> producerConfig = new HashMap<>();
            
            // ✅ GOOD: Configure Schema Registry
            producerConfig.put("bootstrap.servers", "localhost:9092");
            producerConfig.put("schema.registry.url", "http://localhost:8081");
            producerConfig.put("key.serializer", "io.confluent.kafka.serializers.KafkaAvroSerializer");
            producerConfig.put("value.serializer", "io.confluent.kafka.serializers.KafkaAvroSerializer");
            
            // ✅ Benefits:
            // - Centralized schema management
            // - Automatic schema registration
            // - Schema versioning
            // - Compatibility checking
        }
    }
    
    /**
     * ✅ GOOD: Compatibility Modes
     * 
     * Different compatibility strategies
     */
    static class CompatibilityModesExample {
        
        public void compatibilityModes() {
            // ✅ BACKWARD: New schema can read data written with old schema
            // - Consumers can upgrade first
            // - Producers can upgrade later
            // - Use when: Consumers need new fields first
            
            // ✅ FORWARD: Old schema can read data written with new schema
            // - Producers can upgrade first
            // - Consumers can upgrade later
            // - Use when: Producers need to add fields first
            
            // ✅ FULL: Both backward and forward compatible
            // - Most flexible
            // - Use when: Need maximum flexibility
            
            // ✅ NONE: No compatibility checking
            // - Use when: Breaking changes are acceptable
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Breaking Schema Changes
     */
    static class BreakingSchemaChangeAntiPattern {
        
        public void breakingSchemaChange() {
            // ❌ BAD: Breaking change
            // Original: {"name": "email", "type": "string"}
            // Changed: {"name": "emailAddress", "type": "string"}  // ❌ Renamed field
            
            // ❌ PROBLEM:
            // - Not backward compatible
            // - Not forward compatible
            // - Breaks existing consumers/producers
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Required Field Changes
     */
    static class RequiredFieldChangeAntiPattern {
        
        public void requiredFieldChange() {
            // ❌ BAD: Adding required field
            // Original: {"name": "id", "type": "long"}
            // Changed: {"name": "id", "type": "long"}, {"name": "email", "type": "string"}  // ❌ Required
            
            // ❌ PROBLEM:
            // - Not backward compatible
            // - Old consumers can't read new messages
            // - Breaks compatibility
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Type Changes
     */
    static class TypeChangeAntiPattern {
        
        public void typeChange() {
            // ❌ BAD: Changing field type
            // Original: {"name": "age", "type": "int"}
            // Changed: {"name": "age", "type": "string"}  // ❌ Type changed
            
            // ❌ PROBLEM:
            // - Not compatible
            // - Deserialization fails
            // - Breaks consumers
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Kafka Schema Registry ===\n");
        System.out.println("1. Avro Schemas - Type-safe binary format");
        System.out.println("2. Schema Evolution - Backward/forward compatible");
        System.out.println("3. Schema Registry Integration - Centralized schemas");
        System.out.println("4. Compatibility Modes - Different strategies");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * SCHEMA REGISTRY:
 * - Centralized schema storage
 * - Schema versioning
 * - Compatibility checking
 * - Automatic schema registration
 * 
 * AVRO:
 * - Binary format
 * - Schema embedded
 * - Compact size
 * - Language agnostic
 * 
 * SCHEMA EVOLUTION:
 * - Backward: New reads old
 * - Forward: Old reads new
 * - Full: Both directions
 * 
 * COMPATIBILITY RULES:
 * - Can add optional fields (backward)
 * - Can remove optional fields (forward)
 * - Cannot rename fields
 * - Cannot change types
 * - Cannot add required fields
 * 
 * BEST PRACTICES:
 * 1. Always use optional fields for new fields
 * 2. Use default values for optional fields
 * 3. Test schema evolution
 * 4. Set appropriate compatibility mode
 * 5. Document schema changes
 */

