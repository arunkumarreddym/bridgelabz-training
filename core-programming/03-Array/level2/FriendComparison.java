package com.capgemini.training.arrays.level2;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Level 2, practice 2: FriendComparison.
 */
public class FriendComparison {
    public static void main(String[] args) {
        // Read input and report invalid values.
        try (Scanner input = new Scanner(System.in)) {
            String[] names = {"Amar", "Akbar", "Anthony"};
            int[] ages = new int[names.length];
            double[] heights = new double[names.length];
            // Read age and height for each friend.
            for (int i = 0; i < names.length; i++) {
                ages[i] = input.nextInt();
                heights[i] = input.nextDouble();
                if (ages[i] < 0 || !Double.isFinite(heights[i]) || heights[i] <= 0) throw new IllegalArgumentException("Invalid age or height");
            }
            // Find the minimum age and maximum height.
            int youngest = ages[0];
            double tallest = heights[0];
            for (int i = 1; i < names.length; i++) {
                if (ages[i] < youngest) youngest = ages[i];
                if (heights[i] > tallest) tallest = heights[i];
            }
            for (int i = 0; i < names.length; i++) {
                if (ages[i] == youngest) System.out.println("Youngest: " + names[i]);
                if (heights[i] == tallest) System.out.println("Tallest: " + names[i]);
            }
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.err.println("Missing input.");
        }
    }
}
