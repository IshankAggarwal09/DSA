class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] ahead = new int[n];
        int[] curr = new int[n];
        for (int j=0; j<n; j++) {
            ahead[j] = triangle.get(n-1).get(j);
        }
        for (int i=n-2; i>=0; i--) {
            for (int j=0; j<=i; j++) {
                int moveDown = triangle.get(i).get(j) + ahead[j];
                int moveRightDiagonal = triangle.get(i).get(j) + ahead[j+1];
                curr[j] = Math.min(moveDown, moveRightDiagonal);;
            }
            ahead = curr;
        }
        return ahead[0];
    }
}