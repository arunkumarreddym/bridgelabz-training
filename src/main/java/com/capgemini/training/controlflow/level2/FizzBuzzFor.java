package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Level 2, practice 4: FizzBuzzFor.
 */
public class FizzBuzzFor {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number <= 0) { System.out.println("Enter a positive integer"); return; }
            // Check the combined condition first.
            for (long i = 1; i <= number; i++) {
                if (i % 3 == 0 && i % 5 == 0) System.out.println("FizzBuzz");
                else if (i % 3 == 0) System.out.println("Fizz");
                else if (i % 5 == 0) System.out.println("Buzz");
                else System.out.println(i);
            }
        }
    }
}
