package com.nav.algorithms.arrays;

/**
 * Finds the first index, last index, and total frequency of a target value in an array.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class FirstAndLastOccurrence {

    /**
     * Prints the first index, last index, and occurrence count of {@code target}.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] arr = {2, 4, 4, 4, 7, 8, 4, 9};
        int target = 4;

        int first = -1;
        int last = -1;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                count++;
                if (first == -1) {
                    first = i;
                }
                last = i;
            }
        }

        System.out.println("First Occurrence = " + first);
        System.out.println("Last Occurrence  = " + last);
        System.out.println("Count            = " + count);
    }
}
