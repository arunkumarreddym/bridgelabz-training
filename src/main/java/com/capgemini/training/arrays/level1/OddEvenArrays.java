package com.capgemini.training.arrays.level1;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Level 1, practice 7: OddEvenArrays.
 */
public class OddEvenArrays {
    public static void main(String[] args) {
        // Read input and report invalid values.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number <= 0 || number > 1000000) throw new IllegalArgumentException("Enter a positive integer up to 1000000");
            int[] odd = new int[number / 2 + 1], even = new int[number / 2 + 1];
            int oddIndex = 0, evenIndex = 0;
            // Separate numbers according to parity.
            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) even[evenIndex++] = i;
                else odd[oddIndex++] = i;
            }
            System.out.println("Odd: " + java.util.Arrays.toString(java.util.Arrays.copyOf(odd, oddIndex)));
            System.out.println("Even: " + java.util.Arrays.toString(java.util.Arrays.copyOf(even, evenIndex)));
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.err.println("Missing input.");
        }
    }
}
