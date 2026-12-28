package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Calculate square side from perimeter.
 */
public class SquareSide {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter perimeter of the square: ");
        double perimeter = input.nextDouble();
        final int SIDE_COUNT = 4;
        double side = perimeter / SIDE_COUNT;
        System.out.printf("The length of the side is %.2f whose perimeter is %.2f%n",
                side, perimeter);
        input.close();
    }
}
