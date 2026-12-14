package com.nav.algorithms.recursion;

/**
 * Computes Fibonacci numbers recursively with memoization.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(n)
 */
public class RecursiveFibonacci {

    /**
     * Returns the {@code n}-th Fibonacci number using top-down memoization.
     *
     * @param n non-negative term index
     * @return {@code n}-th Fibonacci number
     * @throws IllegalArgumentException if {@code n} is negative
     */
    public static long fibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative: " + n);
        }
        long[] memo = new long[n + 1];
        return fibonacciMemo(n, memo);
    }

    private static long fibonacciMemo(int n, long[] memo) {
        if (n <= 1) {
            return n;
        }
        if (memo[n] != 0) {
            return memo[n];
        }
        memo[n] = fibonacciMemo(n - 1, memo) + fibonacciMemo(n - 2, memo);
        return memo[n];
    }

    /**
     * Prints the first 10 Fibonacci numbers.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int terms = 10;
        for (int i = 0; i < terms; i++) {
            System.out.print(fibonacci(i) + (i + 1 < terms ? " " : "\n"));
        }
    }
}
