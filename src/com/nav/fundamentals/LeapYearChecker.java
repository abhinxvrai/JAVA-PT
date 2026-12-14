package com.nav.fundamentals;

/**
 * Gregorian leap year validator.
 * <p>
 * Time Complexity: O(1) | Space Complexity: O(1)
 */
public class LeapYearChecker {

    /**
     * Determines whether {@code year} is a Gregorian leap year.
     *
     * @param year calendar year
     * @return {@code true} if leap year, {@code false} otherwise
     */
    public static boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }

    /**
     * Demonstrates leap year evaluation across century and non-century years.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] years = {1900, 2000, 2024, 2026};
        for (int year : years) {
            System.out.println(year + " -> " + (isLeapYear(year) ? "Leap Year" : "Not a Leap Year"));
        }
    }
}
