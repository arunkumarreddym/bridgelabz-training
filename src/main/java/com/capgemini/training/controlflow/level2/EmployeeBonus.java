package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Level 2, practice 2: EmployeeBonus.
 */
public class EmployeeBonus {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            double salary = input.nextDouble();
            int years = input.nextInt();
            final double BONUS_RATE = 0.05;
            final int REQUIRED_YEARS = 5;
            double bonus = 0;
            // Check eligibility before calculating the bonus.
            if (years > REQUIRED_YEARS) bonus = salary * BONUS_RATE;
            System.out.printf("Bonus amount = %.2f%n", bonus);
        }
    }
}
