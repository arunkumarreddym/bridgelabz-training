package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Calculate salary plus bonus.
 * @author Arun Kumar Reddy
 * @since 26-12-2026
 */
public class TotalIncome {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            double salary = input.nextDouble();
            double bonus = input.nextDouble();
            double income = salary + bonus;
            System.out.printf("The salary is INR %.2f and bonus is INR %.2f. Hence Total Income is INR %.2f%n",
                    salary, bonus, income);
        }
    }
}
