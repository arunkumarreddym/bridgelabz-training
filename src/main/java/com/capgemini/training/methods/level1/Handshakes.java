package com.capgemini.training.methods.level1;

import java.util.Scanner;

// Java Methods Level 1: Handshakes
public class Handshakes {
    static long calculateHandshakes(int numberOfStudents){return (long)numberOfStudents*(numberOfStudents-1)/2;
        }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        int numberOfStudents=sc.nextInt();
         if(numberOfStudents<0){System.out.println("Invalid student count");
        return;
        } long handshakes=calculateHandshakes(numberOfStudents);
        System.out.println("Possible handshakes: "+handshakes);
        
        }
    }
}
