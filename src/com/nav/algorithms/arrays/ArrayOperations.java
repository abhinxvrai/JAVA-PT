package com.nav.algorithms.arrays;

import java.util.Arrays;

/**
 * Comprehensive collection of fundamental array operations (traversal, search,
 * rotation, insertion, deletion, two-pointer deduplication, and prefix sums).
 */
public class ArrayOperations {

    /**
     * Prints all elements in {@code arr}.
     *
     * @param label descriptive label
     * @param arr input array
     */
    public static void printArray(String label, int[] arr) {
        System.out.println(label + ": " + Arrays.toString(arr));
    }

    /**
     * Computes the sum of all array elements.
     *
     * @param arr input array
     * @return sum of elements
     */
    public static int sum(int[] arr) {
        int total = 0;
        for (int value : arr) {
            total += value;
        }
        return total;
    }

    /**
     * Computes the arithmetic mean of array elements.
     *
     * @param arr non-empty input array
     * @return average value
     */
    public static double average(int[] arr) {
        if (arr.length == 0) {
            return 0.0;
        }
        return (double) sum(arr) / arr.length;
    }

    /**
     * Finds the maximum element in a non-empty array.
     *
     * @param arr non-empty array
     * @return maximum value
     */
    public static int maximum(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    /**
     * Finds the minimum element in a non-empty array.
     *
     * @param arr non-empty array
     * @return minimum value
     */
    public static int minimum(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    /**
     * Inserts {@code value} at index {@code pos}, returning a new array.
     *
     * @param arr original array
     * @param pos insertion index ({@code 0 <= pos <= arr.length})
     * @param value value to insert
     * @return new array containing the inserted element
     */
    public static int[] insertAt(int[] arr, int pos, int value) {
        int[] result = new int[arr.length + 1];
        System.arraycopy(arr, 0, result, 0, pos);
        result[pos] = value;
        System.arraycopy(arr, pos, result, pos + 1, arr.length - pos);
        return result;
    }

    /**
     * Deletes the element at index {@code pos}, returning a new array.
     *
     * @param arr original array
     * @param pos index to remove ({@code 0 <= pos < arr.length})
     * @return new array with the element removed
     */
    public static int[] deleteAt(int[] arr, int pos) {
        int[] result = new int[arr.length - 1];
        System.arraycopy(arr, 0, result, 0, pos);
        System.arraycopy(arr, pos + 1, result, pos, arr.length - pos - 1);
        return result;
    }

    /**
     * Rotates {@code arr} left by one position in place.
     *
     * @param arr array to rotate
     */
    public static void leftRotateByOne(int[] arr) {
        if (arr.length <= 1) {
            return;
        }
        int first = arr[0];
        System.arraycopy(arr, 1, arr, 0, arr.length - 1);
        arr[arr.length - 1] = first;
    }

    /**
     * Moves all zero elements to the end of {@code arr} while preserving relative order.
     *
     * @param arr array to modify in place
     */
    public static void moveZerosToEnd(int[] arr) {
        int writeIndex = 0;
        for (int value : arr) {
            if (value != 0) {
                arr[writeIndex++] = value;
            }
        }
        while (writeIndex < arr.length) {
            arr[writeIndex++] = 0;
        }
    }

    /**
     * Finds the missing integer in an array containing {@code n} distinct values from {@code 0..n}.
     *
     * @param arr array of {@code n} distinct integers in {@code [0, n]}
     * @return the missing integer
     */
    public static int findMissingNumber(int[] arr) {
        int n = arr.length;
        int expected = n * (n + 1) / 2;
        return expected - sum(arr);
    }

    /**
     * Checks whether {@code arr} is sorted in non-decreasing order.
     *
     * @param arr input array
     * @return {@code true} if sorted ascending, {@code false} otherwise
     */
    public static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Demonstrates all array utility operations.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] base = {10, 20, 30, 40, 50};
        System.out.println("Sum: " + sum(base) + ", Avg: " + average(base));
        System.out.println("Min: " + minimum(base) + ", Max: " + maximum(base));
        printArray("Insert 25 at index 2", insertAt(new int[]{10, 20, 30, 40}, 2, 25));
        printArray("Delete index 2", deleteAt(base, 2));

        int[] toRotate = {1, 2, 3, 4, 5};
        leftRotateByOne(toRotate);
        printArray("Left rotate by 1", toRotate);

        int[] zeros = {0, 1, 0, 3, 12};
        moveZerosToEnd(zeros);
        printArray("Move zeros to end", zeros);

        System.out.println("Missing number in [3,0,1]: " + findMissingNumber(new int[]{3, 0, 1}));
        System.out.println("Is sorted: " + isSorted(base));
    }
}
