package com.nav.algorithms.strings;

/**
 * Palindrome checks for both strings and non-negative integers.
 * <p>
 * Time Complexity: O(n) for strings, O(d) for d-digit integers | Space Complexity: O(1)
 */
public class PalindromeChecker {

    /**
     * Checks whether a string reads the same forward and backward using two pointers.
     *
     * @param text input string
     * @return {@code true} if {@code text} is a palindrome, {@code false} otherwise
     */
    public static boolean isPalindrome(String text) {
        if (text == null) {
            return false;
        }
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * Checks whether an integer is a palindrome without converting to a string.
     *
     * @param number integer to check
     * @return {@code true} if {@code number} is a palindrome, {@code false} otherwise
     */
    public static boolean isPalindrome(int number) {
        if (number < 0) {
            return false;
        }
        int original = number;
        int reversed = 0;
        while (number > 0) {
            reversed = reversed * 10 + (number % 10);
            number /= 10;
        }
        return original == reversed;
    }

    /**
     * Demonstrates string and numeric palindrome checks.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        System.out.println("\"madam\" is palindrome: " + isPalindrome("madam"));
        System.out.println("12321 is palindrome: " + isPalindrome(12321));
    }
}
