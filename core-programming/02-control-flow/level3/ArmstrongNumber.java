package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Level 3, practice 5: ArmstrongNumber.
 */
public class ArmstrongNumber {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number < 0) { System.out.println("Enter a nonnegative integer"); return; }
            int originalNumber = number, sum = 0;
            // Sum the cubes of digits, as required in this exercise.
            while (originalNumber != 0) {
                int digit = originalNumber % 10;
                sum += digit * digit * digit;
                originalNumber /= 10;
            }
            System.out.println(number + (sum == number ? " is an Armstrong number" : " is not an Armstrong number"));
        }
    }
}
