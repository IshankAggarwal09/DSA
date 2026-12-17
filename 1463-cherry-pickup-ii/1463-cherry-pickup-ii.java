class Solution {
    public int cherryPickup(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] ahead = new int[n][n];
        for (int j1=0; j1<n; j1++) {
            for (int j2=0; j2<n; j2++) {
                if (j1 == j2) {
                    ahead[j1][j2] = grid[m-1][j1];
                }
                else {
                    ahead[j1][j2] = grid[m-1][j1] + grid[m-1][j2];
                }
            }
        }
        for (int i=m-2; i>=0; i--) {
            int[][] curr = new int[n][n];
            for (int j1=0; j1<n; j1++) {
                for (int j2=0; j2<n; j2++) {
                    int maximum = 0;
                    for (int d1=-1; d1<=1; d1++) {
                        for (int d2=-1; d2<=1; d2++) {
                            int value = 0;
                            if (j1 == j2) {
                                value = grid[i][j1];
                            }
                            else {
                                value = grid[i][j1] + grid[i][j2];
                            }
                            if (j1+d1 >= 0 && j1+d1 < n && j2+d2 >=0 && j2+d2 < n) {
                                value += ahead[j1+d1][j2+d2];
                            }
                            else {
                                value += (int) -1e8;
                            }
                            maximum = Math.max(maximum, value);
                        }
                    }
                    curr[j1][j2] = maximum;
                }
            }
            ahead = curr;
        }
        return ahead[0][n-1];
    }
}