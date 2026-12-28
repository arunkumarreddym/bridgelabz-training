package com.capgemini.training.arrays.level1;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Level 1, practice 4: NumberSum.
 */
public class NumberSum {
    public static void main(String[] args) {
        // Read input and report invalid values.
        try (Scanner input = new Scanner(System.in)) {
            double[] numbers = new double[10];
            int index = 0;
            // Stop at capacity or when a nonpositive sentinel is entered.
            while (true) {
                if (index == numbers.length) break;
                double number = input.nextDouble();
                if (!Double.isFinite(number)) throw new IllegalArgumentException("Invalid number");
                if (number <= 0) break;
                numbers[index++] = number;
            }
            // Display only the populated entries and calculate their sum.
            double total = 0;
            for (int i = 0; i < index; i++) {
                System.out.println(numbers[i]);
                total += numbers[i];
            }
            System.out.println("Total = " + total);
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.err.println("Missing input.");
        }
    }
}
