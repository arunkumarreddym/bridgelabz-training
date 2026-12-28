package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Level 3, practice 9: AbundantNumber.
 */
public class AbundantNumber {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number <= 0) { System.out.println("Enter a positive integer"); return; }
            long sum = 0;
            // Add only proper divisors.
            for (int i = 1; i <= number / 2; i++) if (number % i == 0) sum += i;
            System.out.println(sum > number ? "Abundant Number" : "Not an Abundant Number");
        }
    }
}
