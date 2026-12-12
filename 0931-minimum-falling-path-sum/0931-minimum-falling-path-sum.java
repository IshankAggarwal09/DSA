class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int[][] dp = new int[n][m];
        for (int j=0; j<m; j++) {
            dp[0][j] = matrix[0][j];
        }
        for (int i=1; i<n; i++) {
            for (int j=0; j<m; j++) {
                int moveUp = matrix[i][j] + dp[i-1][j];
                int moveLeftDiagonal = (int) 1e9;
                if (j > 0) {
                   moveLeftDiagonal = matrix[i][j] + dp[i-1][j-1];
                }
                int moveRightDiagonal = (int) 1e9;
                if (j < m-1) {
                    moveRightDiagonal = matrix[i][j] + dp[i-1][j+1];
                }
                dp[i][j] = Math.min(moveUp, Math.min(moveLeftDiagonal, moveRightDiagonal));
            }
        }
        int minSum = Integer.MAX_VALUE;
        for (int j=0; j<m; j++) {
            minSum = Math.min(minSum, dp[n-1][j]);
        }
        return minSum;
    }
}