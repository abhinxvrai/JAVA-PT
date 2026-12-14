package com.nav.algorithms.sorting;

import java.util.Arrays;

/**
 * Demonstrates sorting an integer array and printing it in descending order.
 * <p>
 * Time Complexity: O(n log n) | Space Complexity: O(1) auxiliary
 */
public class DescendingSortDemo {

    /**
     * Sorts {@code arr} in ascending order and reverses it in place to descending order.
     *
     * @param arr array to sort in descending order
     */
    public static void sortDescending(int[] arr) {
        Arrays.sort(arr);
        for (int left = 0, right = arr.length - 1; left < right; left++, right--) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
        }
    }

    /**
     * Demonstrates descending order sorting on a sample array.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] arr = {38, 12, 27, 43, 9, 31, 18};
        sortDescending(arr);
        System.out.println("Descending order: " + Arrays.toString(arr));
    }
}
