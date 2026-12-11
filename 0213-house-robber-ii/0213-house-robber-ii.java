class Solution {
    public int houseRobberI(int[] nums, int start, int end) {
        int prev = nums[start];
        int prev2 = 0;
        for (int i=start+1; i<=end; i++) {
            int pick = nums[i] + prev2;
            int notPick = prev;
            int curr = Math.max(pick, notPick);
            prev2 = prev;
            prev = curr;
        }
        return prev;
    }
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return nums[0];
        }
        return Math.max(houseRobberI(nums, 1, n-1), houseRobberI(nums, 0, n-2));
    }
}