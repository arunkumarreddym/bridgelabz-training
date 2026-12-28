package com.capgemini.training.arrays.level1;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Level 1, practice 5: PartialMultiplicationTable.
 */
public class PartialMultiplicationTable {
    public static void main(String[] args) {
        // Read input and report invalid values.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            final int START = 6, END = 9;
            long[] multiplicationResult = new long[END - START + 1];
            // Store products for multipliers six through nine.
            for (int i = 0; i < multiplicationResult.length; i++) multiplicationResult[i] = (long) number * (START + i);
            for (int i = 0; i < multiplicationResult.length; i++) System.out.println(number + " * " + (START + i) + " = " + multiplicationResult[i]);
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.err.println("Missing input.");
        }
    }
}
