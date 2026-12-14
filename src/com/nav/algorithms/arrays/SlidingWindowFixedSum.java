package com.nav.algorithms.arrays;

import java.util.ArrayList;
import java.util.List;

/**
 * Computes fixed-size sliding-window sums over an integer array.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(1) auxiliary
 */
public class SlidingWindowFixedSum {

    /**
     * Returns the sum of every contiguous subarray of length {@code windowSize}.
     *
     * @param arr input array
     * @param windowSize positive window length
     * @return list of window sums
     */
    public static List<Integer> windowSums(int[] arr, int windowSize) {
        List<Integer> sums = new ArrayList<>();
        if (windowSize <= 0 || windowSize > arr.length) {
            return sums;
        }
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (i >= windowSize) {
                sum -= arr[i - windowSize];
            }
            if (i >= windowSize - 1) {
                sums.add(sum);
            }
        }
        return sums;
    }

    /**
     * Demonstrates fixed sliding-window sums.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] arr = {90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100};
        System.out.println("Window sums (k=3): " + windowSums(arr, 3));
    }
}
