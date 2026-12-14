package com.nav.oop.controller;

import com.nav.oop.model.Employee;
import java.util.Scanner;

/**
 * Controller responsible for collecting and displaying {@link Employee} records.
 */
public class EmployeeController {

    private final Employee[] employees;

    /**
     * Initializes the controller with a fixed-capacity employee array.
     *
     * @param capacity number of employees to manage
     */
    public EmployeeController(int capacity) {
        this.employees = new Employee[capacity];
    }

    /**
     * Reads employee details from the provided {@link Scanner}.
     *
     * @param scanner input scanner for reading employee IDs and names
     */
    public void addEmployees(Scanner scanner) {
        for (int i = 0; i < employees.length; i++) {
            Employee employee = new Employee();

            System.out.print("Enter Employee Number: ");
            employee.setEmployeeNumber(scanner.nextInt());
            scanner.nextLine();

            System.out.print("Enter Employee Name: ");
            employee.setName(scanner.nextLine().trim());

            employees[i] = employee;
        }
    }

    /**
     * Prints all stored employee records to standard output.
     */
    public void displayEmployees() {
        System.out.println("\nEmployee Details:");
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee);
            }
        }
    }
}
