package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Calculate maximum possible handshakes.
 */
public class HandshakeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();
        final int PAIR_SIZE = 2;
        long handshakes = (long) numberOfStudents * (numberOfStudents - 1) / PAIR_SIZE;
        System.out.println("The maximum number of possible handshakes is " + handshakes);
        input.close();
    }
}
