class Solution {
    public int minDeletion(String s, int k) {
        Map<Character , Integer> map = new HashMap<>();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch , map.getOrDefault(ch , 0) + 1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(char key : map.keySet()){
            pq.offer(map.get(key));
        }
        int ans = 0;
        while(pq.size() > k){
            ans += pq.poll();
        }
        return ans;
    }
}