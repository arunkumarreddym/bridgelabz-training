package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Find quotient and remainder.
 * @author Arun Kumar Reddy
 * @since 26-12-2026
 */
public class QuotientRemainder {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int number1 = input.nextInt();
            int number2 = input.nextInt();
            if (number2 == 0) {
                System.out.println("Divisor cannot be zero.");
                return;
            }
            int quotient = number1 / number2;
            int remainder = number1 % number2;
            System.out.printf("The Quotient is %d and Remainder is %d of two numbers %d and %d%n",
                    quotient, remainder, number1, number2);
        }
    }
}
