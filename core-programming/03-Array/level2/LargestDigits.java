package com.capgemini.training.arrays.level2;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Level 2, practice 3: LargestDigits.
 */
public class LargestDigits {
    public static void main(String[] args) {
        // Read input and report invalid values.
        try (Scanner input = new Scanner(System.in)) {
            String number = input.next();
            if (!number.matches("[0-9]+")) throw new IllegalArgumentException("Enter a nonnegative integer");
            final int MAX_DIGIT = 10;
            int[] digits = new int[MAX_DIGIT];
            int index = 0;
            // Extract at most ten digits, starting from the units place.
            for (int i = number.length() - 1; i >= 0 && index < digits.length; i--) digits[index++] = number.charAt(i) - '0';
            // Find the largest and second distinct largest digits.
            int largest = -1, secondLargest = -1;
            for (int i = 0; i < index; i++) {
                int digit = digits[i];
                if (digit > largest) { secondLargest = largest; largest = digit; }
                else if (digit < largest && digit > secondLargest) secondLargest = digit;
            }
            System.out.println("Largest = " + largest);
            System.out.println(secondLargest < 0 ? "No distinct second largest digit" : "Second largest = " + secondLargest);
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.err.println("Missing input.");
        }
    }
}
