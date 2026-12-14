package com.nav.algorithms.recursion;

/**
 * Computes the sum of the first {@code n} natural numbers recursively.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(n) call stack
 */
public class RecursiveSum {

    /**
     * Recursively calculates {@code 1 + 2 + ... + n}.
     *
     * @param n non-negative integer
     * @return sum of integers from {@code 1} to {@code n}
     * @throws IllegalArgumentException if {@code n} is negative
     */
    public static int sum(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative: " + n);
        }
        if (n == 0) {
            return 0;
        }
        return n + sum(n - 1);
    }

    /**
     * Demonstrates recursive natural-number summation.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int n = 100;
        System.out.println("Sum of first " + n + " integers = " + sum(n));
    }
}
