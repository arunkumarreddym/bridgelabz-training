package com.capgemini.training.arrays.level1;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Level 1, practice 6: MeanHeight.
 */
public class MeanHeight {
    public static void main(String[] args) {
        // Read input and report invalid values.
        try (Scanner input = new Scanner(System.in)) {
            double[] heights = new double[11];
            double sum = 0;
            // Read positive finite heights and accumulate their total.
            for (int i = 0; i < heights.length; i++) {
                heights[i] = input.nextDouble();
                if (!Double.isFinite(heights[i]) || heights[i] <= 0) throw new IllegalArgumentException("Invalid height");
                sum += heights[i];
            }
            double mean = sum / heights.length;
            System.out.printf("Mean height = %.2f%n", mean);
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.err.println("Missing input.");
        }
    }
}
