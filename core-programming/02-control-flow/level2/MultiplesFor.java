package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Level 2, practice 11: MultiplesFor.
 */
public class MultiplesFor {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            final int LIMIT = 100;
            if (number <= 0 || number >= LIMIT) { System.out.println("Enter a number from 1 to 99"); return; }
            // Test candidates strictly below 100 in descending order.
            for (int i = LIMIT - 1; i >= 1; i--) {
                if (i % number != 0) continue;
                System.out.println(i);
            }
        }
    }
}
