package com.nav.algorithms.arrays;

import java.util.Arrays;

/**
 * Finds a pair of elements in a sorted array summing to {@code target} using
 * opposite-direction two pointers.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class TwoSumSorted {

    /**
     * Finds two values in a sorted ascending array that add up to {@code target}.
     *
     * @param arr sorted input array
     * @param target desired pair sum
     * @return two-element array {@code {leftValue, rightValue}}, or empty array if not found
     */
    public static int[] findPair(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                return new int[]{arr[left], arr[right]};
            }
            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[0];
    }

    /**
     * Demonstrates two-pointer pair sum search.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};
        int target = 16;
        System.out.println("Pair summing to " + target + ": " + Arrays.toString(findPair(arr, target)));
    }
}
