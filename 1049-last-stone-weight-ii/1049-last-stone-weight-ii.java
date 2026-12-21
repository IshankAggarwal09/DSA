class Solution {
    public int lastStoneWeightII(int[] stones) {
        int n = stones.length;
        int total = 0;
        for (int stone : stones) {
            total += stone;
        }
        boolean[] ahead = new boolean[total + 1];
        ahead[0] = true;
        for (int i=n-1; i>=0; i--) {
            boolean[] curr = new boolean[total + 1];
            for (int j=0; j<=total; j++) {
                boolean pick = false;
                if (stones[i] <= j) {
                    pick = ahead[j-stones[i]];
                }
                boolean notPick = ahead[j];
                curr[j] = pick || notPick;
            }
            ahead = curr;
        }
        int minimum = (int) 1e9;
        for (int s1=0; s1<=total/2; s1++) {
            if (ahead[s1] == true) {
                minimum = Math.min(minimum, Math.abs((total-s1) - s1));
            }
        }
        return minimum;
    }
}