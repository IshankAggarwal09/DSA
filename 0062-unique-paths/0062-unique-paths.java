class Solution {
    public int solve(int[][] dp, int m, int n) {
        if (m == 0 || n == 0) {
            return 1;
        }
        if (dp[m][n] != -1) {
            return dp[m][n];
        }
        int moveUp = solve(dp, m-1, n);
        int moveLeft = solve(dp, m, n-1);
        return dp[m][n] = moveUp + moveLeft;
    }
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for (int i=0; i<m; i++) {
            for (int j=0; j<n; j++) {
                dp[i][j] = -1;
            }
        }
        return solve(dp, m-1, n-1);
    }
}