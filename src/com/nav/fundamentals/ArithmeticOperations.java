package com.nav.fundamentals;

/**
 * Basic arithmetic operations (addition, subtraction, multiplication, division)
 * with zero-division validation.
 */
public class ArithmeticOperations {

    /**
     * Returns {@code a + b}.
     *
     * @param a first operand
     * @param b second operand
     * @return sum of {@code a} and {@code b}
     */
    public static int add(int a, int b) {
        return a + b;
    }

    /**
     * Returns {@code a - b}.
     *
     * @param a first operand
     * @param b second operand
     * @return difference {@code a - b}
     */
    public static int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Returns {@code a * b}.
     *
     * @param a first operand
     * @param b second operand
     * @return product of {@code a} and {@code b}
     */
    public static int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Returns {@code (double) a / b}.
     *
     * @param a dividend
     * @param b non-zero divisor
     * @return floating-point quotient
     * @throws IllegalArgumentException if {@code b == 0}
     */
    public static double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisor must not be zero.");
        }
        return (double) a / b;
    }

    /**
     * Demonstrates basic arithmetic operations.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int a = 20;
        int b = 10;
        System.out.println("Addition       = " + add(a, b));
        System.out.println("Subtraction    = " + subtract(a, b));
        System.out.println("Multiplication = " + multiply(a, b));
        System.out.println("Division       = " + divide(a, b));
    }
}
