class Solution {
    public boolean solve(int[] nums, int index, int sum, Boolean[][] dp) {
        if (sum == 0) {
            return true;
        }
        if (index == nums.length) {
            return false;
        }
        if (dp[index][sum] != null) {
            return dp[index][sum];
        }
        boolean pick = false;
        if (nums[index] <= sum) {
            pick = solve(nums, index+1, sum-nums[index], dp);
        }
        boolean notPick = solve(nums, index+1, sum, dp);
        return dp[index][sum] = pick || notPick;
    }
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        if (sum % 2 != 0) {
            return false;
        }
        Boolean[][] dp = new Boolean[n][sum/2+1];
        return solve(nums, 0, sum/2, dp);
    }
}