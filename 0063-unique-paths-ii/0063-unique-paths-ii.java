class Solution {
    public int solve(int[][] obstacleGrid, int[][] dp, int index1, int index2) {
        if (index1 < 0 || index2 < 0) {
            return 0;
        }
        if (obstacleGrid[index1][index2] == 1) {
            return 0;
        }
        if (index1 == 0 && index2 == 0) {
            return 1;
        }
        if (dp[index1][index2] != -1) {
            return dp[index1][index2];
        }
        int moveUp = solve(obstacleGrid, dp, index1-1, index2);
        int moveLeft = solve(obstacleGrid, dp, index1, index2-1);
        return dp[index1][index2] = moveUp + moveLeft;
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