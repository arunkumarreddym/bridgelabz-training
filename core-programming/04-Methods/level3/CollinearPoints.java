package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.Arrays;

// Java Methods Level 3: CollinearPoints
public class CollinearPoints {
    static boolean checkSlope(double x1,double y1,double x2,double y2,double x3,double y3){return Math.abs((y2-y1)*(x3-x2)-(y3-y2)*(x2-x1))<1e-9;}
    static boolean checkArea(double x1,double y1,double x2,double y2,double x3,double y3){double area=Math.abs(x1*(y2-y3)+x2*(y3-y1)+x3*(y1-y2))/2;return area<1e-9;}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        double x1=sc.nextDouble(),y1=sc.nextDouble(),x2=sc.nextDouble(),y2=sc.nextDouble(),x3=sc.nextDouble(),y3=sc.nextDouble();System.out.println("Slope: "+checkSlope(x1,y1,x2,y2,x3,y3)+" Area: "+checkArea(x1,y1,x2,y2,x3,y3));
        }
    }
}
