package com.nav.fundamentals;

/**
 * Primality test using trial division up to {@code sqrt(n)}.
 * <p>
 * Time Complexity: O(sqrt(n)) | Space Complexity: O(1)
 */
public class PrimeChecker {

    /**
     * Returns {@code true} if {@code n} is a prime number.
     *
     * @param n integer to test
     * @return {@code true} if prime, {@code false} otherwise
     */
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Demonstrates primality testing on sample integers.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] samples = {1, 2, 17, 25, 29};
        for (int n : samples) {
            System.out.println(n + " -> " + (isPrime(n) ? "Prime" : "Not Prime"));
        }
    }
}
