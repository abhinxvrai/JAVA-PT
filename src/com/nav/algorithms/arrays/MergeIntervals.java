package com.nav.algorithms.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Merges overlapping closed intervals after sorting by start coordinate.
 * <p>
 * Time Complexity: O(n log n) | Space Complexity: O(n)
 */
public class MergeIntervals {

    /**
     * Merges all overlapping intervals in {@code intervals}.
     *
     * @param intervals array of {@code [start, end]} pairs
     * @return merged non-overlapping intervals sorted by start
     */
    public static int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return new int[0][0];
        }

        Arrays.sort(intervals, Comparator.comparingInt(interval -> interval[0]));
        List<int[]> merged = new ArrayList<>();

        for (int[] interval : intervals) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < interval[0]) {
                merged.add(new int[]{interval[0], interval[1]});
            } else {
                int[] last = merged.get(merged.size() - 1);
                last[1] = Math.max(last[1], interval[1]);
            }
        }
        return merged.toArray(new int[0][]);
    }

    /**
     * Demonstrates interval merging.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {9, 12}};
        int[][] merged = merge(intervals);
        for (int[] interval : merged) {
            System.out.println(Arrays.toString(interval));
        }
    }
}
