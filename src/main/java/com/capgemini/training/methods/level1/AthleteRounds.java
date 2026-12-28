package com.capgemini.training.methods.level1;

import java.util.Scanner;

// Java Methods Level 1: AthleteRounds
public class AthleteRounds {
    static double calculateRounds(double side1,double side2,double side3){final double DISTANCE_METERS=5000;
        return DISTANCE_METERS/(side1+side2+side3);
        }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        double side1=sc.nextDouble(),side2=sc.nextDouble(),side3=sc.nextDouble();
        if(side1<=0||side2<=0||side3<=0||side1+side2<=side3||side1+side3<=side2||side2+side3<=side1){System.out.println("Invalid triangle");
        return;
        }double rounds=calculateRounds(side1,side2,side3);
        System.out.println("Complete rounds: "+(long)Math.ceil(rounds));
        
        }
    }
}
