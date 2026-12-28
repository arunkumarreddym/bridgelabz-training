package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Level 1, practice 5: VotingEligibility.
 */
public class VotingEligibility {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            int age = input.nextInt();
            final int VOTING_AGE = 18;
            // Compare the age against the minimum voting age.
            if (age < 0) System.out.println("Invalid age");
            else if (age >= VOTING_AGE) System.out.println("The person's age is " + age + " and can vote.");
            else System.out.println("The person's age is " + age + " and cannot vote.");
        }
    }
}
