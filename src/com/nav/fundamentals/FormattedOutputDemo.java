package com.nav.fundamentals;

/**
 * Demonstrates formatted console output using {@link java.io.PrintStream#printf}.
 */
public class FormattedOutputDemo {

    /**
     * Prints formatted student details using string and integer format specifiers.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        String studentName = "Shiva";
        int age = 20;
        int marks = 90;
        System.out.printf("Student Name is %s with age %d and marks %d.%n", studentName, age, marks);
    }
}
