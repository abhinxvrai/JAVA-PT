package com.nav.algorithms.searching;

/**
 * Sequential Linear Search implementation.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class LinearSearch {

    /**
     * Searches for the first occurrence of {@code target} in {@code arr}.
     *
     * @param arr input array
     * @param target value to find
     * @return zero-based index if found, otherwise {@code -1}
     */
    public static int search(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Demonstrates linear search on a sample integer array.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] arr = {23, 45, 12, 67, 8, 34};
        int target = 67;
        int index = search(arr, target);
        System.out.println(index != -1 ? "Found at index: " + index : "Not Found");
    }
}
