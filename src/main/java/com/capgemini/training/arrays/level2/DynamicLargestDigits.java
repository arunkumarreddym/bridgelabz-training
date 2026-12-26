package com.capgemini.training.arrays.level2;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Level 2, practice 4: DynamicLargestDigits.
 */
public class DynamicLargestDigits {
    public static void main(String[] args) {
        // Read input and report invalid values.
        try (Scanner input = new Scanner(System.in)) {
            String number = input.next();
            if (!number.matches("[0-9]+")) throw new IllegalArgumentException("Enter a nonnegative integer");
            final int GROWTH = 10;
            int[] digits = new int[GROWTH];
            int index = 0;
            // Expand capacity by ten to retain every digit.
            for (int i = number.length() - 1; i >= 0; i--) {
                if (index == digits.length) {
                    int[] temp = new int[digits.length + GROWTH];
                    for (int j = 0; j < digits.length; j++) temp[j] = digits[j];
                    digits = temp;
                }
                digits[index++] = number.charAt(i) - '0';
            }
            int largest = -1, secondLargest = -1;
            // Find the two largest distinct digits.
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
