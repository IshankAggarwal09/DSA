class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            if (sb.append(w).length() >= s.length()) {
                break;
            }
        }
        return s.contentEquals(sb);
    }
}