package com.nav.algorithms.arrays;

import java.util.Arrays;

/**
 * Rotates an {@code n x n} matrix 90 degrees clockwise in place (vertical flip + transpose).
 * <p>
 * Time Complexity: O(n^2) | Space Complexity: O(1)
 */
public class RotateMatrix90 {

    /**
     * Rotates the square {@code matrix} 90 degrees clockwise in place.
     *
     * @param matrix square {@code n x n} integer matrix
     */
    public static void rotateClockwise(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n / 2; i++) {
            int[] temp = matrix[i];
            matrix[i] = matrix[n - 1 - i];
            matrix[n - 1 - i] = temp;
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }

    /**
     * Demonstrates in-place 90-degree clockwise matrix rotation.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        rotateClockwise(matrix);
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }
}
