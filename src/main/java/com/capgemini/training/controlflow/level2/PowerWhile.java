package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Level 2, practice 14: PowerWhile.
 */
public class PowerWhile {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt(), power = input.nextInt();
            if (number <= 0 || power < 0) { System.out.println("Enter a positive base and nonnegative exponent"); return; }
            java.math.BigInteger result = java.math.BigInteger.ONE;
            int counter = 0;
            // Multiply exactly power times.
            while (counter < power) {
                result = result.multiply(java.math.BigInteger.valueOf(number));
                counter++;
            }
            System.out.println("Power = " + result);
        }
    }
}
