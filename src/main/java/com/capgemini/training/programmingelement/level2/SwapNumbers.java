package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Swap two numbers using a temporary variable.
 * @author Arun Kumar Reddy
 * @since 26-12-2026
 */
public class SwapNumbers {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            double number1 = input.nextDouble();
            double number2 = input.nextDouble();
            double temporary = number1;
            number1 = number2;
            number2 = temporary;
            System.out.printf("The swapped numbers are %.2f and %.2f%n", number1, number2);
        }
    }
}
