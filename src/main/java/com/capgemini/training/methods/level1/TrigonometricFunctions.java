package com.capgemini.training.methods.level1;

import java.util.Scanner;

// Java Methods Level 1: TrigonometricFunctions
public class TrigonometricFunctions {
    public double[] calculateTrigonometricFunctions(double angle){
        double radians=Math.toRadians(angle);
        return new double[]{Math.sin(radians),Math.cos(radians),Math.tan(radians)};
        }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        double angle=sc.nextDouble();
        double[] result=new TrigonometricFunctions().calculateTrigonometricFunctions(angle);
        System.out.println("Sine: "+result[0]+" Cosine: "+result[1]+" Tangent: "+result[2]);
        
        }
    }
}
