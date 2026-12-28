package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.Arrays;

// Java Methods Level 3: EuclideanDistance
public class EuclideanDistance {
    static double findDistance(double x1,double y1,double x2,double y2){return Math.sqrt(Math.pow(x2-x1,2)+Math.pow(y2-y1,2));}
    static double[] findEquation(double x1,double y1,double x2,double y2){if(x1==x2)return new double[0];double slope=(y2-y1)/(x2-x1);double intercept=y1-slope*x1;return new double[]{slope,intercept};}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        double x1=sc.nextDouble(),y1=sc.nextDouble(),x2=sc.nextDouble(),y2=sc.nextDouble();System.out.println("Distance: "+findDistance(x1,y1,x2,y2));double[] line=findEquation(x1,y1,x2,y2);if(x1==x2&&y1==y2)System.out.println("Identical points: no unique line");else if(line.length==0)System.out.println("Vertical line: x = "+x1);else System.out.println("y = "+line[0]+"x + "+line[1]);
        }
    }
}
