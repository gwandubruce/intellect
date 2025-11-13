package com.intellect.designpatterns.behavioral.observer;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * INTERMEDIATE EXAMPLE: Observer Pattern with Event System
 * 
 * Real-world scenario: Stock Market Price Updates
 * - Multiple observers (investors) watching stock prices
 * - Thread-safe observer list
 * - Different notification strategies
 * - Observer priority/ordering
 * 
 * This demonstrates observer in a production scenario
 */
public class IntermediateExample {
    
    // Observer interface
    interface StockObserver {
        void update(String symbol, double price, double change);
        String getName();
    }
    
    // Subject interface
    interface StockSubject {
        void subscribe(StockObserver observer);
        void unsubscribe(StockObserver observer);
        void notifyObservers(String symbol, double price, double change);
    }
    
    // Concrete subject - Stock Market
    static class StockMarket implements StockSubject {
        // ✅ Thread-safe observer list
        private final List<StockObserver> observers = new CopyOnWriteArrayList<>();
        private final Map<String, Double> prices = new HashMap<>();
        
        @Override
        public void subscribe(StockObserver observer) {
            observers.add(observer);
            System.out.println(observer.getName() + " subscribed to stock updates");
        }
        
        @Override
        public void unsubscribe(StockObserver observer) {
            observers.remove(observer);
            System.out.println(observer.getName() + " unsubscribed from stock updates");
        }
        
        @Override
        public void notifyObservers(String symbol, double price, double change) {
            prices.put(symbol, price);
            // ✅ Notify all observers
            for (StockObserver observer : observers) {
                observer.update(symbol, price, change);
            }
        }
        
        public void updatePrice(String symbol, double newPrice) {
            Double oldPrice = prices.get(symbol);
            if (oldPrice != null) {
                double change = newPrice - oldPrice;
                notifyObservers(symbol, newPrice, change);
            } else {
                notifyObservers(symbol, newPrice, 0.0);
            }
        }
    }
    
    // Concrete observers
    static class Investor implements StockObserver {
        private final String name;
        private final Set<String> watchedStocks;
        private final Map<String, Double> lastPrices = new HashMap<>();
        
        public Investor(String name, String... stocks) {
            this.name = name;
            this.watchedStocks = new HashSet<>(Arrays.asList(stocks));
        }
        
        @Override
        public void update(String symbol, double price, double change) {
            if (watchedStocks.contains(symbol)) {
                Double lastPrice = lastPrices.get(symbol);
                lastPrices.put(symbol, price);
                
                if (lastPrice != null) {
                    System.out.println(String.format(
                        "[%s] %s: $%.2f (Change: %+.2f)",
                        name, symbol, price, change
                    ));
                } else {
                    System.out.println(String.format(
                        "[%s] %s: $%.2f (Initial price)",
                        name, symbol, price
                    ));
                }
            }
        }
        
        @Override
        public String getName() {
            return name;
        }
    }
    
    static class AlertInvestor implements StockObserver {
        private final String name;
        private final double alertThreshold;
        
        public AlertInvestor(String name, double alertThreshold) {
            this.name = name;
            this.alertThreshold = alertThreshold;
        }
        
        @Override
        public void update(String symbol, double price, double change) {
            double percentChange = change != 0 ? (change / (price - change)) * 100 : 0;
            if (Math.abs(percentChange) >= alertThreshold) {
                System.out.println(String.format(
                    "🚨 [%s] ALERT: %s changed by %.2f%% (Price: $%.2f)",
                    name, symbol, percentChange, price
                ));
            }
        }
        
        @Override
        public String getName() {
            return name;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Intermediate Observer: Stock Market ===");
        
        StockMarket market = new StockMarket();
        
        // Create observers
        Investor investor1 = new Investor("John", "AAPL", "GOOGL");
        Investor investor2 = new Investor("Jane", "GOOGL", "MSFT");
        AlertInvestor alertInvestor = new AlertInvestor("Alert System", 5.0);
        
        // Subscribe observers
        market.subscribe(investor1);
        market.subscribe(investor2);
        market.subscribe(alertInvestor);
        
        // Update prices
        System.out.println("\n--- Price Updates ---");
        market.updatePrice("AAPL", 150.00);
        market.updatePrice("GOOGL", 2500.00);
        market.updatePrice("MSFT", 300.00);
        
        System.out.println("\n--- Significant Price Change ---");
        market.updatePrice("AAPL", 160.00);  // 6.67% increase - triggers alert
        
        // Unsubscribe
        market.unsubscribe(investor1);
        System.out.println("\n--- After Unsubscribe ---");
        market.updatePrice("AAPL", 155.00);
        
        // ✅ Benefits:
        // 1. Loose coupling - subject doesn't know observers
        // 2. Dynamic subscription - add/remove at runtime
        // 3. Multiple observers - many can watch same subject
        // 4. Thread-safe - CopyOnWriteArrayList
    }
}

