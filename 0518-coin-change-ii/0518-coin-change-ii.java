class Solution {
    public int solve(int[] coins, int amount, int index, int[][] dp) {
        if (index < 0) {
            return (amount == 0) ? 1 : 0;
        }
        if (dp[index][amount] != -1) {
            return dp[index][amount];
        }
        int take = 0;
        if (coins[index] <= amount) {
            take = solve(coins, amount-coins[index], index, dp);
        }
        int notTake = solve(coins, amount, index-1, dp);
        return dp[index][amount] = take + notTake;
    }
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return solve(coins, amount, n-1, dp);
    }
}