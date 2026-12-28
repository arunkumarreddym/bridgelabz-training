package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Convert pounds to kilograms.
 * @author Arun Kumar Reddy
 * @since 26-12-2026
 */
public class WeightConverter {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            double weight = input.nextDouble();
            // One pound is exactly 0.45359237 kilograms.
            final double KG_PER_POUND = 0.45359237;
            double kilograms = weight * KG_PER_POUND;
            System.out.printf("The weight of the person in pound is %.2f and in kg is %.2f%n",
                    weight, kilograms);
        }
    }
}
