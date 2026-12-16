class Solution {
    public int solve(int[][] obstacleGrid, int[][] dp, int idx1, int idx2) {
        if (idx1 < 0 || idx2 < 0) {
            return 0;
        }
        if (obstacleGrid[idx1][idx2] == 1) {
            return 0;
        }
        if (idx1 == 0 && idx2 == 0) {
            return 1;
        }
        if (dp[idx1][idx2] != -1) {
            return dp[idx1][idx2];
        }
        int moveUp = solve(obstacleGrid, dp, idx1-1, idx2);
        int moveDown = solve(obstacleGrid, dp, idx1, idx2-1);
        return dp[idx1][idx2] = moveUp + moveDown;
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        int[][] dp = new int[m][n];
        for (int i=0; i<m; i++) {
            for (int j=0; j<n; j++) {
                dp[i][j] = -1;
            }
        }
        return solve(obstacleGrid, dp, m-1, n-1);
    }
}