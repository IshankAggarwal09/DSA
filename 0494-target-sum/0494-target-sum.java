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
        int[] prev = new int[(total - target) / 2 + 1];
        for (int i=0; i<n; i++) {
            int[] curr = new int[(total - target) / 2 + 1];
            for (int j=0; j<=(total-target)/2; j++) {
                if (i == 0) {
                    if (j == 0 && nums[0] == 0) {
                        curr[j] = 2;
                    }
                    else if (j == 0 || nums[0] == j) {
                        curr[j] = 1;
                    }
                    else {
                        curr[j] = 0;
                    }
                }
                else {
                    int take = 0;
                    if (nums[i] <= j) {
                        take = prev[j-nums[i]];
                    }
                    int notTake = prev[j];
                    curr[j] = take + notTake;
                }
            }
            prev = curr;
        }
        return prev[(total - target) / 2];
    }
}