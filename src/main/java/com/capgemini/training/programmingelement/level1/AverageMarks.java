package com.capgemini.training.programmingelement.level1;

/**
 * Calculate average PCM marks.
 */
public class AverageMarks {
    public static void main(String[] args) {
        double maths = 94, physics = 95, chemistry = 96;
        int subjectCount = 3;
        double average = (maths + physics + chemistry) / subjectCount;
        System.out.println("Sam's average mark in PCM is " + average);
    }
}
