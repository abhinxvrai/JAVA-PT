package com.nav.algorithms.searching;

/**
 * Binary search in a rotated sorted array with distinct elements.
 * <p>
 * Time Complexity: O(log n) | Space Complexity: O(1)
 */
public class SearchRotatedSortedArray {

    /**
     * Finds the index of {@code target} in a rotated sorted array.
     *
     * @param nums rotated sorted array of distinct integers
     * @param target value to search for
     * @return zero-based index if present, otherwise {@code -1}
     */
    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }

            if (nums[left] <= nums[mid]) {
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }

    /**
     * Demonstrates searching in a rotated sorted array.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;
        System.out.println("Target index: " + search(nums, target));
    }
}
