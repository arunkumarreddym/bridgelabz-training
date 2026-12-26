package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Calculate triangle area in square centimeters and inches.
 */
public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter base and height in centimeters: ");
        double base = input.nextDouble();
        double height = input.nextDouble();
        final double CM_PER_INCH = 2.54;
        final double HALF = 0.5;
        double areaCm = HALF * base * height;
        double areaInches = areaCm / (CM_PER_INCH * CM_PER_INCH);
        System.out.printf("The area of the triangle is %.2f square centimeters "
                + "and %.2f square inches%n", areaCm, areaInches);
        input.close();
    }
}
