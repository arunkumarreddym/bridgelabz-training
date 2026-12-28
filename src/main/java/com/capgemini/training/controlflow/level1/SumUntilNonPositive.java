package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Level 1, practice 11: SumUntilNonPositive.
 */
public class SumUntilNonPositive {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            double total = 0.0;
            // Stop before adding a zero or negative value.
            while (true) {
                double number = input.nextDouble();
                if (number <= 0) break;
                total += number;
            }
            System.out.println("Total = " + total);
        }
    }
}
