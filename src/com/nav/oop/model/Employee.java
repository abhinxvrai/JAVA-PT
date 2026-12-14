package com.nav.oop.model;

/**
 * Domain model representing an employee with an employee number and name.
 */
public class Employee {

    private int employeeNumber;
    private String name;

    /**
     * Creates an empty {@code Employee} instance.
     */
    public Employee() {
    }

    /**
     * Creates an {@code Employee} with the specified ID and name.
     *
     * @param employeeNumber unique employee number
     * @param name employee full name
     */
    public Employee(int employeeNumber, String name) {
        this.employeeNumber = employeeNumber;
        this.name = name;
    }

    /**
     * Returns the employee number.
     *
     * @return the employee number
     */
    public int getEmployeeNumber() {
        return employeeNumber;
    }

    /**
     * Updates the employee number.
     *
     * @param employeeNumber the employee number to set
     */
    public void setEmployeeNumber(int employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    /**
     * Returns the employee name.
     *
     * @return the employee name
     */
    public String getName() {
        return name;
    }

    /**
     * Updates the employee name.
     *
     * @param name the employee name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Employee [employeeNumber=" + employeeNumber + ", name=" + name + "]";
    }
}
