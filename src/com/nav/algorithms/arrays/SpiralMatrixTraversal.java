package com.nav.algorithms.arrays;

import java.util.ArrayList;
import java.util.List;

/**
 * Traverses a 2D matrix in clockwise spiral order.
 * <p>
 * Time Complexity: O(r * c) | Space Complexity: O(r * c) output list
 */
public class SpiralMatrixTraversal {

    /**
     * Returns all elements of {@code matrix} in clockwise spiral order.
     *
     * @param matrix 2D integer matrix
     * @return spiral-ordered list of elements
     */
    public static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return result;
        }

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int col = left; col <= right; col++) {
                result.add(matrix[top][col]);
            }
            top++;

            for (int row = top; row <= bottom; row++) {
                result.add(matrix[row][right]);
            }
            right--;

            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    result.add(matrix[bottom][col]);
                }
                bottom--;
            }

            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    result.add(matrix[row][left]);
                }
                left++;
            }
        }
        return result;
    }

    /**
     * Demonstrates clockwise spiral traversal on a 3x3 matrix.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("Spiral order: " + spiralOrder(matrix));
    }
}
