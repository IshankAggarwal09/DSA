class Solution {
    public int solve(int[] dp, int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        if (dp[n] != -1) {
            return dp[n];
        }
        int left = solve(dp, n-1);
        int right = solve(dp, n-2);
        return dp[n] = left + right;
    }
    public int climbStairs(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        return solve(dp, n);
    }
}