package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.Arrays;

// Java Methods Level 3: NumberCheckerSpecial
public class NumberCheckerSpecial {
    static boolean isPrime(int number){if(number<2)return false;for(int i=2;i<=number/i;i++)if(number%i==0)return false;return true;}
    static long sumDigits(long number){long sum=0;do{sum+=number%10;number/=10;}while(number>0);return sum;}
    static boolean isNeon(int number){return sumDigits((long)number*number)==number;}
    static boolean isSpy(int number){long product=1;int temp=number;do{product*=temp%10;temp/=10;}while(temp>0);return product==sumDigits(number);}
    static boolean isAutomorphic(int number){long divisor=10;while(divisor<=number)divisor*=10;return (long)number*number%divisor==number;}
    static boolean isBuzz(int number){return number%7==0||number%10==7;}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int number=sc.nextInt();if(number<0){System.out.println("Enter a nonnegative number");return;}System.out.println("Prime: "+isPrime(number)+" Neon: "+isNeon(number)+" Spy: "+isSpy(number)+" Automorphic: "+isAutomorphic(number)+" Buzz: "+isBuzz(number));
        }
    }
}
