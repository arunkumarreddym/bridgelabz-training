package com.capgemini.training.methods.level2;

import java.util.Scanner;

// Java Methods Level 2: RecursiveSum
public class RecursiveSum {
    static long recursiveSum(int number){return number==0?0:number+recursiveSum(number-1);}
    static long formulaSum(int number){return (long)number*(number+1L)/2;}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int number=sc.nextInt();
        if(number<1||number>1000){System.out.println("Enter a natural number from 1 to 1000 for recursion");return;}
        long recursive=recursiveSum(number),formula=formulaSum(number);
        System.out.println("Recursive: "+recursive+" Formula: "+formula+" Equal: "+(recursive==formula));
        }
    }
}
