class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n+1][2];
        dp[n][0] = 0;
        dp[n][1] = 0;
        for (int day=n-1; day>=0; day--) {
            for (int buy=0; buy<2; buy++) {
                int profit = 0;
                if (buy == 1) {
                    profit = Math.max(-prices[day] + dp[day+1][0], dp[day+1][1]);
                }
                else {
                    profit = Math.max(prices[day] + dp[day+1][1], dp[day+1][0]);
                }
                dp[day][buy] = profit;
            }
        }
        return dp[0][1];
    }
}