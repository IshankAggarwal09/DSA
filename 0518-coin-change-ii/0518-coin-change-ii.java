class Solution {
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int[] prev = new int[amount+1];
        for (int i=0; i<n; i++) {
            int[] curr = new int[amount+1];
            for (int j=0; j<=amount; j++) {
                if (j == 0) {
                    curr[j] = 1;
                }
                else if (i == 0) {
                    curr[j] = (j % coins[0] == 0) ? 1 : 0;
                }
                else {
                    int take = 0;
                    if (coins[i] <= j) {
                        take = curr[j-coins[i]];
                    }
                    int notTake = prev[j];
                    curr[j] = take + notTake;
                }
            }
            prev = curr;
        }
        return prev[amount];
    }
}