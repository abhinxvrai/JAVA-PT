package com.nav.algorithms.arrays;

import java.util.Arrays;

/**
 * Reverses an integer array in place using the two-pointer technique.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class InPlaceArrayReverse {

    /**
     * Reverses {@code arr} in place.
     *
     * @param arr array to reverse
     */
    public static void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    /**
     * Demonstrates in-place array reversal.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        reverse(arr);
        System.out.println("Reversed array: " + Arrays.toString(arr));
    }
}
