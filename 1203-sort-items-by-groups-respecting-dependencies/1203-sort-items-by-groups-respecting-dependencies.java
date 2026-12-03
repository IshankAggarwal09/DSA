class Solution {
    public int[] sortItems(int n, int m, int[] g, List<List<Integer>> bi) {
        int mi = m;
        for (int i=0; i<n; i++) {
            if (g[i]==-1) {
                g[i]=mi++;
            }
        }
        List<Integer>[] icon = new List[n];
        for (int i=0; i<n; i++) {
            icon[i] = new ArrayList<>();
        }
        List<Integer>[] gcon = new List[mi];
        for (int i=0; i<mi; i++) {
            gcon[i] = new ArrayList<>();
        }
        List<Integer>[] gval = new List[mi];
        for (int i=0; i<n; i++) {
            if (gval[g[i]] == null) {
                gval[g[i]] = new ArrayList<>();
            }
            gval[g[i]].add(i);
        }
        int[] iind = new int[n];
        int[] gind = new int[mi];
        for (int i=0; i<n; i++) {
            for (int j : bi.get(i)) {
                if (g[i] == g[j]) {
                    iind[i]++;
                    icon[j].add(i);
                }
                else {
                    gind[g[i]]++;
                    gcon[g[j]].add(g[i]);
                }
            }
        }
        Queue<Integer> qg = new LinkedList<>();
        Queue<Integer> qi = new LinkedList<>();
        int[] a = new int[n]; 
        int ai=0;
        for (int i=0; i<mi; i++) {
            if (gind[i] == 0 && gval[i] != null){
                qg.add(i);
            }
        }
        int cg;
        int ci;
        while (!qg.isEmpty()) {
            cg = qg.poll();
            for (int i : gval[cg]) {
                if (iind[i] == 0) {
                    qi.add(i);
                }
            }
            while (!qi.isEmpty()) {
                ci = qi.poll();
                a[ai++] = ci;
                for (int ni : icon[ci]) {
                    iind[ni]--;
                    if (iind[ni] == 0) {
                        qi.add(ni);
                    }
                }
            }
            for (int ng : gcon[cg]) {
                gind[ng]--;
                if (gind[ng] == 0) {
                    qg.add(ng);
                }
            }
        }
        if (ai != n) {
            return new int[0];
        }
        return a;
    }
}