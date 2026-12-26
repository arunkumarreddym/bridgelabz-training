package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Level 2, practice 12: PowerFor.
 */
public class PowerFor {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt(), power = input.nextInt();
            if (number <= 0 || power < 0) { System.out.println("Enter a positive base and nonnegative exponent"); return; }
            java.math.BigInteger result = java.math.BigInteger.ONE;
            // Repeated multiplication avoids primitive integer overflow.
            for (long i = 1; i <= power; i++) result = result.multiply(java.math.BigInteger.valueOf(number));
            System.out.println("Power = " + result);
        }
    }
}
