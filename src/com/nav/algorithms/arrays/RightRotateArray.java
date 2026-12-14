package com.nav.algorithms.arrays;

import java.util.Arrays;

/**
 * Rotates an integer array to the right by {@code k} positions in O(n) time and O(1) space
 * using the three-reversal algorithm.
 */
public class RightRotateArray {

    /**
     * Rotates {@code nums} right by {@code k} steps in place.
     *
     * @param nums array to rotate
     * @param k number of right-shift steps
     */
    public static void rotateRight(int[] nums, int k) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        int steps = k % nums.length;
        if (steps == 0) {
            return;
        }
        reverseRange(nums, 0, nums.length - 1);
        reverseRange(nums, 0, steps - 1);
        reverseRange(nums, steps, nums.length - 1);
    }

    private static void reverseRange(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }

    /**
     * Demonstrates right rotation by 1 and 2 steps.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        rotateRight(arr, 2);
        System.out.println("Rotated right by 2: " + Arrays.toString(arr));
    }
}
