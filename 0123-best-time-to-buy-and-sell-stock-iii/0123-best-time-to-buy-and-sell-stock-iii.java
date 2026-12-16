class Solution {
    public int solve(int[] prices, int[][] dp, int day, int transaction) {
        if (day == prices.length || transaction == 4) {
            return 0;
        }
        if (dp[day][transaction] != -1) {
            return dp[day][transaction];
        }
        if (transaction % 2 == 0) {
            return dp[day][transaction] = Math.max(-prices[day] + solve(prices, dp, day+1, transaction+1), solve(prices, dp, day+1, transaction));
        }
        else {
            return dp[day][transaction] = Math.max(prices[day] + solve(prices, dp, day+1, transaction+1), solve(prices, dp, day+1, transaction));
        }
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][4];
        for (int i=0; i<n; i++) {
            for (int j=0; j<4; j++) {
                dp[i][j] = -1;
            }
        }
        return solve(prices, dp, 0, 0);
    }
}