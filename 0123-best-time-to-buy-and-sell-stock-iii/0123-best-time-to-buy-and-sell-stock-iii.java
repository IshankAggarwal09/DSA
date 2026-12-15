class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] ahead = new int[2][3];
        int[][] curr = new int[2][3];
        for (int i=n-1; i>=0; i--) {
            for (int j=0; j<2; j++) {
                for (int k=1; k<=2; k++) {
                    if (j == 1) {
                        ahead[j][k] = Math.max(-prices[i] + ahead[0][k], ahead[1][k]);
                    }
                    else {
                        ahead[j][k] = Math.max(prices[i] + ahead[1][k-1], ahead[0][k]);
                    }
                }
                curr = ahead;
            }
        }
        return ahead[1][2];
    }
}