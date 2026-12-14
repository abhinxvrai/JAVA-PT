package com.nav.fundamentals;

/**
 * Generates multiplication tables up to a given limit.
 * <p>
 * Time Complexity: O(limit) | Space Complexity: O(1)
 */
public class MultiplicationTable {

    /**
     * Prints the multiplication table for {@code number} from {@code 1} to {@code limit}.
     *
     * @param number base multiplier
     * @param limit upper bound factor
     */
    public static void printTable(int number, int limit) {
        for (int i = 1; i <= limit; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
    }

    /**
     * Demonstrates printing a multiplication table up to 12.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        printTable(7, 12);
    }
}
