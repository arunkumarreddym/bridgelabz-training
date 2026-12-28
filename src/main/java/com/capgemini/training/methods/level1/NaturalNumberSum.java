package com.capgemini.training.methods.level1;

import java.util.Scanner;

// Java Methods Level 1: NaturalNumberSum
public class NaturalNumberSum {
    static long findSum(int number){long sum=0;
        for(long i=1;i<=number;i++)sum+=i;
        return sum;
        }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int number=sc.nextInt();
        if(number<1){System.out.println("Invalid natural number");
        return;
        }long sum=findSum(number);
        System.out.println(sum);
        
        }
    }
}
