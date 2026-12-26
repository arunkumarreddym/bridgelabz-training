package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Compute travel distance and time from user input.
 * @author Arun Kumar Reddy
 * @since 26-12-2026
 */
public class TravelComputation {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Enter traveler name, origin, intermediate city and destination on separate lines:");
            String name = input.nextLine();
            String fromCity = input.nextLine();
            String viaCity = input.nextLine();
            String toCity = input.nextLine();
            System.out.println("Enter two leg distances in miles:");
            double distanceFromToVia = input.nextDouble();
            double distanceViaToFinalCity = input.nextDouble();
            System.out.println("Enter hours and minutes for each leg:");
            int firstHours = input.nextInt();
            int firstMinutes = input.nextInt();
            int secondHours = input.nextInt();
            int secondMinutes = input.nextInt();
            final int MINUTES_PER_HOUR = 60;
            double totalDistance = distanceFromToVia + distanceViaToFinalCity;
            int totalTime = (firstHours + secondHours) * MINUTES_PER_HOUR
                    + firstMinutes + secondMinutes;
            System.out.printf("The total distance travelled by %s from %s to %s via %s is %.2f miles and the total time is %d minutes%n",
                    name, fromCity, toCity, viaCity, totalDistance, totalTime);
        }
    }
}
