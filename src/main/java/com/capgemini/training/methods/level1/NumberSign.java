package com.capgemini.training.methods.level1;

import java.util.Scanner;

// Java Methods Level 1: NumberSign
public class NumberSign {
    static int checkSign(int number){return Integer.compare(number,0);
        }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int number=sc.nextInt();
        int sign=checkSign(number);
        System.out.println(sign==1?"Positive":sign==-1?"Negative":"Zero");
        
        }
    }
}
