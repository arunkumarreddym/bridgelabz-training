package com.capgemini.training.arrays.level1;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Level 1, practice 9: MatrixFlatten.
 */
public class MatrixFlatten {
    public static void main(String[] args) {
        // Read input and report invalid values.
        try (Scanner input = new Scanner(System.in)) {
            int rows = input.nextInt(), columns = input.nextInt();
            if (rows <= 0 || columns <= 0 || (long) rows * columns > 1000000) throw new IllegalArgumentException("Invalid matrix dimensions");
            int[][] matrix = new int[rows][columns];
            int[] array = new int[rows * columns];
            // Read the matrix using nested loops.
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[i].length; j++) matrix[i][j] = input.nextInt();
            }
            // Copy the matrix in row-major order.
            int index = 0;
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[i].length; j++) array[index++] = matrix[i][j];
            }
            System.out.println(java.util.Arrays.toString(array));
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.err.println("Missing input.");
        }
    }
}
