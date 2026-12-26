package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Convert Fahrenheit to Celsius.
 * @author Arun Kumar Reddy
 * @since 26-12-2026
 */
public class FahrenheitToCelsius {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            double fahrenheit = input.nextDouble();
            final double SCALE = 5.0 / 9.0;
            final double OFFSET = 32;
            double celsiusResult = (fahrenheit - OFFSET) * SCALE;
            System.out.printf("The %.2f fahrenheit is %.2f celsius%n", fahrenheit, celsiusResult);
        }
    }
}
