package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Evaluate floating-point operator precedence.
 * @author Arun Kumar Reddy
 * @since 26-12-2026
 */
public class DoubleOpt {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            double a = input.nextDouble();
            double b = input.nextDouble();
            double c = input.nextDouble();
            if (b == 0) {
                System.out.println("b cannot be zero.");
                return;
            }
            double result1 = a + b * c;
            double result2 = a * b + c;
            double result3 = c + a / b;
            double result4 = a % b + c;
            System.out.printf("The results of Double Operations are %.2f, %.2f, %.2f, and %.2f%n",
                    result1, result2, result3, result4);
        }
    }
}
