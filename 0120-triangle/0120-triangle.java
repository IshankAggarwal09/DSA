class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[][] dp = new int[n+1][n+1];
        for (int i=n-1; i>=0; i--) {
            for (int j=0; j<=i; j++) {
                int moveDown = triangle.get(i).get(j) + dp[i+1][j];
                int moveRightDiagonal = triangle.get(i).get(j) + dp[i+1][j+1];
                dp[i][j] = Math.min(moveDown, moveRightDiagonal);
            }
        }
        return dp[0][0];
    }
}