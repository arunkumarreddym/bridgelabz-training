package com.capgemini.training.methods.level1;

import java.util.Scanner;

// Java Methods Level 1: SimpleInterest
public class SimpleInterest {
    static double calculateSimpleInterest(double principal,double rate,double time){return principal*rate*time/100.0;
        }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        double principal=sc.nextDouble(),rate=sc.nextDouble(),time=sc.nextDouble();
         double interest=calculateSimpleInterest(principal,rate,time);
         System.out.printf("The Simple Interest is %.2f for Principal %.2f, Rate of Interest %.2f and Time %.2f%n",interest,principal,rate,time);
        
        }
    }
}
