class Solution {
    public int solve(List<List<Integer>> triangle, int[][] dp, int i, int j) {
        if (i == triangle.size()-1) {
            return triangle.get(i).get(j);
        }
        if (dp[i][j] != Integer.MAX_VALUE) {
            return dp[i][j];
        }
        int moveDown = triangle.get(i).get(j) + solve(triangle, dp, i+1, j);
        int moveRightDiagonal = triangle.get(i).get(j) + solve(triangle, dp, i+1, j+1);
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
        return solve(triangle, dp, 0, 0);
    }
}