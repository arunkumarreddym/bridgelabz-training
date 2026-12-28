package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Calculate fee discount using input.
 */
public class StudentFeeDiscount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter fee and discount percentage: ");
        double fee = input.nextDouble();
        double discountPercent = input.nextDouble();
        final int PERCENT_FACTOR = 100;
        double discount = fee * discountPercent / PERCENT_FACTOR;
        double finalFee = fee - discount;
        System.out.printf("The discount amount is INR %.2f and "
                + "final discounted fee is INR %.2f%n", discount, finalFee);
        input.close();
    }
}
