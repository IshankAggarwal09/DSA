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
        int[][] dp = new int[n+1][5];
        for (int day=n-1; day>=0; day--) {
            for (int transaction=0; transaction<4; transaction++) {
                if (transaction % 2 == 0) {
                    dp[day][transaction] = Math.max(-prices[day] + dp[day+1][transaction+1], dp[day+1][transaction]);
                }
                else {
                    dp[day][transaction] = Math.max(prices[day] + dp[day+1][transaction+1], dp[day+1][transaction]);
                }
            }
        }
        return dp[0][0];
    }
}