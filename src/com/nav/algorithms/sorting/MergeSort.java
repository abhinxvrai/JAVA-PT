package com.nav.algorithms.sorting;

import java.util.Arrays;

/**
 * Divide-and-conquer Merge Sort implementation.
 * <p>
 * Time Complexity: O(n log n) | Space Complexity: O(n)
 */
public class MergeSort {

    /**
     * Recursively sorts {@code arr[left..right]} in ascending order.
     *
     * @param arr array to sort
     * @param left starting index (inclusive)
     * @param right ending index (inclusive)
     */
    public static void sort(int[] arr, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;
        sort(arr, left, mid);
        sort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {
            temp[k++] = arr[i] <= arr[j] ? arr[i++] : arr[j++];
        }
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= right) {
            temp[k++] = arr[j++];
        }

        System.arraycopy(temp, 0, arr, left, temp.length);
    }

    /**
     * Demonstrates merge sort on a sample array.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] arr = {38, 12, 27, 43, 9, 31, 18};
        sort(arr, 0, arr.length - 1);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }
}
