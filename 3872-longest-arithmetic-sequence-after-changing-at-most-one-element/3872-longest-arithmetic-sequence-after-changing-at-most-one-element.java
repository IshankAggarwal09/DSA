class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] L = new int[n];
        int[] R = new int[n];
        L[0] = 1;
        for (int i=1; i<n; i++) {
            if (i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                L[i] = L[i - 1] + 1;
            } 
            else {
                L[i] = 2;
            }
        }
        R[n - 1] = 1;
        for (int i=n-2; i>=0; i--) {
            if (i + 2 < n && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            } 
            else {
                R[i] = 2;
            }
        }
        int ans = 1;
        for (int i=0; i<n; i++) {
            ans = Math.max(ans, L[i]);
            if (i > 0) {
                ans = Math.max(ans, L[i - 1] + 1);
            }
            if (i < n - 1) {
                ans = Math.max(ans, R[i + 1] + 1);
            }
            if (i > 0 && i < n - 1) {
                int gap = nums[i + 1] - nums[i - 1];
                if (gap % 2 == 0) {
                    int d = gap / 2;
                    int left = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? L[i - 1] : 1;
                    int right = (i + 2 < n && nums[i + 2] - nums[i + 1] == d) ? R[i + 1] : 1;
                    ans = Math.max(ans, left + 1 + right);
                }
            }
        }
        return Math.min(ans, n);
    }
}