package com.nav.algorithms.strings;

/**
 * Demonstrates the difference between reference equality ({@code ==}) and
 * content equality ({@link String#equals(Object)}) in Java.
 */
public class StringEqualityDemo {

    /**
     * Compares two distinct {@link String} instances using {@code ==} and {@code equals()}.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        String s1 = new String("Hello");
        String s2 = new String("Hello");

        System.out.println("Reference equality (s1 == s2): " + (s1 == s2));
        System.out.println("Value equality (s1.equals(s2)): " + s1.equals(s2));
    }
}
