package com.capgemini.training.methods.level2;

import java.util.Scanner;

// Java Methods Level 2: LeapYear
public class LeapYear {
    static boolean isLeapYear(int year){return year%400==0||(year%4==0&&year%100!=0);}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int year=sc.nextInt();if(year<1582){System.out.println("Invalid Gregorian year");return;}
        boolean leap=isLeapYear(year);System.out.println(leap?"Leap Year":"Not a Leap Year");
        }
    }
}
