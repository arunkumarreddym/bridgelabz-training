package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Level 3, practice 6: DigitCount.
 */
public class DigitCount {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            int count = 0;
            // A do-while loop also counts zero as one digit.
            do { number /= 10; count++; } while (number != 0);
            System.out.println("Number of digits = " + count);
        }
    }
}
