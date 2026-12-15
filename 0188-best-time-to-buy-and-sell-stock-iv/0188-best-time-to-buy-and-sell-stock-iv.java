class Solution {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        int[] ahead = new int[k*2+1];
        int[] curr = new int[k*2+1];
        for (int i=n-1; i>=0; i--) {
            for (int j=0; j<k*2; j++) {
                if (j % 2 == 0) {
                    curr[j] = Math.max(-prices[i] + ahead[j+1], ahead[j]);
                }
                else {
                    curr[j] = Math.max(prices[i] + ahead[j+1], ahead[j]);
                }
            }
            ahead = curr;
        }
        return ahead[0];
    }
}