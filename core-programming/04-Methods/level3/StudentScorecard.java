package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.Arrays;

// Java Methods Level 3: StudentScorecard
public class StudentScorecard {
    static int[][] generateScores(int count){int[][] scores=new int[count][3];for(int[] row:scores)for(int i=0;i<row.length;i++)row[i]=10+(int)(Math.random()*90);return scores;}
    static double round(double value){return Math.round(value*100)/100.0;}
    static double[][] calculateResults(int[][] scores){double[][] result=new double[scores.length][3];for(int i=0;i<scores.length;i++){int total=0;for(int score:scores[i])total+=score;result[i][0]=total;result[i][1]=round(total/3.0);result[i][2]=round(total*100.0/300);}return result;}
    static void display(int[][] scores,double[][] result){System.out.println("Physics\tChemistry\tMath\tTotal\tAverage\tPercentage");for(int i=0;i<scores.length;i++)System.out.printf("%d\t%d\t%d\t%.0f\t%.2f\t%.2f%n",scores[i][0],scores[i][1],scores[i][2],result[i][0],result[i][1],result[i][2]);}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int count=sc.nextInt();if(count<=0){System.out.println("Invalid count");return;}int[][] scores=generateScores(count);display(scores,calculateResults(scores));
        }
    }
}
