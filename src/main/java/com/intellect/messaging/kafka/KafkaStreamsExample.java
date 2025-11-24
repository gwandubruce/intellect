package com.intellect.messaging.kafka;

import java.util.*;
import java.util.concurrent.CountDownLatch;

/**
 * KAFKA STREAMS
 * 
 * Memory Aid: "Assembly Line" - Transform data as it flows through
 * 
 * Key Concepts:
 * 1. Stream Processing - Process data in real-time
 * 2. KStream - Stream of key-value pairs
 * 3. KTable - Table of key-value pairs (latest value per key)
 * 4. GlobalKTable - Global table (all partitions)
 * 5. Transformations - map, filter, groupBy, join, etc.
 * 6. Windowing - Time-based aggregations
 */
public class KafkaStreamsExample {
    
    /**
     * ✅ GOOD: Basic Stream Processing
     * 
     * Process messages from topic
     */
    static class BasicStreamProcessingExample {
        
        public void basicStreamProcessing() {
            // ✅ GOOD: Simple stream processing
            // Properties props = new Properties();
            // props.put(StreamsConfig.APPLICATION_ID_CONFIG, "streams-app");
            // props.put(StreamsConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
            // props.put(StreamsConfig.DEFAULT_KEY_SERDE_CLASS_CONFIG, Serdes.String().getClass());
            // props.put(StreamsConfig.DEFAULT_VALUE_SERDE_CLASS_CONFIG, Serdes.String().getClass());
            // 
            // StreamsBuilder builder = new StreamsBuilder();
            // KStream<String, String> source = builder.stream("input-topic");
            // 
            // // ✅ Transform stream
            // KStream<String, String> transformed = source
            //     .mapValues(value -> value.toUpperCase())
            //     .filter((key, value) -> value.length() > 10);
            // 
            // transformed.to("output-topic");
            // 
            // KafkaStreams streams = new KafkaStreams(builder.build(), props);
            // streams.start();
        }
    }
    
    /**
     * ✅ GOOD: Stream Transformations
     * 
     * Common transformation operations
     */
    static class StreamTransformationsExample {
        
        public void streamTransformations() {
            // ✅ GOOD: Common transformations
            // KStream<String, String> stream = builder.stream("input-topic");
            // 
            // // ✅ Map: Transform each record
            // KStream<String, String> mapped = stream.mapValues(value -> transform(value));
            // 
            // // ✅ Filter: Keep only matching records
            // KStream<String, String> filtered = stream.filter((key, value) -> value.startsWith("A"));
            // 
            // // ✅ Group By: Group by key or value
            // KGroupedStream<String, String> grouped = stream.groupByKey();
            // 
            // // ✅ Aggregate: Aggregate grouped records
            // KTable<String, Long> aggregated = grouped.aggregate(
            //     () -> 0L,
            //     (key, value, aggregate) -> aggregate + 1,
            //     Materialized.as("count-store")
            // );
            // 
            // // ✅ Join: Join two streams
            // KStream<String, String> joined = stream1.join(
            //     stream2,
            //     (value1, value2) -> value1 + "-" + value2,
            //     JoinWindows.of(Duration.ofMinutes(5))
            // );
        }
    }
    
    /**
     * ✅ GOOD: Windowing
     * 
     * Time-based aggregations
     */
    static class WindowingExample {
        
        public void windowing() {
            // ✅ GOOD: Time-based windows
            // KGroupedStream<String, String> grouped = stream.groupByKey();
            // 
            // // ✅ Tumbling Window: Fixed-size, non-overlapping
            // TimeWindows tumblingWindow = TimeWindows.of(Duration.ofMinutes(5));
            // KTable<Windowed<String>, Long> tumblingCounts = grouped
            //     .windowedBy(tumblingWindow)
            //     .count();
            // 
            // // ✅ Hopping Window: Fixed-size, overlapping
            // HoppingWindows hoppingWindow = HoppingWindows.of(
            //     Duration.ofMinutes(5),
            //     Duration.ofMinutes(1)
            // );
            // KTable<Windowed<String>, Long> hoppingCounts = grouped
            //     .windowedBy(hoppingWindow)
            //     .count();
            // 
            // // ✅ Session Window: Activity-based
            // SessionWindows sessionWindow = SessionWindows.with(Duration.ofMinutes(5));
            // KTable<Windowed<String>, Long> sessionCounts = grouped
            //     .windowedBy(sessionWindow)
            //     .count();
        }
    }
    
    /**
     * ✅ GOOD: KTable vs KStream
     * 
     * Different data structures for different use cases
     */
    static class KTableVsKStreamExample {
        
        public void ktableVsKstream() {
            // ✅ KStream: Stream of events
            // - Every record is processed
            // - Use for: Event processing, transformations
            // KStream<String, String> stream = builder.stream("events-topic");
            // 
            // ✅ KTable: Table of latest values
            // - Only latest value per key
            // - Use for: Current state, lookups
            // KTable<String, String> table = builder.table("state-topic");
            // 
            // ✅ GlobalKTable: Global table
            // - All partitions available locally
            // - Use for: Lookups, joins
            // GlobalKTable<String, String> globalTable = builder.globalTable("lookup-topic");
        }
    }
    
    /**
     * ✅ GOOD: State Stores
     * 
     * Local storage for aggregations
     */
    static class StateStoreExample {
        
        public void stateStore() {
            // ✅ GOOD: State store for aggregations
            // StoreBuilder<KeyValueStore<String, Long>> storeBuilder = Stores.keyValueStoreBuilder(
            //     Stores.persistentKeyValueStore("count-store"),
            //     Serdes.String(),
            //     Serdes.Long()
            // );
            // 
            // builder.addStateStore(storeBuilder);
            // 
            // KGroupedStream<String, String> grouped = stream.groupByKey();
            // KTable<String, Long> counts = grouped.aggregate(
            //     () -> 0L,
            //     (key, value, aggregate) -> aggregate + 1,
            //     Materialized.as("count-store")
            // );
        }
    }
    
    /**
     * ✅ GOOD: Exactly-Once Processing
     * 
     * Process each record exactly once
     */
    static class ExactlyOnceStreamProcessingExample {
        
        public void exactlyOnceProcessing() {
            // ✅ GOOD: Enable exactly-once processing
            // Properties props = new Properties();
            // props.put(StreamsConfig.PROCESSING_GUARANTEE_CONFIG, StreamsConfig.EXACTLY_ONCE_V2);
            // 
            // // Benefits:
            // // - Each record processed exactly once
            // // - No duplicates
            // // - Consistent state
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - No Error Handling
     */
    static class NoErrorHandlingAntiPattern {
        
        public void noErrorHandling() {
            // ❌ BAD: No error handling in transformations
            // KStream<String, String> stream = builder.stream("input-topic");
            // stream.mapValues(value -> {
            //     return value.toUpperCase();  // ❌ May throw exception
            // });
            
            // ❌ PROBLEM:
            // - Exceptions crash stream
            // - No recovery
            // - Lost messages
        }
    }
    
    /**
     * ❌ BAD: Anti-Pattern - Large State Stores
     */
    static class LargeStateStoreAntiPattern {
        
        public void largeStateStore() {
            // ❌ BAD: Unbounded state store
            // KGroupedStream<String, String> grouped = stream.groupByKey();
            // KTable<String, List<String>> allValues = grouped.aggregate(
            //     () -> new ArrayList<>(),
            //     (key, value, list) -> {
            //         list.add(value);  // ❌ Grows unbounded
            //         return list;
            //     }
            // );
            
            // ❌ PROBLEM:
            // - Memory exhaustion
            // - Slow processing
            // - State store too large
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Kafka Streams ===\n");
        System.out.println("1. Basic Stream Processing - Process messages");
        System.out.println("2. Stream Transformations - map, filter, groupBy, join");
        System.out.println("3. Windowing - Time-based aggregations");
        System.out.println("4. KTable vs KStream - Different data structures");
        System.out.println("5. State Stores - Local storage");
        System.out.println("6. Exactly-Once Processing - Process each record once");
    }
}

/**
 * KEY CONCEPTS:
 * 
 * KSTREAM:
 * - Stream of events
 * - Every record processed
 * - Use for: Event processing
 * 
 * KTABLE:
 * - Table of latest values
 * - Only latest per key
 * - Use for: Current state
 * 
 * GLOBALKTABLE:
 * - Global table
 * - All partitions local
 * - Use for: Lookups
 * 
 * WINDOWING:
 * - Tumbling: Fixed, non-overlapping
 * - Hopping: Fixed, overlapping
 * - Session: Activity-based
 * 
 * STATE STORES:
 * - Local storage
 * - For aggregations
 * - Can be persistent
 * 
 * BEST PRACTICES:
 * 1. Use appropriate window size
 * 2. Limit state store size
 * 3. Handle errors gracefully
 * 4. Enable exactly-once for critical processing
 * 5. Monitor stream processing lag
 */

