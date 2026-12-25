class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        int total = 0;
        for (int num : nums) {
            total += num;
        }
        if (Math.abs(target) > total || (total - target) % 2 != 0) {
            return 0;
        }
        int[][] dp = new int[n][(total - target) / 2 + 1];
        for (int i=0; i<n; i++) {
            for (int j=0; j<=(total-target)/2; j++) {
                if (i == 0) {
                    if (j == 0 && nums[0] == 0) {
                        dp[i][j] = 2;
                    }
                    else if (j == 0 || nums[0] == j) {
                        dp[i][j] = 1;
                    }
                    else {
                        dp[i][j] = 0;
                    }
                }
                else {
                    int take = 0;
                    if (nums[i] <= j) {
                        take = dp[i-1][j-nums[i]];
                    }
                    int notTake = dp[i-1][j];
                    dp[i][j] = take + notTake;
                }
            }
        }
        return dp[n-1][(total - target) / 2];
    }
}