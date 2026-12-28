package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.Arrays;

// Java Methods Level 3: FootballHeights
public class FootballHeights {
    static int sum(int[] heights){int sum=0;for(int height:heights)sum+=height;return sum;}
    static double mean(int[] heights){return (double)sum(heights)/heights.length;}
    static int shortest(int[] heights){int result=heights[0];for(int height:heights)result=Math.min(result,height);return result;}
    static int tallest(int[] heights){int result=heights[0];for(int height:heights)result=Math.max(result,height);return result;}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int[] heights=new int[11];for(int i=0;i<heights.length;i++)heights[i]=150+(int)(Math.random()*101);
        System.out.println(Arrays.toString(heights));System.out.println("Shortest: "+shortest(heights)+" Tallest: "+tallest(heights)+" Mean: "+mean(heights));
        }
    }
}
