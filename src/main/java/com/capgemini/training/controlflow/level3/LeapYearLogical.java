package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Level 3, practice 2: LeapYearLogical.
 */
public class LeapYearLogical {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int year = input.nextInt();
            final int FIRST_YEAR = 1582;
            if (year < FIRST_YEAR) { System.out.println("Invalid Gregorian year"); return; }
            // Combine the century and divisibility rules into one condition.
            if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) System.out.println(year + " is a Leap Year");
            else System.out.println(year + " is not a Leap Year");
        }
    }
}
