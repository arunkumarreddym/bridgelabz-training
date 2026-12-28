package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Level 1, practice 2: SmallestNumber.
 */
public class SmallestNumber {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int first = input.nextInt(), second = input.nextInt(), third = input.nextInt();
            // Include ties when checking the minimum.
            boolean smallest = first <= second && first <= third;
            System.out.println("Is the first number the smallest? " + smallest);
        }
    }
}
