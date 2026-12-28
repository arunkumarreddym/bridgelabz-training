package com.capgemini.training.programmingelement.level1;

/**
 * Convert 10.8 kilometers to miles.
 */
public class DistanceConverter {
    public static void main(String[] args) {
        double kilometers = 10.8;
        final double KM_PER_MILE = 1.6;
        double miles = kilometers / KM_PER_MILE;
        System.out.printf("The distance %.1f km in miles is %.2f%n",
                kilometers, miles);
    }
}
