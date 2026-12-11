class Solution {
    public int solve(int[] nums, int[] dp, int index) {
        if (index == 0) {
            return nums[index];
        }
        if (index < 0) {
            return 0;
        }
        if (dp[index] != -1) {
            return dp[index];
        }
        int pick = nums[index] + solve(nums, dp, index-2);
        int notPick = solve(nums, dp, index-1);
        return dp[index] = Math.max(pick, notPick);
    }
    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        dp[0] = nums[0];
        for (int i=1; i<n; i++) {
            int pick = nums[i];
            if (i > 1) {
                pick += dp[i-2];
            }
            int notPick = dp[i-1];
            dp[i] = Math.max(pick, notPick);
        }
        return dp[n-1];
    }
}