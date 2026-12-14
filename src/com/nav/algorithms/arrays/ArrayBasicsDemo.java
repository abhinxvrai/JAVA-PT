package com.nav.algorithms.arrays;

import com.nav.oop.model.Employee;
import java.util.Arrays;

/**
 * Demonstrates primitive and object array initialization, indexing, and iteration.
 */
public class ArrayBasicsDemo {

    /**
     * Runs demonstrations of primitive arrays and {@link Employee} object arrays.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] arr = {100, 200, 300};
        System.out.println("Array 1: " + Arrays.toString(arr));

        int[] arr2 = {222, 333, 444};
        System.out.println("Array 2: " + Arrays.toString(arr2));
        for (int value : arr2) {
            System.out.println("Element: " + value);
        }

        Employee[] employees = {
            new Employee(500, "Kambli"),
            new Employee(666, "Sachin")
        };
        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }
}
