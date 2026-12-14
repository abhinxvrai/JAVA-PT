package com.nav.algorithms.searching;

/**
 * Iterative Binary Search on a sorted integer array.
 * <p>
 * Time Complexity: O(log n) | Space Complexity: O(1)
 */
public class BinarySearch {

    /**
     * Searches for {@code target} in a sorted ascending array.
     *
     * @param arr sorted input array
     * @param target value to locate
     * @return zero-based index if found, otherwise {@code -1}
     */
    public static int search(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    /**
     * Demonstrates binary search on a sample sorted array.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60, 70};
        int target = 50;
        int index = search(arr, target);
        System.out.println(index != -1 ? "Found at index: " + index : "Not Found");
    }
}
