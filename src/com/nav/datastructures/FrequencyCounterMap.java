package com.nav.datastructures;

import java.util.HashMap;
import java.util.Map;

/**
 * Counts element frequencies in an integer array using a {@link HashMap}.
 * <p>
 * Time Complexity: O(n) average | Space Complexity: O(n)
 */
public class FrequencyCounterMap {

    /**
     * Builds a frequency map from the given integer array.
     *
     * @param nums input array
     * @return map of each distinct integer to its occurrence count
     */
    public static Map<Integer, Integer> countFrequencies(int[] nums) {
        Map<Integer, Integer> frequencies = new HashMap<>();
        for (int num : nums) {
            frequencies.put(num, frequencies.getOrDefault(num, 0) + 1);
        }
        return frequencies;
    }

    /**
     * Demonstrates frequency counting on a sample array.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 4, 3, 2, 3, 2, 2, 4, 9};
        System.out.println("Frequencies: " + countFrequencies(nums));
    }
}
