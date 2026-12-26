package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Level 1, practice 18: MultiplicationTable.
 */
public class MultiplicationTable {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int number = input.nextInt();
            final int START = 6, END = 9;
            // Print the requested portion of the multiplication table.
            for (int i = START; i <= END; i++) System.out.println(number + " * " + i + " = " + ((long) number * i));
        }
    }
}
