class Solution {
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        if (sum % 2 != 0) {
            return false;
        }
        boolean[] ahead = new boolean[sum/2+1];
        for (int i=0; i<=n; i++) {
            ahead[0] = true;
        }
        for (int i=n-1; i>=0; i--) {
            boolean[] curr = new boolean[sum/2+1];
            for (int j=1; j<=sum/2; j++) {
                boolean pick = false;
                if (nums[i] <= j) {
                    pick = ahead[j-nums[i]];
                }
                boolean notPick = ahead[j];
                curr[j] = pick || notPick;
            }
            ahead = curr;
        }
        return ahead[sum/2];
    }
}