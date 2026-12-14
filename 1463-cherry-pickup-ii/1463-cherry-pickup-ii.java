class Solution {
    public int solve(int[][] grid, int[][][] dp, int i, int j1, int j2) {
        if (j1 < 0 || j1 >= grid[0].length || j2 < 0 || j2 >= grid[0].length) {
            return (int) -1e9;
        }
        if (i == grid.length - 1) {
            if (j1 == j2) {
                return grid[i][j1];
            }
            else {
                return grid[i][j1] + grid[i][j2];
            }
        }
        if (dp[i][j1][j2] != -1) {
            return dp[i][j1][j2];
        }
        int maximum = 0;
        for (int d1=-1; d1<=1; d1++) {
            for (int d2=-1; d2<=1; d2++) {
                if (j1 == j2) {
                    maximum = Math.max(maximum, grid[i][j1] + solve(grid, dp, i+1, j1+d1, j2+d2));
                }
                else {
                    maximum = Math.max(maximum, grid[i][j1] + grid[i][j2] + solve(grid, dp, i+1, j1+d1, j2+d2));
                }
            }
        }
        return dp[i][j1][j2] = maximum;
    }
    public int cherryPickup(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][][] dp = new int[m][n][n];
        for (int i=0; i<m; i++) {
            for (int j=0; j<n; j++) {
                for (int k=0; k<n; k++) {
                    dp[i][j][k] = -1;
                }
            }
        }
        return solve(grid, dp, 0, 0, n-1);
    }
}