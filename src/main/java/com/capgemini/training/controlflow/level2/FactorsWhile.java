package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Level 2, practice 8: FactorsWhile.
 */
public class FactorsWhile {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number <= 0) { System.out.println("Enter a positive integer"); return; }
            int counter = 1;
            // Test all potential proper factors.
            while (counter < number) {
                if (number % counter == 0) System.out.println(counter);
                counter++;
            }
        }
    }
}
