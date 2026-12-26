package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Calculate rounds of a triangular park for a five kilometer run.
 * @author Arun Kumar Reddy
 * @since 26-12-2026
 */
public class AthleteRounds {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            double side1 = input.nextDouble();
            double side2 = input.nextDouble();
            double side3 = input.nextDouble();
            if (side1 <= 0 || side2 <= 0 || side3 <= 0
                    || side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) {
                System.out.println("Invalid triangle sides.");
                return;
            }
            final double TARGET_DISTANCE_METERS = 5000;
            double perimeter = side1 + side2 + side3;
            double rounds = TARGET_DISTANCE_METERS / perimeter;
            long completeRounds = (long) Math.ceil(rounds);
            System.out.printf("The total number of rounds the athlete will run is %.2f to complete 5 km%n", rounds);
            System.out.println("Minimum whole rounds: " + completeRounds);
        }
    }
}
