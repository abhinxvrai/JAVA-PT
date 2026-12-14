package com.nav.algorithms.sorting;

import java.util.Arrays;

/**
 * In-place Selection Sort implementation.
 * <p>
 * Time Complexity: O(n^2) | Space Complexity: O(1)
 */
public class SelectionSort {

    /**
     * Sorts {@code arr} in ascending order using selection sort.
     *
     * @param arr array to sort in place
     */
    public static void sort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    /**
     * Demonstrates selection sort on a sample array.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] arr = {9, 10, 4, 3, 8};
        sort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}
