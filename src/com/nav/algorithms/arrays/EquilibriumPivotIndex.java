package com.nav.algorithms.arrays;

/**
 * Finds the equilibrium (pivot) index where the sum of left elements equals the sum of right elements.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class EquilibriumPivotIndex {

    /**
     * Returns the leftmost pivot index in {@code nums}, or {@code -1} if none exists.
     *
     * @param nums input integer array
     * @return leftmost equilibrium index, or {@code -1}
     */
    public static int findPivotIndex(int[] nums) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            int rightSum = totalSum - leftSum - nums[i];
            if (leftSum == rightSum) {
                return i;
            }
            leftSum += nums[i];
        }
        return -1;
    }

    /**
     * Demonstrates pivot index detection on a sample array.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] nums = {1, 7, 3, 6, 5, 6};
        int pivot = findPivotIndex(nums);
        System.out.println(pivot != -1
                ? "Pivot Index = " + pivot + ", Pivot Value = " + nums[pivot]
                : "No pivot index found.");
    }
}
