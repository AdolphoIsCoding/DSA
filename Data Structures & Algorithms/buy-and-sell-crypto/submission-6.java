class Solution {
    public int maxProfit(int[] prices) {
        // variables to keep count of the min and max values
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        // Iterate through the price array
        for (int i = 0; i < prices.length; i++) {

            // Set the minPrice if the current price of the day is the lowest price
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }

            // Set the maxProfit to the difference of current price with the min price
            if (prices[i] - minPrice > maxProfit) {
                maxProfit = prices[i] - minPrice;
            }
        }

        // return the maximum profit
        return maxProfit;
    }
}
