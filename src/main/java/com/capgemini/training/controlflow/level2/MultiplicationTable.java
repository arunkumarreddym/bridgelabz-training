package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Level 2, practice 3: MultiplicationTable.
 */
public class MultiplicationTable {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            final int START = 6, END = 9;
            // Calculate each product before displaying it.
            for (int i = START; i <= END; i++) {
                long product = (long) number * i;
                System.out.println(number + " * " + i + " = " + product);
            }
        }
    }
}
