class Solution {
    public int solve(int[] prices, int[][] dp, int index, int transaction) {
        if (index == prices.length || transaction == 4) {
            return 0;
        }
        if (dp[index][transaction] != -1) {
            return dp[index][transaction];
        }
        if (transaction % 2 == 0) {
            return dp[index][transaction] = Math.max(-prices[index] + solve(prices, dp, index+1, transaction+1), solve(prices, dp, index+1, transaction));
        }
        else {
            return dp[index][transaction] = Math.max(prices[index] + solve(prices, dp, index+1, transaction+1), solve(prices, dp, index+1, transaction));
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