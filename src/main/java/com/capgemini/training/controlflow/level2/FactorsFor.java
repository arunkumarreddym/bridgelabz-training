package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Level 2, practice 7: FactorsFor.
 */
public class FactorsFor {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number <= 0) { System.out.println("Enter a positive integer"); return; }
            // Print proper factors as specified by the question's loop bound.
            for (int i = 1; i < number; i++) if (number % i == 0) System.out.println(i);
        }
    }
}
