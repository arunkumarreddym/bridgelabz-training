package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.Arrays;

// Java Methods Level 3: NumberCheckerFactors
public class NumberCheckerFactors {
    static int[] findFactors(int number){int count=0;for(int i=1;i<=number;i++)if(number%i==0)count++;int[] factors=new int[count];int index=0;for(int i=1;i<=number;i++)if(number%i==0)factors[index++]=i;return factors;}
    static int greatestFactor(int[] factors){return factors[factors.length-1];}
    static long sumFactors(int[] factors){long sum=0;for(int factor:factors)sum+=factor;return sum;}
    static java.math.BigInteger productFactors(int[] factors){java.math.BigInteger product=java.math.BigInteger.ONE;for(int factor:factors)product=product.multiply(java.math.BigInteger.valueOf(factor));return product;}
    static double productCubes(int[] factors){double product=1;for(int factor:factors)product*=Math.pow(factor,3);return product;}
    static boolean isPerfect(int number,int[] factors){return sumFactors(factors)-number==number;}
    static boolean isAbundant(int number,int[] factors){return sumFactors(factors)-number>number;}
    static boolean isDeficient(int number,int[] factors){return sumFactors(factors)-number<number;}
    static int factorial(int digit){int result=1;for(int i=2;i<=digit;i++)result*=i;return result;}
    static boolean isStrong(int number){int sum=0,temp=number;do{sum+=factorial(temp%10);temp/=10;}while(temp>0);return sum==number;}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int number=sc.nextInt();if(number<=0||number>1000000){System.out.println("Enter a positive integer up to 1000000");return;}int[] factors=findFactors(number);System.out.println(Arrays.toString(factors));System.out.println("Greatest: "+greatestFactor(factors)+" Sum: "+sumFactors(factors)+" Product: "+productFactors(factors)+" Product of cubes: "+productCubes(factors));System.out.println("Perfect: "+isPerfect(number,factors)+" Abundant: "+isAbundant(number,factors)+" Deficient: "+isDeficient(number,factors)+" Strong: "+isStrong(number));
        }
    }
}
