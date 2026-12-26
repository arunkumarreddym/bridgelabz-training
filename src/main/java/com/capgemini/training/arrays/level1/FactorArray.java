package com.capgemini.training.arrays.level1;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Level 1, practice 8: FactorArray.
 */
public class FactorArray {
    public static void main(String[] args) {
        // Read input and report invalid values.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number <= 0) throw new IllegalArgumentException("Enter a positive integer");
            int maxFactor = 10, index = 0;
            int[] factors = new int[maxFactor];
            // Grow the array whenever its capacity is reached.
            for (long i = 1; i <= number; i++) {
                if (number % i != 0) continue;
                if (index == factors.length) {
                    maxFactor *= 2;
                    int[] temp = new int[maxFactor];
                    for (int j = 0; j < factors.length; j++) temp[j] = factors[j];
                    factors = temp;
                }
                factors[index++] = (int) i;
            }
            System.out.println("Factors: " + java.util.Arrays.toString(java.util.Arrays.copyOf(factors, index)));
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.err.println("Missing input.");
        }
    }
}
