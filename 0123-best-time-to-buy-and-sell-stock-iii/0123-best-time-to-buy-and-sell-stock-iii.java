class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[] ahead = new int[5];
        for (int day=n-1; day>=0; day--) {
            int[] curr = new int[5];
            for (int transaction=0; transaction<4; transaction++) {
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