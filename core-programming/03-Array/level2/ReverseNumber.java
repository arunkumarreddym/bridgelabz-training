package com.capgemini.training.arrays.level2;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Level 2, practice 5: ReverseNumber.
 */
public class ReverseNumber {
    public static void main(String[] args) {
        // Read input and report invalid values.
        try (Scanner input = new Scanner(System.in)) {
            String number = input.next();
            if (!number.matches("[0-9]+")) throw new IllegalArgumentException("Enter a nonnegative integer");
            int[] digits = new int[number.length()], reversed = new int[digits.length];
            // Store digits in their original order.
            for (int i = 0; i < digits.length; i++) digits[i] = number.charAt(i) - '0';
            // Copy digits into a second array in reverse order.
            for (int i = 0; i < reversed.length; i++) reversed[i] = digits[digits.length - 1 - i];
            System.out.print("Reversed number: ");
            for (int digit : reversed) System.out.print(digit);
            System.out.println();
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.err.println("Missing input.");
        }
    }
}
