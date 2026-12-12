class Solution {
    public long maxProduct(int[] nums) {
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;
        long min1 = Long.MAX_VALUE;
        long min2 = Long.MAX_VALUE;
        for (int num : nums) {
            if (num > max1) {
                max2 = max1;
                max1 = num;
            } 
            else if (num > max2) {
                max2 = num;
            }
            if (num < min1) {
                min2 = min1;
                min1 = num;
            } 
            else if (num < min2) {
                min2 = num;
            }
        }
        long limit = 100000L;
        long option1 = max1 * max2 * limit;
        long option2 = min1 * min2 * limit;
        long option3 = min1 * max1 * (-limit);
        return Math.max(option1, Math.max(option2, option3));
    }
}