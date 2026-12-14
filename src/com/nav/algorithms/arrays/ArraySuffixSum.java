package com.nav.algorithms.arrays;

import java.util.Arrays;

/**
 * Builds a suffix sum array from right to left.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(n)
 */
public class ArraySuffixSum {

    /**
     * Computes cumulative suffix sums where {@code suffix[i]} equals the sum of {@code values[i..n-1]}.
     *
     * @param values input integer array
     * @return array of {@code long} suffix sums
     */
    public static long[] buildSuffixSum(int[] values) {
        long[] suffix = new long[values.length];
        if (values.length == 0) {
            return suffix;
        }
        suffix[values.length - 1] = values[values.length - 1];
        for (int i = values.length - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + values[i];
        }
        return suffix;
    }

    /**
     * Demonstrates suffix sum generation on sample sales data.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] sales = {100, 200, 250, 300, 325, 374, 400};
        System.out.println("Suffix sums: " + Arrays.toString(buildSuffixSum(sales)));
    }
}
