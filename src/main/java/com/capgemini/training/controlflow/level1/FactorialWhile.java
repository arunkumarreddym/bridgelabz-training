package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Level 1, practice 14: FactorialWhile.
 */
public class FactorialWhile {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number < 0 || number > 20) { System.out.println("Enter an integer from 0 to 20"); return; }
            long factorial = 1;
            int counter = 1;
            // Multiply each integer using a while loop.
            while (counter <= number) { factorial *= counter; counter++; }
            System.out.println("Factorial = " + factorial);
        }
    }
}
