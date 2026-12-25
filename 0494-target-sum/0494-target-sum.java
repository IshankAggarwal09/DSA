class Solution {
    public int solve(int[] nums, int sum, int index, int[][] dp) {
        if (index == 0) {
            if (sum == 0 && nums[0] == 0) {
                return 2;
            }
            if (sum == 0 || nums[0] == sum) {
                return 1;
            }
            return 0;
        }
        if (dp[index][sum] != -1) {
            return dp[index][sum];
        }
        int take = 0;
        if (nums[index] <= sum) {
            take = solve(nums, sum-nums[index], index-1, dp);
        }
        int notTake = solve(nums, sum, index-1, dp);
        return dp[index][sum] = take + notTake;
    }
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
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return solve(nums, (total - target) / 2, n-1, dp);
    }
}