package com.capgemini.training.arrays.level1;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Level 1, practice 2: NumberClassification.
 */
public class NumberClassification {
    public static void main(String[] args) {
        // Read input and report invalid values.
        try (Scanner input = new Scanner(System.in)) {
            // Read five integers and classify their signs and parity.
            int[] numbers = new int[5];
            for (int i = 0; i < numbers.length; i++) numbers[i] = input.nextInt();
            for (int number : numbers) {
                if (number > 0) System.out.println(number + (number % 2 == 0 ? " is positive and even" : " is positive and odd"));
                else System.out.println(number + (number < 0 ? " is negative" : " is zero"));
            }
            // Compare the first and last elements.
            int first = numbers[0], last = numbers[numbers.length - 1];
            System.out.println(first == last ? "First and last are equal" : first > last ? "First is greater" : "First is less");
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.err.println("Missing input.");
        }
    }
}
