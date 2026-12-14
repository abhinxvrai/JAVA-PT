package com.nav.algorithms.recursion;

/**
 * Computes integer exponentiation recursively using fast binary exponentiation.
 * <p>
 * Time Complexity: O(log e) | Space Complexity: O(log e) call stack
 */
public class RecursivePower {

    /**
     * Computes {@code base^exponent} for non-negative exponents.
     *
     * @param base base integer
     * @param exponent non-negative exponent
     * @return {@code base} raised to {@code exponent}
     * @throws IllegalArgumentException if {@code exponent} is negative
     */
    public static long power(int base, int exponent) {
        if (exponent < 0) {
            throw new IllegalArgumentException("Exponent must be non-negative: " + exponent);
        }
        if (exponent == 0) {
            return 1;
        }
        long half = power(base, exponent / 2);
        return (exponent % 2 == 0) ? half * half : base * half * half;
    }

    /**
     * Demonstrates recursive exponentiation.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        System.out.println("2^10 = " + power(2, 10));
        System.out.println("5^3  = " + power(5, 3));
    }
}
