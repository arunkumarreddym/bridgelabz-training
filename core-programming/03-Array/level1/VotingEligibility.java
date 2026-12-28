package com.capgemini.training.arrays.level1;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Level 1, practice 1: VotingEligibility.
 */
public class VotingEligibility {
    public static void main(String[] args) {
        // Read input and report invalid values.
        try (Scanner input = new Scanner(System.in)) {
            // Store ages and report eligibility for each student.
            int[] ages = new int[10];
            for (int i = 0; i < ages.length; i++) ages[i] = input.nextInt();
            for (int age : ages) {
                if (age < 0) System.err.println("Invalid age: " + age);
                else System.out.println("The student with the age " + age
                        + (age >= 18 ? " can vote." : " cannot vote."));
            }
        } catch (InputMismatchException | IllegalArgumentException e) {
            System.err.println("Invalid input: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.err.println("Missing input.");
        }
    }
}
