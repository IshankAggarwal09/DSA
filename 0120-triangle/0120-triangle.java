class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] ahead = new int[n+1];
        for (int i=n-1; i>=0; i--) {
            int[] curr = new int[n+1];
            for (int j=0; j<=i; j++) {
                int moveDown = triangle.get(i).get(j) + ahead[j];
                int moveRightDiagonal = triangle.get(i).get(j) + ahead[j+1];
                curr[j] = Math.min(moveDown, moveRightDiagonal);
            }
            ahead = curr;
        }
        return ahead[0];
    }
}