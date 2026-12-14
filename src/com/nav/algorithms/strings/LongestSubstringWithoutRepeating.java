package com.nav.algorithms.strings;

import java.util.HashMap;
import java.util.Map;

/**
 * Finds the length of the longest substring without repeating characters using a sliding window.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(min(n, m)), where m is the alphabet size
 */
public class LongestSubstringWithoutRepeating {

    /**
     * Computes the maximum substring length with all unique characters.
     *
     * @param s input string
     * @return length of the longest substring without repeating characters
     */
    public static int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        Map<Character, Integer> lastSeenIndex = new HashMap<>();
        int maxLength = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char current = s.charAt(right);
            if (lastSeenIndex.containsKey(current)) {
                left = Math.max(left, lastSeenIndex.get(current) + 1);
            }
            lastSeenIndex.put(current, right);
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }

    /**
     * Demonstrates the longest unique substring calculation.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        String sample = "helloworld hello worl";
        System.out.println("Longest unique substring length: " + lengthOfLongestSubstring(sample));
    }
}
