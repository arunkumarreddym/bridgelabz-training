package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Level 2, practice 10: GreatestFactorWhile.
 */
public class GreatestFactorWhile {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number <= 1) { System.out.println("No proper factor"); return; }
            int greatestFactor = 1, counter = number - 1;
            // Stop as soon as the largest proper divisor is found.
            while (counter >= 1) {
                if (number % counter == 0) { greatestFactor = counter; break; }
                counter--;
            }
            System.out.println("Greatest proper factor = " + greatestFactor);
        }
    }
}
