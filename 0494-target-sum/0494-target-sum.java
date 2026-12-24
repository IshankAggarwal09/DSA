class Solution {
    public int solve(int[] nums, int target, int index) {
        if (index < 0) {
            return (target == 0) ? 1 : 0;
        }
        int pos = solve(nums, target-nums[index], index-1);
        int neg = solve(nums, target+nums[index], index-1);
        return pos + neg;
    }
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        return solve(nums, target, n-1);
    }
}