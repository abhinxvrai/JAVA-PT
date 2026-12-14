package com.nav.fundamentals;

/**
 * Checks whether an integer is an Armstrong (narcissistic) number.
 * <p>
 * Time Complexity: O(d), where d is the number of digits | Space Complexity: O(1)
 */
public class ArmstrongNumber {

    /**
     * Determines whether {@code number} equals the sum of its digits raised to the
     * power of the total digit count.
     *
     * @param number non-negative integer to evaluate
     * @return {@code true} if {@code number} is an Armstrong number, {@code false} otherwise
     */
    public static boolean isArmstrong(int number) {
        if (number < 0) {
            return false;
        }
        int digits = String.valueOf(number).length();
        int remaining = number;
        int sum = 0;

        while (remaining > 0) {
            int digit = remaining % 10;
            sum += (int) Math.pow(digit, digits);
            remaining /= 10;
        }
        return sum == number;
    }

    /**
     * Demonstrates Armstrong number evaluation on sample integers.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] samples = {153, 370, 371, 123};
        for (int sample : samples) {
            System.out.println(sample + " -> " + (isArmstrong(sample) ? "Armstrong" : "Not Armstrong"));
        }
    }
}
