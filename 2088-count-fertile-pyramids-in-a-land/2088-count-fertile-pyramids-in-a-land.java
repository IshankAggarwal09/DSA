class Solution {
    public int finding(int i, int j, int[][] grid, int[][] dp) {
        if (grid[i][j] == 0) {
            return dp[i][j] = -1;
        }
        if (dp[i][j] != -2) {
            return dp[i][j];
        }
        if (i + 1 >= grid.length || j - 1 < 0 || j + 1 >= grid[0].length) {
            return dp[i][j] = 0;
        }
        int temp = Integer.MAX_VALUE;
        temp = Math.min(temp, finding(i + 1, j, grid, dp));
        temp = Math.min(temp, finding(i + 1, j - 1, grid, dp));
        temp = Math.min(temp, finding(i + 1, j + 1, grid, dp));
        return dp[i][j] = 1 + temp;
    }
    public int findingInv(int i, int j, int[][] grid, int[][] dp) {
        if (grid[i][j] == 0) {
            return dp[i][j] = -1;
        }
        if (dp[i][j] != -2) {
            return dp[i][j];
        }
        if (i - 1 < 0 || j - 1 < 0 || j + 1 >= grid[0].length) {
            return dp[i][j] = 0;
        }
        int temp = Integer.MAX_VALUE;
        temp = Math.min(temp, findingInv(i - 1, j, grid, dp));
        temp = Math.min(temp, findingInv(i - 1, j - 1, grid, dp));
        temp = Math.min(temp, findingInv(i - 1, j + 1, grid, dp));
        return dp[i][j] = 1 + temp;
    }
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;
        int[][] dp1 = new int[m][n];
        for (int i=0; i<m; i++) {
            Arrays.fill(dp1[i], -2);
        }
        for (int i=m-1; i>=0; i--) {
            for (int j=n-1; j>=0; j--) {
                if (grid[i][j] == 1) {
                    ans += finding(i, j, grid, dp1);
                }
            }
        }
        int[][] dp2 = new int[m][n];
        for (int i=0; i<m; i++) {
            Arrays.fill(dp2[i], -2);
        }
        for (int i=0; i<m; i++) {
            for (int j=0; j<n; j++) {
                if (grid[i][j] == 1) {
                    ans += findingInv(i, j, grid, dp2);
                }
            }
        }
        return ans;
    }
}