package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Level 1, practice 8: CountdownWhile.
 */
public class CountdownWhile {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int counter = input.nextInt();
            // Decrease the countdown until it reaches one.
            while (counter >= 1) {
                System.out.println(counter);
                counter--;
            }
        }
    }
}
