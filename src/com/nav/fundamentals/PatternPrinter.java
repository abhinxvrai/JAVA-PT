package com.nav.fundamentals;

/**
 * Prints left-aligned star and numeric triangle patterns.
 * <p>
 * Time Complexity: O(rows^2) | Space Complexity: O(1)
 */
public class PatternPrinter {

    /**
     * Prints a star triangle of {@code rows} height.
     *
     * @param rows number of rows
     */
    public static void printStarPyramid(int rows) {
        System.out.println("Star pyramid:");
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    /**
     * Prints a sequential number triangle of {@code rows} height.
     *
     * @param rows number of rows
     */
    public static void printNumberPyramid(int rows) {
        System.out.println("Number pyramid:");
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    /**
     * Demonstrates star and number triangle patterns.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int rows = 5;
        printStarPyramid(rows);
        printNumberPyramid(rows);
    }
}
