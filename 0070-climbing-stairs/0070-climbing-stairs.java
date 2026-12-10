class Solution {
    public int solve(int n, int[] dp) {
        if (n == 0 || n == 1) {
            return 1;
        }
        if (dp[n] != -1) {
            return dp[n];
        }
        dp[n-1] = solve(n-1, dp);
        dp[n-2] = solve(n-2, dp);
        return dp[n] = dp[n-1] + dp[n-2];
    }
    public int climbStairs(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        return solve(n, dp);
    }
}