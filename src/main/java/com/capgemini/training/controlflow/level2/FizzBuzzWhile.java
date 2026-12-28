package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Level 2, practice 5: FizzBuzzWhile.
 */
public class FizzBuzzWhile {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            if (number <= 0) { System.out.println("Enter a positive integer"); return; }
            long counter = 1;
            // Apply FizzBuzz rules before advancing the counter.
            while (counter <= number) {
                if (counter % 3 == 0 && counter % 5 == 0) System.out.println("FizzBuzz");
                else if (counter % 3 == 0) System.out.println("Fizz");
                else if (counter % 5 == 0) System.out.println("Buzz");
                else System.out.println(counter);
                counter++;
            }
        }
    }
}
