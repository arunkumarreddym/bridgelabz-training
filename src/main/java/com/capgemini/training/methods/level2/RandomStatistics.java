package com.capgemini.training.methods.level2;

import java.util.Scanner;

// Java Methods Level 2: RandomStatistics
public class RandomStatistics {
    public int[] generate4DigitRandomArray(int size){int[] numbers=new int[size];for(int i=0;i<size;i++)numbers[i]=1000+(int)(Math.random()*9000);return numbers;}
    public double[] findAverageMinMax(int[] numbers){int min=numbers[0],max=numbers[0];double sum=0;for(int number:numbers){min=Math.min(min,number);max=Math.max(max,number);sum+=number;}return new double[]{sum/numbers.length,min,max};}

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        RandomStatistics statistics=new RandomStatistics();int[] numbers=statistics.generate4DigitRandomArray(5);double[] result=statistics.findAverageMinMax(numbers);
        System.out.println(java.util.Arrays.toString(numbers));System.out.println("Average: "+result[0]+" Min: "+result[1]+" Max: "+result[2]);
        }
    }
}
