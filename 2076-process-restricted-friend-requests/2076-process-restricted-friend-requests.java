class DisjointSet {
    private final int[] root;
    private final int[] rank;
    private final List<Set<Integer>> restrictions;
    DisjointSet(int size, int[][] restrictions) {
        root = new int[size];
        rank = new int[size];
        this.restrictions = new ArrayList<>();
        for (int i=0; i<size; i++) {
            root[i] = i;
            rank[i] = 1;
            this.restrictions.add(new HashSet<>());
        }
        for (int[] restriction: restrictions) {
            this.restrictions.get(restriction[0]).add(restriction[1]);
            this.restrictions.get(restriction[1]).add(restriction[0]);
        }
    }
    public int find(int vertex) {
        if(root[vertex] == vertex) {
            return vertex;
        }
        return root[vertex] = find(root[vertex]);
    }
    public boolean union(int vertex1, int vertex2) {
        int root1 = find(vertex1);
        int root2 = find(vertex2);
        if(root1 == root2) {
            return true;
        }
        if(notRestricted(root1, root2)) {
            if(rank[root1] > rank[root2]) {
                root[root2] = root1;
                restrictions.get(root1).addAll(restrictions.get(root2));
                addRoots(root1);
            } 
            else if(rank[root2] > rank[root1]) {
                root[root1] = root2;
                restrictions.get(root2).addAll(restrictions.get(root1));
                addRoots(root2);
            } 
            else {
                root[root2] = root1;
                rank[root1]++;
                restrictions.get(root1).addAll(restrictions.get(root2));
                addRoots(root1);
            }
            return true;
        }
        return false;
    }
    public void addRoots(int index) {
        Set<Integer> added = new HashSet<>();
        for (int node: restrictions.get(index)) {
            added.add(find(node));
        }
        restrictions.get(index).addAll(added);    
    }
    public boolean notRestricted(int root1, int root2) {
        for (int node: restrictions.get(root1)) {
            if(node == root2) {
                return false;
            }
        }
        for (int node: restrictions.get(root2)) {
            if(node == root1) {
                return false;
            }
        }
        return true;
    }
}
class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DisjointSet set = new DisjointSet(n, restrictions);
        boolean[] queries = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            queries[i] = set.union(requests[i][0], requests[i][1]);
        }
        return queries;
    }
}