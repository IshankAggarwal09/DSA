class Solution {
    private static final int OFFSET = 1000;
    private String a, b;
    private int n, m;
    private byte[][][] memo;
    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }
        byte cached = memo[i][j][diff + OFFSET];
        if (cached != 0) {
            return cached == 2;
        }
        boolean ok = false;
        if (i < n && Character.isDigit(a.charAt(i))) {
            int num = 0;
            for (int k = i; k < n && Character.isDigit(a.charAt(k)) && k < i + 3 && !ok; k++) {
                num = num * 10 + (a.charAt(k) - '0');
                ok = dfs(k + 1, j, diff + num);
            }
        } 
        else if (j < m && Character.isDigit(b.charAt(j))) {         
            int num = 0;
            for (int k = j; k < m && Character.isDigit(b.charAt(k)) && k < j + 3 && !ok; k++) {
                num = num * 10 + (b.charAt(k) - '0');
                ok = dfs(i, k + 1, diff - num);
            }
        } 
        else if (diff > 0) {
            if (j < m) {
                ok = dfs(i, j + 1, diff - 1);
            }
        } 
        else if (diff < 0) {
            if (i < n) {
                ok = dfs(i + 1, j, diff + 1);
            }
        } 
        else {
            if (i < n && j < m && a.charAt(i) == b.charAt(j)) {
                ok = dfs(i + 1, j + 1, 0);
            }
        }
        memo[i][j][diff + OFFSET] = (byte) (ok ? 2 : 1);
        return ok;
    }
    public boolean possiblyEquals(String s1, String s2) {
        a = s1; b = s2;
        n = a.length(); m = b.length();
        memo = new byte[n + 1][m + 1][2 * OFFSET + 1];
        return dfs(0, 0, 0);
    }
}