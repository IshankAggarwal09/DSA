class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int ans = -1;
        int i = 0;
        int j = n-1;
        while(i <= j){
            char c = s.charAt(i);
            char a = s.charAt(j);
            if(c == a){
                ans = i;
                break;
            }
            i++;
            j--;
        }
        return ans;
    }
}