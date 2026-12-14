package com.nav.oop.view;

import com.nav.oop.controller.EmployeeController;
import java.util.Scanner;

/**
 * Console entry point for the MVC Employee Management demonstration.
 */
public class EmployeeManagementApp {

    private static final int DEFAULT_CAPACITY = 3;

    /**
     * Launches the interactive employee management console flow.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        EmployeeController controller = new EmployeeController(DEFAULT_CAPACITY);
        try (Scanner scanner = new Scanner(System.in)) {
            controller.addEmployees(scanner);
            controller.displayEmployees();
        }
    }
}
