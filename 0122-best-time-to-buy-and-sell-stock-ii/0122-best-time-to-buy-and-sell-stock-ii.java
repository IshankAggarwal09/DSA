class Solution {
    public int solve(int[] prices, int[][] dp, int day, int buy) {
        if (day == prices.length) {
            return 0;
        }
        if (dp[day][buy] != -1) {
            return dp[day][buy];
        }
        int profit = 0;
        if (buy == 1) {
            profit = Math.max(-prices[day] + solve(prices, dp, day+1, 0), solve(prices, dp, day+1, 1));
        }
        else {
            profit = Math.max(prices[day] + solve(prices, dp, day+1, 1), solve(prices, dp, day+1, 0));
        }
        return dp[day][buy] = profit;
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        for (int i=0; i<n; i++) {
            for (int j=0; j<2; j++) {
                dp[i][j] = -1;
            }
        }
        return solve(prices, dp, 0, 1);
    }
}