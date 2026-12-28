package com.capgemini.training.programmingelement.level1;

/**
 * Calculate profit and profit percentage.
 */
public class ProfitCalculator {
    public static void main(String[] args) {
        double costPrice = 129, sellingPrice = 191;
        final int PERCENT_FACTOR = 100;
        double profit = sellingPrice - costPrice;
        double profitPercent = profit / costPrice * PERCENT_FACTOR;
        System.out.printf("The Cost Price is INR %.2f and Selling Price is INR %.2f%n"
                + "The Profit is INR %.2f and the Profit Percentage is %.2f%%%n",
                costPrice, sellingPrice, profit, profitPercent);
    }
}
