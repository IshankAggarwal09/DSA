class Solution {
    public int lastStoneWeightII(int[] stones) {
        int n = stones.length;
        int total = 0;
        for (int stone : stones) {
            total += stone;
        }
        boolean[][] dp = new boolean[n+1][total + 1];
        for (int i=0; i<=n; i++) {
            dp[i][0] = true;
        }
        for (int i=n-1; i>=0; i--) {
            for (int j=0; j<=total; j++) {
                boolean pick = false;
                if (stones[i] <= j) {
                    pick = dp[i+1][j-stones[i]];
                }
                boolean notPick = dp[i+1][j];
                dp[i][j] = pick || notPick;
            }
        }
        int minimum = (int) 1e9;
        for (int s1=0; s1<=total/2; s1++) {
            if (dp[0][s1] == true) {
                minimum = Math.min(minimum, Math.abs((total-s1) - s1));
            }
        }
        return minimum;
    }
}