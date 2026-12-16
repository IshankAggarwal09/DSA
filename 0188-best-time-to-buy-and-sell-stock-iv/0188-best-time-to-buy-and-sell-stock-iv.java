class Solution {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        int[] ahead = new int[k*2+1];
        for (int day=n-1; day>=0; day--) {
            int[] curr = new int[k*2+1];
            for (int transaction=0; transaction<2*k; transaction++) {
                if (transaction % 2 == 0) {
                    curr[transaction] = Math.max(-prices[day] + ahead[transaction+1], ahead[transaction]);
                }
                else {
                    curr[transaction] = Math.max(prices[day] + ahead[transaction+1], ahead[transaction]);
                }
            }
            ahead = curr;
        }
        return ahead[0];
    }
}