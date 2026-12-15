class Solution {
    int [][] dirs = {{-1,0},{1,0},{0,-1},{0,1}};
    int row2, col2;
    int N,M;
    public boolean withinFarm (int row, int col) {
        return row >= 0 && col >= 0 && row < N && col < M;
    }
    public void dfs (int[][]land, boolean[][] visited,int row, int col) {
        visited[row][col] = true;
        row2 = Math.max(row2,row);
        col2 = Math.max(col2,col);
        for (int [] d : dirs) {
            int newRow = d[0] + row;
            int newCol = d[1] + col;
            if (withinFarm(newRow,newCol) && land[newRow][newCol] == 1 && !visited[newRow][newCol]) {
                dfs(land,visited,newRow,newCol);
            }
        }
    }
    public int[][] findFarmland(int[][] land) {
        N = land.length;
        M = land[0].length;
        List<int[]> ans = new ArrayList<>();
        boolean[][] visited = new boolean[N][M];
        for (int row1=0; row1<N; row1++) {
            for (int col1=0; col1<M; col1++) {
                if (land[row1][col1] == 1 && !visited[row1][col1]) {
                    row2 = 0; col2 = 0;
                    dfs(land,visited,row1,col1);
                    ans.add(new int[]{row1,col1,row2,col2});
                }
            }
        }
        return ans.stream().toArray(int[][] :: new);
    }
}