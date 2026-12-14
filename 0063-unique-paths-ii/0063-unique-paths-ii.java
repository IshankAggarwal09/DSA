class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        int[][] dp = new int[m][n];
        for (int i=0; i<m; i++) {
            for (int j=0; j<n; j++) {
                int moveUp = 0;
                int moveLeft = 0;
                if (obstacleGrid[i][j] == 1) {
                    dp[i][j] = 0;
                }
                else if (i == 0 && j == 0) {
                    dp[0][0] = 1;
                }
                else {
                    if (i > 0) {
                        moveUp = dp[i-1][j];
                    }
                    if (j > 0) {
                        moveLeft = dp[i][j-1];
                    }
                    dp[i][j] = moveUp + moveLeft;
                }
            }
        }
        return dp[m-1][n-1];
    }
}