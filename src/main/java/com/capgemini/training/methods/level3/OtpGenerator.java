package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.Arrays;

// Java Methods Level 3: OtpGenerator
public class OtpGenerator {
    static int generateOtp(){return 100000+(int)(Math.random()*900000);}
    static boolean areUnique(int[] otps){for(int i=0;i<otps.length;i++)for(int j=i+1;j<otps.length;j++)if(otps[i]==otps[j])return false;return true;}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int[] otps=new int[10];for(int i=0;i<otps.length;i++)otps[i]=generateOtp();System.out.println(Arrays.toString(otps));System.out.println("Unique: "+areUnique(otps));
        }
    }
}
