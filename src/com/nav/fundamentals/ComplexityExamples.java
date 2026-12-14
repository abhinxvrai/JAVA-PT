package com.nav.fundamentals;

/**
 * Illustrates constant O(1) and quadratic O(n^2) time complexity patterns.
 */
public class ComplexityExamples {

    /**
     * Constant-time O(1) calculation independent of input size.
     *
     * @param n input value
     * @return {@code n * 2}
     */
    public static int constantTimeExample(int n) {
        return n * 2;
    }

    /**
     * Quadratic-time O(n^2) nested-loop computation.
     *
     * @param n loop bound
     * @return accumulated sum over {@code n * n} iterations
     */
    public static int quadraticTimeExample(int n) {
        int sum = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                sum += i;
            }
        }
        return sum;
    }

    /**
     * Demonstrates O(1) and O(n^2) complexity examples.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        System.out.println("O(1) result for n=1000: " + constantTimeExample(1000));
        System.out.println("O(n^2) sum for n=5:     " + quadraticTimeExample(5));
    }
}
