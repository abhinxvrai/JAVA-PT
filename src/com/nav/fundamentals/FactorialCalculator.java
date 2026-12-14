package com.nav.fundamentals;

/**
 * Iterative factorial calculation.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class FactorialCalculator {

    /**
     * Computes {@code n!} iteratively using {@code long} arithmetic (valid up to {@code n = 20}).
     *
     * @param n non-negative integer ({@code 0 <= n <= 20})
     * @return factorial of {@code n}
     * @throws IllegalArgumentException if {@code n < 0} or {@code n > 20}
     */
    public static long factorial(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("n must be between 0 and 20: " + n);
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    /**
     * Demonstrates iterative factorial computation.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int n = 10;
        System.out.println(n + "! = " + factorial(n));
    }
}
