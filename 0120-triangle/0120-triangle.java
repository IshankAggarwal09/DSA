class Solution {
    public int solve(List<List<Integer>> triangle, int i, int j, int[][] dp) {
        if (i == triangle.size()) {
            return 0;
        }
        if (dp[i][j] != Integer.MAX_VALUE) {
            return dp[i][j];
        }
        int moveDown = triangle.get(i).get(j) + solve(triangle, i+1, j, dp);
        int moveRightDiagonal = triangle.get(i).get(j) + solve(triangle, i+1, j+1, dp);
        return dp[i][j] = Math.min(moveDown, moveRightDiagonal);
    }
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[][] dp = new int[n][n];
        for (int i=0; i<n; i++) {
            for (int j=0; j<n; j++) {
                dp[i][j] = Integer.MAX_VALUE;
            }
        }
        return solve(triangle, 0, 0, dp);
    }
}