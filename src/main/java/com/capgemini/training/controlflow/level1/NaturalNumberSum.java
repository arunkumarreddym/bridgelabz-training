package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Level 1, practice 4: NaturalNumberSum.
 */
public class NaturalNumberSum {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            // Only positive integers are accepted here.
            if (number > 0) {
                long sum = (long) number * (number + 1L) / 2;
                System.out.println("The sum of " + number + " natural numbers is " + sum);
            } else {
                System.out.println("The number " + number + " is not a natural number");
            }
        }
    }
}
