package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Level 3, practice 10: SwitchCalculator.
 */
public class SwitchCalculator {
    public static void main(String[] args) {
        // Read the required input from the console.
        try (Scanner input = new Scanner(System.in)) {
            double first = input.nextDouble(), second = input.nextDouble();
            String op = input.next();
            double result;
            // Select the requested arithmetic operation.
            switch (op) {
                case "+": result = first + second; break;
                case "-": result = first - second; break;
                case "*": result = first * second; break;
                case "/":
                    if (second == 0) { System.out.println("Cannot divide by zero"); return; }
                    result = first / second; break;
                default: System.out.println("Invalid Operator"); return;
            }
            System.out.println("Result = " + result);
        }
    }
}
