package com.nav.algorithms.sorting;

import java.util.Arrays;

/**
 * In-place Insertion Sort implementation.
 * <p>
 * Time Complexity: O(n^2) worst/average, O(n) best | Space Complexity: O(1)
 */
public class InsertionSort {

    /**
     * Sorts {@code arr} in ascending order using insertion sort.
     *
     * @param arr array to sort in place
     */
    public static void sort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    /**
     * Demonstrates insertion sort on a sample array.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6};
        sort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}
