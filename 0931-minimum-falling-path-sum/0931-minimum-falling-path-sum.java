class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[] ahead = new int[n];
        for (int j=0; j<n; j++) {
            ahead[j] = matrix[0][j];
        }
        for (int i=1; i<m; i++) {
            int[] curr = new int[n];
            for (int j=0; j<n; j++) {
                int moveUp = matrix[i][j] + ahead[j];
                int moveLeftDiagonal = (int) 1e9;
                if (j > 0) {
                    moveLeftDiagonal = matrix[i][j] + ahead[j-1];
                }
                int moveRightDiagonal = (int) 1e9;
                if (j < n-1) {
                   moveRightDiagonal = matrix[i][j] + ahead[j+1];
                }
                curr[j] = Math.min(moveUp, Math.min(moveLeftDiagonal, moveRightDiagonal));
            }
            ahead = curr;
        }
        int minSum = Integer.MAX_VALUE;
        for (int j=0; j<n; j++) {
            minSum = Math.min(minSum, ahead[j]);
        }
        return minSum;
    }
}