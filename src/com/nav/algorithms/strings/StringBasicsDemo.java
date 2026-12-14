package com.nav.algorithms.strings;

/**
 * Demonstrates core {@link String}, {@link StringBuffer}, and {@link StringBuilder} APIs
 * including immutability vs. mutability.
 */
public class StringBasicsDemo {

    /**
     * Runs demonstrations of common string methods and mutable string builders.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        String str1 = "I like Java";
        String str2 = new String("I like java");
        String empty = "";

        System.out.println("str1: " + str1);
        System.out.println("isEmpty: " + empty.isEmpty());
        System.out.println("length: " + str1.length());
        System.out.println("charAt(3): " + str1.charAt(3));
        System.out.println("concat: " + str1.concat(" Programming"));
        System.out.println("contains(\"JAVA\"): " + str1.contains("JAVA"));
        System.out.println("equalsIgnoreCase: " + str1.equalsIgnoreCase(str2));
        System.out.println("substring(2): " + str1.substring(2));
        System.out.println("substring(0, 5): " + str1.substring(0, 5));
        System.out.println("toLowerCase: " + str1.toLowerCase());
        System.out.println("toUpperCase: " + str1.toUpperCase());
        System.out.println("compareTo(str2): " + str1.compareTo(str2));
        System.out.println("replace: " + str1.replace("Java", "JAVA"));
        System.out.println("trim: '" + "   Hello  ".trim() + "'");

        String immutable = "Hello";
        System.out.println("\nString identityHashCode before: " + System.identityHashCode(immutable));
        immutable = immutable + " All";
        System.out.println("String value: " + immutable);
        System.out.println("String identityHashCode after: " + System.identityHashCode(immutable));

        StringBuffer buffer = new StringBuffer("Hello");
        System.out.println("\nStringBuffer identityHashCode before: " + System.identityHashCode(buffer));
        buffer.append(" Everybody");
        System.out.println("StringBuffer value: " + buffer);
        System.out.println("StringBuffer identityHashCode after: " + System.identityHashCode(buffer));

        StringBuilder builder = new StringBuilder("Hello");
        System.out.println("\nStringBuilder identityHashCode before: " + System.identityHashCode(builder));
        builder.append(" World");
        System.out.println("StringBuilder value: " + builder);
        System.out.println("StringBuilder identityHashCode after: " + System.identityHashCode(builder));
    }
}
