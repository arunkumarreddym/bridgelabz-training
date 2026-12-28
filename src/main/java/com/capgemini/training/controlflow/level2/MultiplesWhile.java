package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Level 2, practice 13: MultiplesWhile.
 */
public class MultiplesWhile {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            final int LIMIT = 100;
            if (number <= 0 || number >= LIMIT) { System.out.println("Enter a number from 1 to 99"); return; }
            int counter = LIMIT - 1;
            // Test each candidate below the limit.
            while (counter >= 1) {
                if (counter % number == 0) System.out.println(counter);
                counter--;
            }
        }
    }
}
