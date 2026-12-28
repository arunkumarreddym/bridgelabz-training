package com.capgemini.training.methods.level2;

import java.util.Scanner;

// Java Methods Level 2: UnitConvertorOther
public class UnitConvertorOther {
    public static double convertFahrenheitToCelsius(double fahrenheit){return (fahrenheit-32)*5/9;}
    public static double convertCelsiusToFahrenheit(double celsius){return celsius*9/5+32;}
    public static double convertPoundsToKilograms(double pounds){return pounds*0.453592;}
    public static double convertKilogramsToPounds(double kilograms){return kilograms*2.20462;}
    public static double convertGallonsToLiters(double gallons){return gallons*3.78541;}
    public static double convertLitersToGallons(double liters){return liters*0.264172;}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        double value=sc.nextDouble();
        System.out.println("F to C: "+convertFahrenheitToCelsius(value));
        System.out.println("C to F: "+convertCelsiusToFahrenheit(value));
        System.out.println("lb to kg: "+convertPoundsToKilograms(value));
        System.out.println("kg to lb: "+convertKilogramsToPounds(value));
        System.out.println("gal to L: "+convertGallonsToLiters(value));
        System.out.println("L to gal: "+convertLitersToGallons(value));
        }
    }
}
