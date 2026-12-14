package com.nav.algorithms.arrays;

/**
 * Solves the Best Time to Buy and Sell Stock problem using a single-pass greedy scan.
 * <p>
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class BestTimeToBuyAndSellStock {

    /**
     * Computes the maximum profit achievable from one buy and one subsequent sell.
     *
     * @param prices daily stock prices
     * @return maximum non-negative profit
     */
    public static int maxProfit(int[] prices) {
        if (prices == null || prices.length == 0) {
            return 0;
        }
        int minPrice = prices[0];
        int maxProfit = 0;
        for (int price : prices) {
            minPrice = Math.min(minPrice, price);
            maxProfit = Math.max(maxProfit, price - minPrice);
        }
        return maxProfit;
    }

    /**
     * Demonstrates maximum stock profit computation.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println("Max profit: " + maxProfit(prices));
    }
}
