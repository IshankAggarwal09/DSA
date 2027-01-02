class Solution {
    public int secondHighest(String s) {
        int[] freq = new int[10];
        for (int i=0; i<s.length(); i++) {
            if (s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                freq[s.charAt(i) - '0']++;
            }
        }
        boolean firstPass = false;
        for (int i=9; i>=0; i--) {
            if (freq[i] != 0) {
                if (!firstPass) {
                    firstPass = true;
                }
                else {
                    return i;
                }
            }
        }
        return -1;
    }
}