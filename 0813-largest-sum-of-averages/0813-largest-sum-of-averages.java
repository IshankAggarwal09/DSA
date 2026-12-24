class Solution {
    public double solve(int[] nums, int k, int index, double[][] dp) {
        int n = nums.length;
        if (k == 1) {
            double sum = 0;
            for (int i=index; i<n; i++) {
                sum += nums[i];
            }
            return sum / (n - index);
        }
        if (dp[index][k] != -1) {
            return dp[index][k];
        }
        double sum = 0;
        double maximum = 0;
        for (int i=index; i<=n-k; i++) {
            sum += nums[i];
            double average = sum / (i - index + 1);
            double remaining = solve(nums, k-1, i+1, dp);
            maximum = Math.max(maximum, average + remaining);
        }
        return dp[index][k] = maximum;
    }
    public double largestSumOfAverages(int[] nums, int k) {
        int n = nums.length;
        double[][] dp = new double[n][k+1];
        for (int i=0; i<n; i++) {
            for (int j=0; j<=k; j++) {
                dp[i][j] = -1;
            }
        }
        return solve(nums, k, 0, dp);
    }
}