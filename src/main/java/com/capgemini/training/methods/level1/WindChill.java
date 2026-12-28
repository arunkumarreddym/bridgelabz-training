package com.capgemini.training.methods.level1;

import java.util.Scanner;

// Java Methods Level 1: WindChill
public class WindChill {
    public double calculateWindChill(double temperature,double windSpeed){double windPower=Math.pow(windSpeed,0.16);
        return 35.74+0.6215*temperature+(0.4275*temperature-35.75)*windPower;
        }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        double temperature=sc.nextDouble(),windSpeed=sc.nextDouble();
        if(windSpeed<0){System.out.println("Invalid wind speed");
        return;
        }double result=new WindChill().calculateWindChill(temperature,windSpeed);
        System.out.printf("Wind chill: %.2f%n",result);
        
        }
    }
}
