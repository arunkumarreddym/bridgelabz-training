package com.capgemini.training.methods.level2;

import java.util.Scanner;

// Java Methods Level 2: Factors
public class Factors {
    public static int[] findFactors(int number) {
        int count=0;
        for(int i=1;i<=number;i++) if(number%i==0) count++;
        int[] factors=new int[count]; int index=0;
        for(int i=1;i<=number;i++) if(number%i==0) factors[index++]=i;
        return factors;
    }
    static long sumFactors(int[] factors){long sum=0;for(int factor:factors)sum+=factor;return sum;}
    static java.math.BigInteger productFactors(int[] factors){java.math.BigInteger product=java.math.BigInteger.ONE;for(int factor:factors)product=product.multiply(java.math.BigInteger.valueOf(factor));return product;}
    static double sumSquares(int[] factors){double sum=0;for(int factor:factors)sum+=Math.pow(factor,2);return sum;}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int number=sc.nextInt();
        if(number<=0){System.out.println("Enter a positive integer");return;}
        int[] factors=findFactors(number);
        System.out.println(java.util.Arrays.toString(factors));
        System.out.println("Sum: "+sumFactors(factors)+" Product: "+productFactors(factors)+" Sum of squares: "+sumSquares(factors));
        }
    }
}
