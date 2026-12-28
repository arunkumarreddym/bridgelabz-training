package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Level 2, practice 1: OddEvenNumbers.
 */
public class OddEvenNumbers {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number <= 0) { System.out.println("Not a natural number"); return; }
            // Test parity for every natural number.
            for (long i = 1; i <= number; i++) {
                if (i % 2 == 0) System.out.println(i + " is even");
                else System.out.println(i + " is odd");
            }
        }
    }
}
