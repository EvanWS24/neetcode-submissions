class Solution {
    public int maxProfit(int[] prices) {
        int min_price = prices[0];
        int max_profit = 0;

        for(int i = 0; i < prices.length; i++)
            {
            //finding cheapest buy
            if (prices[i] < min_price) 
            {
                min_price = prices[i];
            }
            //finding max profit
            if (prices[i] - min_price > max_profit)
            {
                max_profit = prices[i] - min_price;
            }
        }
    return max_profit;
    }
}