package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Convert feet to yards and miles.
 */
public class FeetConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();
        final int FEET_PER_YARD = 3;
        final int YARDS_PER_MILE = 1760;
        double yards = distanceInFeet / FEET_PER_YARD;
        double miles = yards / YARDS_PER_MILE;
        System.out.printf("The distance %.2f feet is %.2f yards and %.4f miles%n",
                distanceInFeet, yards, miles);
        input.close();
    }
}
