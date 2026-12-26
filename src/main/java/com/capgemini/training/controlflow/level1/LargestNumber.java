package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Level 1, practice 3: LargestNumber.
 */
public class LargestNumber {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int first = input.nextInt(), second = input.nextInt(), third = input.nextInt();
            // Check each number independently so ties are reported.
            System.out.println("Is the first number the largest? " + (first >= second && first >= third));
            System.out.println("Is the second number the largest? " + (second >= first && second >= third));
            System.out.println("Is the third number the largest? " + (third >= first && third >= second));
        }
    }
}
