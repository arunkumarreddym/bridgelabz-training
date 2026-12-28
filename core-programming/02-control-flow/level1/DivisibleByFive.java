package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Level 1, practice 1: DivisibleByFive.
 */
public class DivisibleByFive {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            // Check divisibility using the remainder.
            boolean divisible = number % 5 == 0;
            System.out.println("Is the number " + number + " divisible by 5? " + divisible);
        }
    }
}
