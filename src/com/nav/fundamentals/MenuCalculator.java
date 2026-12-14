package com.nav.fundamentals;

import java.util.Scanner;

/**
 * Interactive console menu-driven calculator supporting basic arithmetic operations.
 */
public class MenuCalculator {

    /**
     * Runs the interactive CLI calculator loop until the user selects exit.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int choice;
            do {
                System.out.println("\n1. Add\n2. Subtract\n3. Multiply\n4. Divide\n5. Exit");
                System.out.print("Choose: ");
                choice = scanner.nextInt();

                if (choice >= 1 && choice <= 4) {
                    System.out.print("Enter two numbers: ");
                    double a = scanner.nextDouble();
                    double b = scanner.nextDouble();

                    switch (choice) {
                        case 1 -> System.out.println("Result: " + (a + b));
                        case 2 -> System.out.println("Result: " + (a - b));
                        case 3 -> System.out.println("Result: " + (a * b));
                        case 4 -> {
                            if (b == 0) {
                                System.out.println("Cannot divide by zero.");
                            } else {
                                System.out.println("Result: " + (a / b));
                            }
                        }
                    }
                } else if (choice == 5) {
                    System.out.println("Exiting...");
                } else {
                    System.out.println("Invalid choice.");
                }
            } while (choice != 5);
        }
    }
}
