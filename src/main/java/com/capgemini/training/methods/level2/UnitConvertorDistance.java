package com.capgemini.training.methods.level2;

import java.util.Scanner;

// Java Methods Level 2: UnitConvertorDistance
public class UnitConvertorDistance {
    public static double convertKmToMiles(double km){return km*0.621371;}
    public static double convertMilesToKm(double miles){return miles*1.60934;}
    public static double convertMetersToFeet(double meters){return meters*3.28084;}
    public static double convertFeetToMeters(double feet){return feet*0.3048;}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        double value=sc.nextDouble();
        System.out.println("km to miles: "+convertKmToMiles(value));
        System.out.println("miles to km: "+convertMilesToKm(value));
        System.out.println("meters to feet: "+convertMetersToFeet(value));
        System.out.println("feet to meters: "+convertFeetToMeters(value));
        }
    }
}
