package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Convert kilometers to miles using input.
 */
public class DistanceConversionInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter distance in kilometers: ");
        double km = input.nextDouble();
        final double KM_PER_MILE = 1.6;
        double miles = km / KM_PER_MILE;
        System.out.printf("The total miles is %.2f mile for the given %.2f km%n",
                miles, km);
        input.close();
    }
}
