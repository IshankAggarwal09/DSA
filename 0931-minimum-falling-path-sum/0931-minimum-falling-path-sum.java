class Solution {
    public int solve(int[][] matrix, int[][] dp, int i, int j) {
        if (j < 0 || j >= matrix[0].length) {
            return (int) 1e9;
        }
        if (i == 0) {
            return matrix[i][j];
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        int moveUp = matrix[i][j] + solve(matrix, dp, i-1, j);
        int moveLeftDiagonal = matrix[i][j] + solve(matrix, dp, i-1, j-1);
        int moveRightDiagonal = matrix[i][j] + solve(matrix, dp, i-1, j+1);
        return dp[i][j] = Math.min(moveUp, Math.min(moveLeftDiagonal, moveRightDiagonal));
    }
    public int minFallingPathSum(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] dp = new int[m][n];
        for (int j=0; j<n; j++) {
            dp[0][j] = matrix[0][j];
        }
        for (int i=1; i<m; i++) {
            for (int j=0; j<n; j++) {
                int moveUp = matrix[i][j] + dp[i-1][j];
                int moveLeftDiagonal = (int) 1e9;
                if (j > 0) {
                    moveLeftDiagonal = matrix[i][j] + dp[i-1][j-1];
                }
                int moveRightDiagonal = (int) 1e9;
                if (j < n-1) {
                    moveRightDiagonal = matrix[i][j] + dp[i-1][j+1];
                }
                dp[i][j] = Math.min(moveUp, Math.min(moveLeftDiagonal, moveRightDiagonal));
            }
        }
        int minSum = Integer.MAX_VALUE;
        for (int j=0; j<n; j++) {
            minSum = Math.min(minSum, dp[m-1][j]);
        }
        return minSum;
    }
}