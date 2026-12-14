package com.nav.algorithms.recursion;

import java.math.BigInteger;

/**
 * Computes factorials recursively using {@link BigInteger} to avoid integer overflow.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(n) call stack
 */
public class RecursiveFactorial {

    /**
     * Recursively computes {@code n!}.
     *
     * @param n non-negative integer
     * @return factorial of {@code n}
     * @throws IllegalArgumentException if {@code n} is negative
     */
    public static BigInteger factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative: " + n);
        }
        if (n <= 1) {
            return BigInteger.ONE;
        }
        return BigInteger.valueOf(n).multiply(factorial(n - 1));
    }

    /**
     * Demonstrates recursive factorial calculation.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int n = 20;
        System.out.println(n + "! = " + factorial(n));
    }
}
