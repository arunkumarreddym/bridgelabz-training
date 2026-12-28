package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Level 1, practice 15: FactorialFor.
 */
public class FactorialFor {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number < 0 || number > 20) { System.out.println("Enter an integer from 0 to 20"); return; }
            long factorial = 1;
            // Multiply each integer using a for loop.
            for (int i = 1; i <= number; i++) factorial *= i;
            System.out.println("Factorial = " + factorial);
        }
    }
}
