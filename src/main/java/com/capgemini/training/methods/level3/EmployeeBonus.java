package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.Arrays;

// Java Methods Level 3: EmployeeBonus
public class EmployeeBonus {
    static double[][] generateEmployees(int size){double[][] employees=new double[size][2];for(int i=0;i<size;i++){employees[i][0]=10000+(int)(Math.random()*90000);employees[i][1]=1+(int)(Math.random()*10);}return employees;}
    static double[][] calculateBonus(double[][] employees){double[][] result=new double[employees.length][2];for(int i=0;i<employees.length;i++){double rate=employees[i][1]>5?0.05:0.02;result[i][1]=employees[i][0]*rate;result[i][0]=employees[i][0]+result[i][1];}return result;}
    static void display(double[][] employees,double[][] result){double oldTotal=0,newTotal=0,bonusTotal=0;System.out.println("Old salary\tYears\tNew salary\tBonus");for(int i=0;i<employees.length;i++){System.out.printf("%.2f\t%.0f\t%.2f\t%.2f%n",employees[i][0],employees[i][1],result[i][0],result[i][1]);oldTotal+=employees[i][0];newTotal+=result[i][0];bonusTotal+=result[i][1];}System.out.printf("Totals: %.2f\t%.2f\t%.2f%n",oldTotal,newTotal,bonusTotal);}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        double[][] employees=generateEmployees(10);double[][] result=calculateBonus(employees);display(employees,result);
        }
    }
}
