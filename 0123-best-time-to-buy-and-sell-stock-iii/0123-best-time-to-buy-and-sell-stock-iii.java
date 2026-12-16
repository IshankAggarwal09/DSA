class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] ahead = new int[2][3];
        for (int day=n-1; day>=0; day--) {
            int[][] curr = new int[2][3];
            for (int buy=0; buy<2; buy++) {
                for (int cap=1; cap<=2; cap++) {
                    int profit = 0;
                    if (buy == 1) {
                        profit = Math.max(-prices[day] + ahead[0][cap], ahead[1][cap]);
                    }
                    else {
                        profit = Math.max(prices[day] + ahead[1][cap-1], ahead[0][cap]);
                    }
                    curr[buy][cap] = profit;
                }
            }
            ahead = curr;
        }
        return ahead[1][2];
    }
}