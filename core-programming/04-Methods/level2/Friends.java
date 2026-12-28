package com.capgemini.training.methods.level2;

import java.util.Scanner;

// Java Methods Level 2: Friends
public class Friends {
    static int findYoungest(int[] ages){int index=0;for(int i=1;i<ages.length;i++)if(ages[i]<ages[index])index=i;return index;}
    static int findTallest(double[] heights){int index=0;for(int i=1;i<heights.length;i++)if(heights[i]>heights[index])index=i;return index;}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        String[] names={"Amar","Akbar","Anthony"};int[] ages=new int[names.length];double[] heights=new double[names.length];
        for(int i=0;i<names.length;i++){System.out.println("Age and height of "+names[i]);ages[i]=sc.nextInt();heights[i]=sc.nextDouble();}
        System.out.println("Youngest: "+names[findYoungest(ages)]+" Tallest: "+names[findTallest(heights)]);
        }
    }
}
