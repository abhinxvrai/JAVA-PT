package com.nav.algorithms.arrays;

/**
 * Finds the minimal length of a contiguous subarray whose sum is at least {@code target}
 * using a variable-size sliding window.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class SlidingWindowMinSubarray {

    /**
     * Returns the minimum subarray length with sum {@code >= target}, or {@code 0} if none exists.
     *
     * @param target target threshold sum
     * @param nums array of positive integers
     * @return minimum window length, or {@code 0}
     */
    public static int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int sum = 0;
        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                minLength = Math.min(minLength, right - left + 1);
                sum -= nums[left];
                left++;
            }
        }
        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    /**
     * Demonstrates variable-size sliding window minimum subarray length.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 2, 4, 3};
        int target = 7;
        System.out.println("Minimum window length = " + minSubArrayLen(target, arr));
    }
}
