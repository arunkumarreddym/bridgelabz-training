package com.capgemini.training.methods.level2;

import java.util.Scanner;

// Java Methods Level 2: StudentVoteChecker
public class StudentVoteChecker {
    public boolean canStudentVote(int age){return age>=18;}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        final int STUDENT_COUNT=10;
        int[] ages=new int[STUDENT_COUNT];StudentVoteChecker checker=new StudentVoteChecker();
        for(int i=0;i<ages.length;i++){ages[i]=sc.nextInt();System.out.println("Student "+(i+1)+": "+(checker.canStudentVote(ages[i])?"Can vote":"Cannot vote"));}
        }
    }
}
