package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Level 1, practice 12: NaturalSumWhile.
 */
public class NaturalSumWhile {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number <= 0) { System.out.println("Not a natural number"); return; }
            long sum = 0, counter = 1;
            // Accumulate the numbers and compare with the formula.
            while (counter <= number) { sum += counter; counter++; }
            long formula = (long) number * (number + 1L) / 2;
            System.out.println("Loop sum = " + sum + ", formula = " + formula + ", equal = " + (sum == formula));
        }
    }
}
