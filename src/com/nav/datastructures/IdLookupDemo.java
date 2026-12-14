package com.nav.datastructures;

/**
 * Demonstrates scanning an array of student IDs to verify membership.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class IdLookupDemo {

    /**
     * Checks whether {@code targetId} is present in {@code studentIds}.
     *
     * @param studentIds array of student IDs
     * @param targetId ID to locate
     * @return {@code true} if found, {@code false} otherwise
     */
    public static boolean containsId(int[] studentIds, int targetId) {
        for (int id : studentIds) {
            if (id == targetId) {
                return true;
            }
        }
        return false;
    }

    /**
     * Runs a sample student ID lookup.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] studentIds = {102, 204, 320, 450, 675};
        int targetId = 675;
        System.out.println(containsId(studentIds, targetId)
                ? "Student ID " + targetId + " found."
                : "Student ID " + targetId + " not found.");
    }
}
