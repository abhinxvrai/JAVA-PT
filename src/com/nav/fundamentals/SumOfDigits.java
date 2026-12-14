package com.nav.fundamentals;

/**
 * Computes the sum of digits of an integer.
 * <p>
 * Time Complexity: O(d), where d is the number of digits | Space Complexity: O(1)
 */
public class SumOfDigits {

    /**
     * Calculates the sum of base-10 digits of {@code number}.
     *
     * @param number integer input (handles negative values via absolute value)
     * @return sum of digits
     */
    public static int sumDigits(int number) {
        int remaining = Math.abs(number);
        int sum = 0;
        while (remaining > 0) {
            sum += remaining % 10;
            remaining /= 10;
        }
        return sum;
    }

    /**
     * Demonstrates digit summation.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int n = 4589;
        System.out.println("Sum of digits of " + n + " = " + sumDigits(n));
    }
}
