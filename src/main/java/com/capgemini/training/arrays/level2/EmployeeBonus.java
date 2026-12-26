package com.capgemini.training.arrays.level2;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Level 2, practice 1: EmployeeBonus.
 */
public class EmployeeBonus {
    public static void main(String[] args) {
        // Read input and report invalid values.
        try (Scanner input = new Scanner(System.in)) {
            final int EMPLOYEES = 10;
            final double HIGH_RATE = 0.05, LOW_RATE = 0.02;
            double[] salaries = new double[EMPLOYEES], years = new double[EMPLOYEES];
            double[] bonuses = new double[EMPLOYEES], newSalaries = new double[EMPLOYEES];
            // Retry invalid salary or service inputs.
            for (int i = 0; i < salaries.length; i++) {
                double salary = input.nextDouble(), service = input.nextDouble();
                if (!Double.isFinite(salary) || !Double.isFinite(service) || salary < 0 || service < 0) {
                    System.err.println("Invalid salary or service; enter again.");
                    i--;
                    continue;
                }
                salaries[i] = salary;
                years[i] = service;
            }
            // Treat exactly five years as the lower-rate category.
            double totalBonus = 0, totalOldSalary = 0, totalNewSalary = 0;
            for (int i = 0; i < salaries.length; i++) {
                bonuses[i] = salaries[i] * (years[i] > 5 ? HIGH_RATE : LOW_RATE);
                newSalaries[i] = salaries[i] + bonuses[i];
                totalBonus += bonuses[i];
                totalOldSalary += salaries[i];
                totalNewSalary += newSalaries[i];
                System.out.printf("Employee %d: old %.2f, bonus %.2f, new %.2f%n", i + 1, salaries[i], bonuses[i], newSalaries[i]);
            }
            System.out.printf("Total bonus %.2f, old salary %.2f, new salary %.2f%n", totalBonus, totalOldSalary, totalNewSalary);
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.err.println("Missing input.");
        }
    }
}
