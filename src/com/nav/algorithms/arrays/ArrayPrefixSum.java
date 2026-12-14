package com.nav.algorithms.arrays;

import java.util.Arrays;

/**
 * Builds a prefix sum array for O(1) range-sum queries.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(n)
 */
public class ArrayPrefixSum {

    /**
     * Computes the cumulative prefix sums of {@code values}.
     *
     * @param values input integer array
     * @return array of {@code long} prefix sums
     */
    public static long[] buildPrefixSum(int[] values) {
        long[] prefix = new long[values.length];
        if (values.length == 0) {
            return prefix;
        }
        prefix[0] = values[0];
        for (int i = 1; i < values.length; i++) {
            prefix[i] = prefix[i - 1] + values[i];
        }
        return prefix;
    }

    /**
     * Demonstrates prefix sum generation on sample sales data.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] sales = {100, 200, 250, 300, 325, 374, 400};
        System.out.println("Prefix sums: " + Arrays.toString(buildPrefixSum(sales)));
    }
}
