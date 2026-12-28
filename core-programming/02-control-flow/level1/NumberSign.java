package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Level 1, practice 6: NumberSign.
 */
public class NumberSign {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            // Classify the number by its sign.
            if (number > 0) System.out.println("Positive");
            else if (number < 0) System.out.println("Negative");
            else System.out.println("Zero");
        }
    }
}
