/*
 * Best Time to Buy and Sell Stock
 * Pattern: one scan, multiple trackers
 * Insight: for any sell day, the best buy day is the lowest price seen before it.
 *          Track that min as you go and check the profit at each day.
 * Time: O(n)   Space: O(1)
 */
class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE; // Cheapest buy price so far
        int maxProfit = 0; // 0 if there is not profitable days

        for (int price : prices) {
            minPrice = Math.min(minPrice, price); // Set the minPrice so far
            maxProfit = Math.max(maxProfit, price - minPrice); // Max profit so far
        }

        // return the maximum profit
        return maxProfit;
    }
}
