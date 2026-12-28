package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Level 3, practice 4: PrimeNumber.
 */
public class PrimeNumber {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            boolean isPrime = number > 1;
            // A divisor below the number proves that it is composite.
            for (int i = 2; isPrime && i <= number / i; i++) {
                if (number % i == 0) { isPrime = false; break; }
            }
            System.out.println(number + (isPrime ? " is a Prime Number" : " is not a Prime Number"));
        }
    }
}
