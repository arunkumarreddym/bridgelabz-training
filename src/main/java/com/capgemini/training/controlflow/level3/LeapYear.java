package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Level 3, practice 1: LeapYear.
 */
public class LeapYear {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int year = input.nextInt();
            final int FIRST_YEAR = 1582;
            // Apply Gregorian leap-year rules in order.
            if (year < FIRST_YEAR) System.out.println("Invalid Gregorian year");
            else if (year % 400 == 0) System.out.println(year + " is a Leap Year");
            else if (year % 100 == 0) System.out.println(year + " is not a Leap Year");
            else if (year % 4 == 0) System.out.println(year + " is a Leap Year");
            else System.out.println(year + " is not a Leap Year");
        }
    }
}
