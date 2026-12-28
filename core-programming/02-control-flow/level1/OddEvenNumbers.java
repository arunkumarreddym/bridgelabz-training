package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Level 1, practice 16: OddEvenNumbers.
 */
public class OddEvenNumbers {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number <= 0) { System.out.println("Not a natural number"); return; }
            // Classify each integer by its remainder when divided by two.
            for (long i = 1; i <= number; i++) System.out.println(i + (i % 2 == 0 ? " is even" : " is odd"));
        }
    }
}
