class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        long[] sumc = new long[cost.length + 1];
        long[] sumn = new long[nums.length + 1];
        for(int i=1; i<sumc.length; i++) {
            sumc[i] = sumc[i - 1] + cost[i - 1];
            sumn[i] = sumn[i - 1] + nums[i - 1];
        }
        long tc = sumc[sumc.length - 1];
        long[] dp = new long[sumc.length];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;
        for(int i=0; i<nums.length; i++) {
            for(int j=0; j<=i; j++) {
                dp[i + 1] = Math.min(dp[i + 1], dp[j] + (sumn[i + 1] - sumn[j] + k) * (tc - sumc[j]));
            }
        }
        return dp[dp.length - 1];
    }
}