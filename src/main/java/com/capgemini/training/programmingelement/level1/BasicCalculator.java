package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Perform four arithmetic operations.
 */
public class BasicCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter two numbers (second must be nonzero): ");
        double number1 = input.nextDouble();
        double number2 = input.nextDouble();
        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;
        if (number2 != 0) {
            double division = number1 / number2;
            System.out.printf("The addition, subtraction, multiplication and division "
                    + "value of 2 numbers %.2f and %.2f is %.2f, %.2f, %.2f, and %.2f%n",
                    number1, number2, addition, subtraction, multiplication, division);
        } else {
            System.out.printf("Addition: %.2f, subtraction: %.2f, multiplication: %.2f%n",
                    addition, subtraction, multiplication);
            System.out.println("Division by zero is undefined.");
        }
        input.close();
    }
}
