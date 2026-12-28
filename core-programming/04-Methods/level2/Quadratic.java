package com.capgemini.training.methods.level2;

import java.util.Scanner;

// Java Methods Level 2: Quadratic
public class Quadratic {
    static double[] findRoots(double a,double b,double c){
        double delta=Math.pow(b,2)-4*a*c;
        if(delta<0)return new double[0];
        if(delta==0)return new double[]{-b/(2*a)};
        double squareRoot=Math.sqrt(delta);
        return new double[]{(-b+squareRoot)/(2*a),(-b-squareRoot)/(2*a)};
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        double a=sc.nextDouble(),b=sc.nextDouble(),c=sc.nextDouble();
        if(a==0){System.out.println("Not a quadratic equation");return;}
        double[] roots=findRoots(a,b,c);System.out.println(roots.length==0?"No real roots":java.util.Arrays.toString(roots));
        }
    }
}
