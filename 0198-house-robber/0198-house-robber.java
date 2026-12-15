class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int prev = nums[0];
        int prev2 = 0;
        for (int i=1; i<n; i++) {
            int left = nums[i] + prev2;
            int right = prev;
            int curr = Math.max(left, right);
            prev2 = prev;
            prev = curr;
        }
        return prev;
    }
}