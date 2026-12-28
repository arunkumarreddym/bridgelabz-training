package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Level 2, practice 9: GreatestFactorFor.
 */
public class GreatestFactorFor {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number <= 1) { System.out.println("No proper factor"); return; }
            int greatestFactor = 1;
            // Search downward and stop at the first divisor.
            for (int i = number - 1; i >= 1; i--) {
                if (number % i == 0) { greatestFactor = i; break; }
            }
            System.out.println("Greatest proper factor = " + greatestFactor);
        }
    }
}
