class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[] parent = new int[n];
        for (int i=0; i<n; i++) {
            parent[i] = i;
        }
        for (List<Integer> pair : pairs) {
            union(parent, pair.get(0), pair.get(1));
        }
        HashMap<Integer, PriorityQueue<Character>> map = new HashMap<>();
        for (int i=0; i<n; i++) {
            int group = find(parent, i);
            if (!map.containsKey(group)) map.put(group, new PriorityQueue<>());
            map.get(group).add(s.charAt(i));
        }
        StringBuilder sb = new StringBuilder();
        for (int i=0; i<n; i++) {
            int group = find(parent, i);
            sb.append(map.get(group).poll());
        }
        return sb.toString();
    }
    public void union(int[] nums, int i, int j) {
        int first = find(nums, i);
        int second = find(nums, j);
        if (first < second) {
            nums[second] = first;
        }
        else {
            nums[first] = second;
        }
    }
    public int find(int[] nums, int i) {
        while (nums[i] != i) {
            nums[i] = nums[nums[i]];
            i = nums[i];
        }
        return i;
    } 
}