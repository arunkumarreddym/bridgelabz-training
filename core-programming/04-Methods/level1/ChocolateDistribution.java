package com.capgemini.training.methods.level1;

import java.util.Scanner;

// Java Methods Level 1: ChocolateDistribution
public class ChocolateDistribution {
    public static int[] findRemainderAndQuotient(int number,int divisor){
        return new int[]{number%divisor,number/divisor};
        }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int numberOfChocolates=sc.nextInt(),numberOfChildren=sc.nextInt();
        if(numberOfChocolates<0||numberOfChildren<=0){System.out.println("Invalid counts");
        return;
        }int[] result=findRemainderAndQuotient(numberOfChocolates,numberOfChildren);
        System.out.println("Each child: "+result[1]+" Remaining: "+result[0]);
        
        }
    }
}
