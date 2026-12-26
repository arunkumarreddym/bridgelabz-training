package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Calculate simple interest.
 * @author Arun Kumar Reddy
 * @since 26-12-2026
 */
public class SimpleInterest {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            double principal = input.nextDouble();
            double rate = input.nextDouble();
            double time = input.nextDouble();
            final double PERCENT_FACTOR = 100;
            double simpleInterest = principal * rate * time / PERCENT_FACTOR;
            System.out.printf("The Simple Interest is %.2f for Principal %.2f, Rate of Interest %.2f and Time %.2f%n",
                    simpleInterest, principal, rate, time);
        }
    }
}
