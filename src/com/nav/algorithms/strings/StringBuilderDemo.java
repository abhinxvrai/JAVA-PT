package com.nav.algorithms.strings;

/**
 * Demonstrates mutable string manipulation using {@link StringBuilder}.
 */
public class StringBuilderDemo {

    /**
     * Appends text and reverses a {@link StringBuilder} instance in place.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("SRM");
        sb.append(" Chennai");
        sb.reverse();
        System.out.println("Reversed StringBuilder: " + sb);
    }
}
