package com.nav.algorithms.arrays;

/**
 * Demonstrates 2D matrix traversal and primary diagonal extraction.
 * <p>
 * Time Complexity: O(r * c) for full print, O(min(r, c)) for diagonal | Space Complexity: O(1)
 */
public class MatrixDiagonalAndPrint {

    /**
     * Prints all elements of a 2D matrix row by row.
     *
     * @param matrix 2D integer matrix
     */
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }

    /**
     * Prints the primary diagonal elements of a matrix.
     *
     * @param matrix 2D integer matrix
     */
    public static void printPrimaryDiagonal(int[][] matrix) {
        for (int i = 0; i < matrix.length && i < matrix[i].length; i++) {
            System.out.print(matrix[i][i] + " ");
        }
        System.out.println();
    }

    /**
     * Demonstrates 2D matrix and diagonal printing.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("Full matrix:");
        printMatrix(matrix);
        System.out.print("Primary diagonal: ");
        printPrimaryDiagonal(matrix);
    }
}
