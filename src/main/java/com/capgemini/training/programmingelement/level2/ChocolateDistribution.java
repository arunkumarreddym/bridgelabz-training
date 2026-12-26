package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Distribute chocolates equally among children.
 * @author Arun Kumar Reddy
 * @since 26-12-2026
 */
public class ChocolateDistribution {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int numberOfChocolates = input.nextInt();
            int numberOfChildren = input.nextInt();
            if (numberOfChocolates < 0 || numberOfChildren <= 0) {
                System.out.println("Invalid number of chocolates or children.");
                return;
            }
            int chocolatesPerChild = numberOfChocolates / numberOfChildren;
            int remainingChocolates = numberOfChocolates % numberOfChildren;
            System.out.printf("The number of chocolates each child gets is %d and the number of remaining chocolates are %d%n",
                    chocolatesPerChild, remainingChocolates);
        }
    }
}
