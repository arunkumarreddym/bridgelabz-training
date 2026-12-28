package com.capgemini.training.methods.level1;

import java.util.Scanner;

// Java Methods Level 1: SpringSeason
public class SpringSeason {
    static boolean isSpringSeason(int month,int day){return (month==3&&day>=20&&day<=31)||(month==4&&day>=1&&day<=30)||(month==5&&day>=1&&day<=31)||(month==6&&day>=1&&day<=20);
        }

    public static void main(String[] args) {
        if(args.length!=2){System.out.println("Provide month and day as arguments");
        return;
        }int month=Integer.parseInt(args[0]),day=Integer.parseInt(args[1]);
        boolean spring=isSpringSeason(month,day);
        System.out.println(spring?"Its a Spring Season":"Not a Spring Season");
        
    }
}
