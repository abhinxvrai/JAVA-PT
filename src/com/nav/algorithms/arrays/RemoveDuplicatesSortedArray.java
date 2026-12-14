package com.nav.algorithms.arrays;

/**
 * Removes duplicates from a sorted array in place using slow/fast pointers.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class RemoveDuplicatesSortedArray {

    /**
     * Compacts unique elements to the front of {@code nums} and returns the unique count.
     *
     * @param nums sorted integer array
     * @return number of unique elements
     */
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int slow = 0;
        for (int fast = 1; fast < nums.length; fast++) {
            if (nums[slow] != nums[fast]) {
                slow++;
                nums[slow] = nums[fast];
            }
        }
        return slow + 1;
    }

    /**
     * Demonstrates in-place deduplication on a sorted array.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5};
        int uniqueCount = removeDuplicates(arr);
        System.out.print("Unique elements (" + uniqueCount + "): ");
        for (int i = 0; i < uniqueCount; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
