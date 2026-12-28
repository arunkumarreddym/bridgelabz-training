package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Convert Celsius to Fahrenheit.
 * @author Arun Kumar Reddy
 * @since 26-12-2026
 */
public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            double celsius = input.nextDouble();
            final double SCALE = 9.0 / 5.0;
            final double OFFSET = 32;
            double fahrenheitResult = celsius * SCALE + OFFSET;
            System.out.printf("The %.2f celsius is %.2f fahrenheit%n", celsius, fahrenheitResult);
        }
    }
}
