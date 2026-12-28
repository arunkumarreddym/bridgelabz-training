package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Level 1, practice 10: SumUntilZero.
 */
public class SumUntilZero {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            double total = 0.0;
            // Read values until the zero sentinel appears.
            double number = input.nextDouble();
            while (number != 0) {
                total += number;
                number = input.nextDouble();
            }
            System.out.println("Total = " + total);
        }
    }
}
