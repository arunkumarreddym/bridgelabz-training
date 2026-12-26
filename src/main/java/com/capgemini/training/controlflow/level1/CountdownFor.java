package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Level 1, practice 9: CountdownFor.
 */
public class CountdownFor {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int counter = input.nextInt();
            // Print the countdown in descending order.
            for (int i = counter; i >= 1; i--) System.out.println(i);
        }
    }
}
