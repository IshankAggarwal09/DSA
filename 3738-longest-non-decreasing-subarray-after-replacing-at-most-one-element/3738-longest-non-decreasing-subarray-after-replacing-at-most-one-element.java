class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int currLen = 1;
        int prevLen = 0;
        int ans = 1;
        for (int i=1; i<n; i++) {
            if (nums[i] >= nums[i - 1]) {
                currLen++;
                ans = Math.max(ans, currLen + prevLen);
            } 
            else {
                ans = Math.max(ans, currLen + 1);
                if (i + 1 < n && nums[i + 1] >= nums[i - 1]) {
                    prevLen = currLen;
                    currLen = 1;
                } 
                else if (i - 2 >= 0 && nums[i] >= nums[i - 2]) {
                    prevLen = currLen;
                    currLen = 1;
                } 
                else {
                    prevLen = 1;
                    currLen = 1;
                }
            }
        }
        return ans;
    }
}