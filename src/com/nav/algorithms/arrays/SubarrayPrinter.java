package com.nav.algorithms.arrays;

/**
 * Prints all contiguous subarrays of an integer array.
 * <p>
 * Time Complexity: O(n^3) | Space Complexity: O(1)
 */
public class SubarrayPrinter {

    /**
     * Prints every contiguous subarray {@code arr[i..j]} for {@code 0 <= i <= j < arr.length}.
     *
     * @param arr input integer array
     */
    public static void printAllSubarrays(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
            }
        }
    }

    /**
     * Demonstrates printing all contiguous subarrays.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] values = {99, 106, 88};
        printAllSubarrays(values);
    }
}
