package com.capgemini.training.methods.level1;

import java.util.Scanner;

// Java Methods Level 1: QuotientRemainder
public class QuotientRemainder {
    public static int[] findRemainderAndQuotient(int number,int divisor){
        return new int[]{number%divisor,number/divisor};
        }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int number=sc.nextInt(),divisor=sc.nextInt();
        if(divisor==0){System.out.println("Divisor must not be zero");
        return;
        }int[] result=findRemainderAndQuotient(number,divisor);
        System.out.println("Quotient: "+result[1]+" Remainder: "+result[0]);
        
        }
    }
}
