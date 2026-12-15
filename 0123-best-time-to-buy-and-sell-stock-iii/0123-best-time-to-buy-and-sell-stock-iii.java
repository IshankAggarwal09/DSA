class Solution {
    public int solve(int[] prices, int[][][] dp, int index, int buy, int cap) {
        if (cap == 0) {
            return 0;
        }
        if (index == prices.length) {
            return 0;
        }
        if (dp[index][buy][cap] != -1) {
            return dp[index][buy][cap];
        }
        if (buy == 1) {
            return dp[index][buy][cap] = Math.max(-prices[index] + solve(prices, dp, index+1, 0, cap), solve(prices, dp, index+1, 1, cap));
        }
        else {
            return dp[index][buy][cap] = Math.max(prices[index] + solve(prices, dp, index+1, 1, cap-1), solve(prices, dp, index+1, 0, cap));
        }
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][][] dp = new int[n][2][3];
        for (int i=0; i<n; i++) {
            for (int j=0; j<2; j++) {
                for (int k=0; k<3; k++) {
                    dp[i][j][k] = -1;
                }
            }
        }
        return solve(prices, dp, 0, 1, 2);
    }
}