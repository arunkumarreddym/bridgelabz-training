package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.Arrays;

// Java Methods Level 3: NumberCheckerStatistics
public class NumberCheckerStatistics {
    static int countDigits(int number){return Integer.toString(number).length();}
    static int[] getDigits(int number){int[] digits=new int[countDigits(number)];for(int i=digits.length-1;i>=0;i--){digits[i]=number%10;number/=10;}return digits;}
    static int sumDigits(int[] digits){int sum=0;for(int digit:digits)sum+=digit;return sum;}
    static double sumSquares(int[] digits){double sum=0;for(int digit:digits)sum+=Math.pow(digit,2);return sum;}
    static boolean isHarshad(int number,int[] digits){int sum=sumDigits(digits);return sum!=0&&number%sum==0;}
    static int[][] frequency(int[] digits){int[][] result=new int[10][2];for(int i=0;i<10;i++)result[i][0]=i;for(int digit:digits)result[digit][1]++;return result;}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int number=sc.nextInt();if(number<0){System.out.println("Enter a nonnegative number");return;}int[] digits=getDigits(number);System.out.println("Sum: "+sumDigits(digits)+" Squares: "+sumSquares(digits)+" Harshad: "+isHarshad(number,digits));for(int[] row:frequency(digits))System.out.println(row[0]+": "+row[1]);
        }
    }
}
