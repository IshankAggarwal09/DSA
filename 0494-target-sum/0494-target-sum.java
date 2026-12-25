class Solution {
    public int solve(int[] nums, int sum, int index) {
        if (index == 0) {
            if (sum == 0 && nums[0] == 0) {
                return 2;
            }
            if (sum == 0 || nums[0] == sum) {
                return 1;
            }
            return 0;
        }
        int take = 0;
        if (nums[index] <= sum) {
            take = solve(nums, sum-nums[index], index-1);
        }
        int notTake = solve(nums, sum, index-1);
        return take + notTake;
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
        return solve(nums, (total - target) / 2, n-1);
    }
}