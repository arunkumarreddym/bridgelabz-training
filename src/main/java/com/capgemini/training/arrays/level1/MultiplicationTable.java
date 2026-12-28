package com.capgemini.training.arrays.level1;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Level 1, practice 3: MultiplicationTable.
 */
public class MultiplicationTable {
    public static void main(String[] args) {
        // Read input and report invalid values.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            long[] products = new long[10];
            // Calculate and store products.
            for (int i = 0; i < products.length; i++) products[i] = (long) number * (i + 1);
            // Display the stored multiplication table.
            for (int i = 0; i < products.length; i++) System.out.println(number + " * " + (i + 1) + " = " + products[i]);
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.err.println("Missing input.");
        }
    }
}
