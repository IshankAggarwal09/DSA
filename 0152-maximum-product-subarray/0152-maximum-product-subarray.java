class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int maxProd = nums[0];
        int minProd = nums[0];
        int maxProduct = nums[0];
        for (int i=1; i<n; i++) {
            int num = nums[i];
            int temp = maxProd;
            maxProd = Math.max(num, Math.max(maxProd * num, minProd * num));
            minProd = Math.min(num, Math.min(temp * num, minProd * num));
            maxProduct = Math.max(maxProduct, maxProd);
        }
        return maxProduct;
    }
}