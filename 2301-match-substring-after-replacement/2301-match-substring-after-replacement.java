class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        Map<Character, Set<Character>> map = new HashMap<>();
        for (char[] ch : mappings) {
            Set<Character> set = map.getOrDefault(ch[0], new HashSet<>());
            set.add(ch[1]);
            map.put(ch[0], set);
        }
        for (int t=0; t<=n-m; t++) {
            for (int i=0; i<m; i++) {
                char src = sub.charAt(i);
                char dst = s.charAt(t + i);
                if (src == dst || (map.containsKey(src) && map.get(src).contains(dst))) {
                    if (i == m - 1) {
                        return true;
                    }
                } 
                else {
                    break;
                }
            }
        }
        return false;
    }
}