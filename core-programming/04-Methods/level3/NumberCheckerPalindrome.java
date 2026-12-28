package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.Arrays;

// Java Methods Level 3: NumberCheckerPalindrome
public class NumberCheckerPalindrome {
    static int countDigits(int number){return Integer.toString(number).length();}
    static int[] getDigits(int number){int[] digits=new int[countDigits(number)];for(int i=digits.length-1;i>=0;i--){digits[i]=number%10;number/=10;}return digits;}
    static boolean isDuck(int[] digits){for(int digit:digits)if(digit==0&&digits.length>1)return true;return false;}
    static int[] reverse(int[] digits){int[] result=new int[digits.length];for(int i=0;i<digits.length;i++)result[i]=digits[digits.length-1-i];return result;}
    static boolean compareArrays(int[] first,int[] second){return Arrays.equals(first,second);}
    static boolean isPalindrome(int[] digits){return compareArrays(digits,reverse(digits));}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int number=sc.nextInt();if(number<0){System.out.println("Enter a nonnegative number");return;}int[] digits=getDigits(number);System.out.println("Reversed: "+Arrays.toString(reverse(digits))+" Palindrome: "+isPalindrome(digits)+" Duck: "+isDuck(digits));
        }
    }
}
