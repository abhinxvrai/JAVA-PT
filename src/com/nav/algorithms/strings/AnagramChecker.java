package com.nav.algorithms.strings;

import java.util.HashMap;
import java.util.Map;

/**
 * Checks whether two strings are anagrams using character frequency counting.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(k), where k is the distinct character count
 */
public class AnagramChecker {

    /**
     * Returns {@code true} if {@code first} and {@code second} contain the same characters
     * with identical frequencies (case-sensitive).
     *
     * @param first first input string
     * @param second second input string
     * @return {@code true} if the strings are anagrams, {@code false} otherwise
     */
    public static boolean areAnagrams(String first, String second) {
        if (first == null || second == null || first.length() != second.length()) {
            return false;
        }

        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < first.length(); i++) {
            char ch = first.charAt(i);
            counts.put(ch, counts.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i < second.length(); i++) {
            char ch = second.charAt(i);
            Integer count = counts.get(ch);
            if (count == null || count == 0) {
                return false;
            }
            counts.put(ch, count - 1);
        }
        return true;
    }

    /**
     * Demonstrates anagram detection on sample string pairs.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        System.out.println("listen / silent -> " + areAnagrams("listen", "silent"));
        System.out.println("hello / world   -> " + areAnagrams("hello", "world"));
    }
}
