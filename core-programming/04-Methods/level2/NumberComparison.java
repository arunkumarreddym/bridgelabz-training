package com.capgemini.training.methods.level2;

import java.util.Scanner;

// Java Methods Level 2: NumberComparison
public class NumberComparison {
    static boolean isPositive(int number){return number>0;}
    static boolean isEven(int number){return number%2==0;}
    static int compare(int number1,int number2){return Integer.compare(number1,number2);}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int[] numbers=new int[5];
        for(int i=0;i<numbers.length;i++){numbers[i]=sc.nextInt();int number=numbers[i];System.out.println(isPositive(number)?(isEven(number)?"Positive even":"Positive odd"):number<0?"Negative":"Zero");}
        int result=compare(numbers[0],numbers[numbers.length-1]);System.out.println(result==0?"Equal":result>0?"First is greater":"First is less");
        }
    }
}
