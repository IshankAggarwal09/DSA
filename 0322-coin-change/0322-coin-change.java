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
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        } 
        int ans = solve(coins, amount, n-1, dp);
        return ans >= (int) 1e9 ? -1 : ans;
    }
}