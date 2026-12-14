package com.nav.algorithms.arrays;

import java.util.ArrayList;
import java.util.List;

/**
 * Locates peak elements in an array via binary search O(log n) and linear scan O(n).
 */
public class PeakElementFinder {

    /**
     * Finds the index of any peak element using binary search.
     * <p>
     * Time Complexity: O(log n) | Space Complexity: O(1)
     *
     * @param nums non-empty integer array
     * @return index of a peak element
     */
    public static int findPeakIndex(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < nums[mid + 1]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    /**
     * Finds all interior elements strictly greater than both immediate neighbors.
     * <p>
     * Time Complexity: O(n) | Space Complexity: O(k) for k peaks
     *
     * @param nums input array
     * @return list of interior peak values
     */
    public static List<Integer> findAllInteriorPeaks(int[] nums) {
        List<Integer> peaks = new ArrayList<>();
        for (int i = 1; i < nums.length - 1; i++) {
            if (nums[i] > nums[i - 1] && nums[i] > nums[i + 1]) {
                peaks.add(nums[i]);
            }
        }
        return peaks;
    }

    /**
     * Demonstrates binary search peak detection and interior peak scanning.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1};
        int peakIndex = findPeakIndex(nums);
        System.out.println("Binary-search peak index: " + peakIndex + ", value: " + nums[peakIndex]);

        int[] multiPeak = {10, 20, 50, 30, 10, 60, 30};
        System.out.println("Interior peaks: " + findAllInteriorPeaks(multiPeak));
    }
}
