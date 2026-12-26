package com.capgemini.training.programmingelement.level1;

/**
 * Calculate fixed university fee discount.
 */
public class FeeDiscount {
    public static void main(String[] args) {
        double fee = 125000, discountPercent = 10;
        final int PERCENT_FACTOR = 100;
        double discount = fee * discountPercent / PERCENT_FACTOR;
        double finalFee = fee - discount;
        System.out.printf("The discount amount is INR %.2f and "
                + "final discounted fee is INR %.2f%n", discount, finalFee);
    }
}
