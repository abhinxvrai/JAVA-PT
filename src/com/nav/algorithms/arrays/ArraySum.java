package com.nav.algorithms.arrays;

/**
 * Computes total sum, running cumulative sum, and arithmetic average of an array.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class ArraySum {

    /**
     * Returns the sum of all elements in {@code values}.
     *
     * @param values input array
     * @return total sum
     */
    public static int totalSum(int[] values) {
        int sum = 0;
        for (int value : values) {
            sum += value;
        }
        return sum;
    }

    /**
     * Prints running cumulative totals and the final average.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] scores = {10, 20, 40, 60, 70};
        int running = 0;
        System.out.print("Running sums: ");
        for (int score : scores) {
            running += score;
            System.out.print(running + " ");
        }
        System.out.println();
        System.out.printf("Total = %d, Average = %.2f%n", totalSum(scores), (double) totalSum(scores) / scores.length);
    }
}
