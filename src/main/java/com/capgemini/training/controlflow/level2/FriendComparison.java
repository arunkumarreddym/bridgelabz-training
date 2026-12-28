package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Level 2, practice 6: FriendComparison.
 */
public class FriendComparison {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int amarAge = input.nextInt(), akbarAge = input.nextInt(), anthonyAge = input.nextInt();
            double amarHeight = input.nextDouble(), akbarHeight = input.nextDouble(), anthonyHeight = input.nextDouble();
            // Determine the minimum age and maximum height; print all ties.
            int youngest = Math.min(amarAge, Math.min(akbarAge, anthonyAge));
            double tallest = Math.max(amarHeight, Math.max(akbarHeight, anthonyHeight));
            if (amarAge == youngest) System.out.println("Youngest: Amar");
            if (akbarAge == youngest) System.out.println("Youngest: Akbar");
            if (anthonyAge == youngest) System.out.println("Youngest: Anthony");
            if (amarHeight == tallest) System.out.println("Tallest: Amar");
            if (akbarHeight == tallest) System.out.println("Tallest: Akbar");
            if (anthonyHeight == tallest) System.out.println("Tallest: Anthony");
        }
    }
}
