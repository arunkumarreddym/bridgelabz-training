package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Evaluate integer operator precedence.
 * @author Arun Kumar Reddy
 * @since 26-12-2026
 */
public class IntOperation {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int a = input.nextInt();
            int b = input.nextInt();
            int c = input.nextInt();
            if (b == 0) {
                System.out.println("b cannot be zero.");
                return;
            }
            // Multiplication, division and remainder precede addition.
            int result1 = a + b * c;
            int result2 = a * b + c;
            int result3 = c + a / b;
            int result4 = a % b + c;
            System.out.printf("The results of Int Operations are %d, %d, %d, and %d%n",
                    result1, result2, result3, result4);
        }
    }
}
