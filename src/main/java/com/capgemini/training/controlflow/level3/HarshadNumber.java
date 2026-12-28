package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Level 3, practice 8: HarshadNumber.
 */
public class HarshadNumber {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number <= 0) { System.out.println("Enter a positive integer"); return; }
            int remaining = number, sum = 0;
            // Accumulate the digits without changing the original number.
            while (remaining != 0) { sum += remaining % 10; remaining /= 10; }
            System.out.println(number % sum == 0 ? "Harshad Number" : "Not a Harshad Number");
        }
    }
}
