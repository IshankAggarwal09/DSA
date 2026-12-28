class Solution {
    public int minLights(int[] a) {
        int n = a.length;
        int[] pf = new int[n];
        int[] sf = new int[n];
        int mx = -(int)1e8;
        for (int i=0; i<n; i++) {
            if (a[i] != 0) {
                mx = Math.max(mx, i + a[i]);
            }
            if (i > mx) {
                mx = -(int)1e8;
            }
            pf[i] = mx;
        }
        mx = (int)1e8;
        for (int i=n-1; i>=0; i--) {
            if (a[i] != 0) {
                mx = Math.min(mx, i - a[i]);
            }
            if (i < mx) {
                mx = (int)1e8;
            }
            sf[i] = mx;
        }
        int ans = 0;
        for (int i=0; i<n; i++) {
            if (pf[i] == -(int)1e8 && sf[i] == (int)1e8) {
                if (i + 1 < n && pf[i + 1] == -(int)1e8 && sf[i + 1] == (int)1e8) {
                    ans++;
                    i += 2;
                }
                else {
                    ans++;
                }
            }
        }
        return ans;
    }
}