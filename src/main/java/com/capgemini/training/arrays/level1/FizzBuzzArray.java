package com.capgemini.training.arrays.level1;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Level 1, practice 10: FizzBuzzArray.
 */
public class FizzBuzzArray {
    public static void main(String[] args) {
        // Read input and report invalid values.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number <= 0 || number > 1000000) throw new IllegalArgumentException("Enter a positive integer up to 1000000");
            String[] results = new String[number + 1];
            // Store FizzBuzz values from zero through the requested number.
            for (int i = 0; i < results.length; i++) {
                if (i % 3 == 0 && i % 5 == 0) results[i] = "FizzBuzz";
                else if (i % 3 == 0) results[i] = "Fizz";
                else if (i % 5 == 0) results[i] = "Buzz";
                else results[i] = String.valueOf(i);
            }
            for (int i = 0; i < results.length; i++) System.out.println("Position " + i + " = " + results[i]);
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.err.println("Missing input.");
        }
    }
}
