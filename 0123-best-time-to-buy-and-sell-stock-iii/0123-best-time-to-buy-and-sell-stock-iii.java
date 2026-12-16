class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][][] dp = new int[n+1][2][3];
        for (int day=n-1; day>=0; day--) {
            for (int buy=0; buy<2; buy++) {
                for (int cap=1; cap<=2; cap++) {
                    int profit = 0;
                    if (buy == 1) {
                        profit = Math.max(-prices[day] + dp[day+1][0][cap], dp[day+1][1][cap]);
                    }
                    else {
                        profit = Math.max(prices[day] + dp[day+1][1][cap-1], dp[day+1][0][cap]);
                    }
                    dp[day][buy][cap] = profit;
                }
            }
        }
        return dp[0][1][2];
    }
}