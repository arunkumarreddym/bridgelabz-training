package com.capgemini.training.arrays.level2;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Level 2, practice 10: DigitFrequency.
 */
public class DigitFrequency {
    public static void main(String[] args) {
        // Read input and report invalid values.
        try (Scanner input = new Scanner(System.in)) {
            String number = input.next();
            if (!number.matches("[0-9]+")) throw new IllegalArgumentException("Enter a nonnegative integer");
            int[] digits = new int[number.length()], frequency = new int[10];
            // Store each digit and count occurrences.
            for (int i = 0; i < digits.length; i++) digits[i] = number.charAt(i) - '0';
            for (int digit : digits) frequency[digit]++;
            // Display all ten possible digit frequencies.
            for (int i = 0; i < frequency.length; i++) System.out.println(i + ": " + frequency[i]);
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.err.println("Missing input.");
        }
    }
}
