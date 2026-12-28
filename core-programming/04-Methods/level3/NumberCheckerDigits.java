package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.Arrays;

// Java Methods Level 3: NumberCheckerDigits
public class NumberCheckerDigits {
    static int countDigits(int number){return Integer.toString(number).length();}
    static int[] getDigits(int number){int[] digits=new int[countDigits(number)];for(int i=digits.length-1;i>=0;i--){digits[i]=number%10;number/=10;}return digits;}
    static boolean isDuck(int[] digits){for(int digit:digits)if(digit==0&&digits.length>1)return true;return false;}
    static boolean isArmstrong(int number,int[] digits){long sum=0;for(int digit:digits)sum+=(long)Math.pow(digit,digits.length);return sum==number;}
    static int[] largest(int[] digits){int first=Integer.MIN_VALUE,second=Integer.MIN_VALUE;for(int digit:digits){if(digit>first){second=first;first=digit;}else if(digit<first&&digit>second)second=digit;}return second==Integer.MIN_VALUE?new int[]{first}:new int[]{first,second};}
    static int[] smallest(int[] digits){int first=Integer.MAX_VALUE,second=Integer.MAX_VALUE;for(int digit:digits){if(digit<first){second=first;first=digit;}else if(digit>first&&digit<second)second=digit;}return second==Integer.MAX_VALUE?new int[]{first}:new int[]{first,second};}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int number=sc.nextInt();if(number<0){System.out.println("Enter a nonnegative number");return;}int[] digits=getDigits(number);
        System.out.println("Count: "+countDigits(number)+" Digits: "+Arrays.toString(digits));System.out.println("Duck: "+isDuck(digits)+" Armstrong: "+isArmstrong(number,digits));System.out.println("Largest distinct: "+Arrays.toString(largest(digits))+" Smallest distinct: "+Arrays.toString(smallest(digits)));
        }
    }
}
