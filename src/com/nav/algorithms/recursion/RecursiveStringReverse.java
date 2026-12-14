package com.nav.algorithms.recursion;

import java.util.Scanner;

/**
 * Reverses a string recursively.
 * <p>
 * Time Complexity: O(n^2) due to substring slicing | Space Complexity: O(n) call stack
 */
public class RecursiveStringReverse {

    /**
     * Recursively reverses {@code str}.
     *
     * @param str input string
     * @return reversed string, or {@code null} if {@code str} is {@code null}
     */
    public static String reverse(String str) {
        if (str == null || str.length() <= 1) {
            return str;
        }
        return reverse(str.substring(1)) + str.charAt(0);
    }

    /**
     * Prompts the user for a string and prints its reverse.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String input = scanner.nextLine();
            System.out.println("Reversed string: " + reverse(input));
        }
    }
}
