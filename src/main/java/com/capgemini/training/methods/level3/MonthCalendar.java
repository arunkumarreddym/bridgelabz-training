package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.Arrays;

// Java Methods Level 3: MonthCalendar
public class MonthCalendar {
    static String monthName(int month){String[] names={"January","February","March","April","May","June","July","August","September","October","November","December"};return names[month-1];}
    static boolean isLeapYear(int year){return year%400==0||(year%4==0&&year%100!=0);}
    static int daysInMonth(int month,int year){int[] days={31,28,31,30,31,30,31,31,30,31,30,31};return month==2&&isLeapYear(year)?29:days[month-1];}
    static int firstDay(int month,int year){int y0=year-(14-month)/12;int x=y0+y0/4-y0/100+y0/400;int m0=month+12*((14-month)/12)-2;return (1+x+31*m0/12)%7;}
    static void displayCalendar(int month,int year){System.out.println(monthName(month)+" "+year);System.out.println(" Su Mo Tu We Th Fr Sa");int start=firstDay(month,year);for(int i=0;i<start;i++)System.out.print("   ");for(int day=1;day<=daysInMonth(month,year);day++){System.out.printf("%3d",day);if((start+day)%7==0)System.out.println();}System.out.println();}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int month=sc.nextInt(),year=sc.nextInt();if(month<1||month>12||year<1582||year>9999){System.out.println("Invalid month or year");return;}displayCalendar(month,year);
        }
    }
}
