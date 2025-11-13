package com.intellect.algorithms.greedy;

import java.util.*;

/**
 * ACTIVITY SELECTION - Greedy Algorithm
 * 
 * Problem: Select maximum number of activities that don't overlap
 * 
 * Analogy: Scheduling classes - pick as many as possible without conflicts
 * 
 * Greedy Choice: Always pick activity that finishes earliest
 * 
 * Time Complexity: O(n log n) - sorting
 * Space Complexity: O(1)
 */
public class ActivitySelection {
    
    static class Activity {
        int start;
        int finish;
        String name;
        
        Activity(String name, int start, int finish) {
            this.name = name;
            this.start = start;
            this.finish = finish;
        }
    }
    
    // Greedy algorithm: Always pick activity that finishes earliest
    public static List<Activity> selectActivities(Activity[] activities) {
        // Sort by finish time (greedy choice: earliest finish first)
        Arrays.sort(activities, Comparator.comparingInt(a -> a.finish));
        
        List<Activity> selected = new ArrayList<>();
        selected.add(activities[0]);  // First activity always selected
        
        int lastFinish = activities[0].finish;
        
        // Greedy: Pick next activity that starts after last finishes
        for (int i = 1; i < activities.length; i++) {
            if (activities[i].start >= lastFinish) {
                selected.add(activities[i]);
                lastFinish = activities[i].finish;
            }
        }
        
        return selected;
    }
    
    public static void main(String[] args) {
        Activity[] activities = {
            new Activity("A", 1, 4),
            new Activity("B", 3, 5),
            new Activity("C", 0, 6),
            new Activity("D", 5, 7),
            new Activity("E", 8, 9),
            new Activity("F", 5, 9)
        };
        
        List<Activity> selected = selectActivities(activities);
        
        System.out.println("Selected activities:");
        for (Activity activity : selected) {
            System.out.println(activity.name + ": " + activity.start + "-" + activity.finish);
        }
        
        System.out.println("\nTotal activities: " + selected.size());
    }
}

/**
 * KEY POINTS:
 * 
 * 1. Greedy choice: Pick activity that finishes earliest
 * 2. Optimal substructure: Solution contains optimal solutions
 * 3. Time: O(n log n) for sorting
 * 4. Always finds optimal solution
 */

