package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Level 1, practice 17: EmployeeBonus.
 */
public class EmployeeBonus {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            double salary = input.nextDouble();
            int years = input.nextInt();
            final int REQUIRED_YEARS = 5;
            final double BONUS_RATE = 0.05;
            // Award the bonus only after more than five years of service.
            double bonus = years > REQUIRED_YEARS ? salary * BONUS_RATE : 0;
            System.out.printf("Bonus amount = %.2f%n", bonus);
        }
    }
}
