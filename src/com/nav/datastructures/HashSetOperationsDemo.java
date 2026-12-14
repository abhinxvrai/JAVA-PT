package com.nav.datastructures;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Demonstrates {@link HashSet} deduplication, membership lookup, and cumulative summation.
 * <p>
 * Time Complexity: O(1) average add/contains | Space Complexity: O(n)
 */
public class HashSetOperationsDemo {

    /**
     * Demonstrates uniqueness enforcement, set containment, and element summation.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Set<Integer> uniqueIds = new HashSet<>();
        uniqueIds.add(1);
        uniqueIds.add(2);
        uniqueIds.add(1); // Duplicate is ignored
        System.out.println("HashSet size: " + uniqueIds.size());
        System.out.println("HashSet elements: " + uniqueIds);

        Set<Integer> lookupSet = new HashSet<>(Arrays.asList(101, 204, 320, 450, 875));
        System.out.println("Contains 875: " + lookupSet.contains(875));

        int[] values = {2, 4, 6, 8, 10};
        Set<Integer> distinctValues = new HashSet<>();
        for (int value : values) {
            distinctValues.add(value);
        }
        int totalSum = 0;
        for (int value : distinctValues) {
            totalSum += value;
        }
        System.out.println("Sum of distinct elements: " + totalSum);
    }
}
