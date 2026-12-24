class Solution {
    public int solve(int[] coins, int amount, int index, int[][] dp) {
        if (amount == 0) {
            return 0;
        }
        if (index == 0) {
            return (amount % coins[index] == 0) ? amount / coins[index] : (int) 1e9;
        }
        if (dp[index][amount] != -1) {
            return dp[index][amount];
        }
        int take = (int) 1e9;
        if (coins[index] <= amount) {
            take = 1+ solve(coins, amount-coins[index], index, dp);
        }
        int notTake = solve(coins, amount, index-1, dp);
        return dp[index][amount] = Math.min(take, notTake);
    }
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for (int j=0; j<amount+1; j++) {
            dp[0][j] = (j % coins[0] == 0) ? j / coins[0] : (int) 1e9;
        }
        for (int i=1; i<n; i++) {
            for (int j=1; j<=amount; j++) {
                int take = (int) 1e9;
                if (coins[i] <= j) {
                    take = 1 + dp[i][j-coins[i]];
                }
                int notTake = dp[i-1][j];
                dp[i][j] = Math.min(take, notTake);
            }
        }
        int ans = dp[n-1][amount];
        return ans >= (int) 1e9 ? -1 : ans;
    }
}