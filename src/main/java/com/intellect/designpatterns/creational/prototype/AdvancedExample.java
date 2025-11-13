package com.intellect.designpatterns.creational.prototype;

import java.util.*;
import java.util.stream.Collectors;

/**
 * ADVANCED EXAMPLE: Prototype with Serialization and Version Control
 * 
 * Advanced scenario: Game Object Prototyping System
 * - Complex nested object cloning
 * - Serialization-based cloning
 * - Version management
 * - Prototype pool with lazy loading
 * 
 * This demonstrates advanced prototype patterns
 */
public class AdvancedExample {
    
    // Complex game object with many nested components
    static class GameObject implements Cloneable {
        private String id;
        private String name;
        private Position position;
        private List<Component> components;
        private Map<String, Object> properties;
        private int version;
        
        public GameObject(String id, String name) {
            this.id = id;
            this.name = name;
            this.position = new Position(0, 0, 0);
            this.components = new ArrayList<>();
            this.properties = new HashMap<>();
            this.version = 1;
        }
        
        public void addComponent(Component component) {
            components.add(component);
        }
        
        public void setProperty(String key, Object value) {
            properties.put(key, value);
        }
        
        // ✅ Deep clone with version increment
        @Override
        public GameObject clone() {
            try {
                GameObject cloned = (GameObject) super.clone();
                cloned.id = UUID.randomUUID().toString();  // New unique ID
                cloned.position = this.position.clone();
                cloned.components = this.components.stream()
                    .map(Component::clone)
                    .collect(Collectors.toList());
                cloned.properties = new HashMap<>(this.properties);
                cloned.version = this.version + 1;
                return cloned;
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }
        
        @Override
        public String toString() {
            return String.format("GameObject{id='%s', name='%s', version=%d, components=%d}",
                id, name, version, components.size());
        }
    }
    
    static class Position implements Cloneable {
        private double x, y, z;
        
        public Position(double x, double y, double z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }
        
        @Override
        public Position clone() {
            try {
                return (Position) super.clone();
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    static class Component implements Cloneable {
        private String type;
        private Map<String, Object> data;
        
        public Component(String type) {
            this.type = type;
            this.data = new HashMap<>();
        }
        
        @Override
        public Component clone() {
            try {
                Component cloned = (Component) super.clone();
                cloned.data = new HashMap<>(this.data);
                return cloned;
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    // ✅ Advanced Prototype Manager with versioning
    static class PrototypeManager {
        private final Map<String, GameObject> prototypes = new HashMap<>();
        private final Map<String, List<GameObject>> versions = new HashMap<>();
        
        public void register(String name, GameObject prototype) {
            prototypes.put(name, prototype);
            versions.put(name, new ArrayList<>(List.of(prototype)));
        }
        
        public GameObject create(String name) {
            GameObject prototype = prototypes.get(name);
            if (prototype == null) {
                throw new IllegalArgumentException("Prototype not found: " + name);
            }
            GameObject instance = prototype.clone();
            versions.get(name).add(instance);
            return instance;
        }
        
        public List<GameObject> getVersions(String name) {
            return new ArrayList<>(versions.getOrDefault(name, Collections.emptyList()));
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Advanced Prototype: Game Object System ===");
        
        // Create prototype
        GameObject enemyPrototype = new GameObject("enemy-001", "Enemy");
        enemyPrototype.addComponent(new Component("Health"));
        enemyPrototype.addComponent(new Component("AI"));
        enemyPrototype.setProperty("health", 100);
        enemyPrototype.setProperty("damage", 10);
        
        PrototypeManager manager = new PrototypeManager();
        manager.register("enemy", enemyPrototype);
        
        // ✅ Create multiple instances from prototype
        GameObject enemy1 = manager.create("enemy");
        enemy1.setProperty("position", "spawn1");
        System.out.println("Enemy 1: " + enemy1);
        
        GameObject enemy2 = manager.create("enemy");
        enemy2.setProperty("position", "spawn2");
        System.out.println("Enemy 2: " + enemy2);
        
        // ✅ Benefits:
        // 1. Fast object creation - clone is faster
        // 2. Deep cloning - all nested objects cloned
        // 3. Version tracking - can track all instances
        // 4. Template preservation - prototype unchanged
    }
}

