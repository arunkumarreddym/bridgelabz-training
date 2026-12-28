package com.capgemini.training.methods.level1;

import java.util.Scanner;

// Java Methods Level 1: SmallestAndLargest
public class SmallestAndLargest {
    public static int[] findSmallestAndLargest(int number1,int number2,int number3){
        return new int[]{Math.min(number1,Math.min(number2,number3)),Math.max(number1,Math.max(number2,number3))};
        }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int number1=sc.nextInt(),number2=sc.nextInt(),number3=sc.nextInt();
        int[] result=findSmallestAndLargest(number1,number2,number3);
        System.out.println("Smallest: "+result[0]+" Largest: "+result[1]);
        
        }
    }
}
