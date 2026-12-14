package com.nav.algorithms.strings;

/**
 * Reverses a string using {@link StringBuilder}.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(n)
 */
public class ReverseString {

    /**
     * Returns the reversed form of {@code input}.
     *
     * @param input string to reverse
     * @return reversed string, or {@code null} if {@code input} is {@code null}
     */
    public static String reverse(String input) {
        if (input == null) {
            return null;
        }
        StringBuilder reversed = new StringBuilder(input.length());
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed.append(input.charAt(i));
        }
        return reversed.toString();
    }

    /**
     * Demonstrates string reversal.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        String input = "Java";
        System.out.println(input + " -> " + reverse(input));
    }
}
