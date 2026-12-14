package com.nav.fundamentals;

/**
 * Iterative Fibonacci sequence generator.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class FibonacciSeries {

    /**
     * Prints the first {@code terms} Fibonacci numbers starting from {@code 0}.
     *
     * @param terms number of terms to print
     */
    public static void printSeries(int terms) {
        int a = 0;
        int b = 1;
        for (int i = 0; i < terms; i++) {
            System.out.print(a + (i + 1 < terms ? " " : "\n"));
            int next = a + b;
            a = b;
            b = next;
        }
    }

    /**
     * Demonstrates iterative Fibonacci sequence generation.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        printSeries(10);
    }
}
