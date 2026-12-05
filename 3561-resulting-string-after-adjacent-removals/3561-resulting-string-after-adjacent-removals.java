class Solution {
    public boolean areConsecutive(char c1, char c2) {
        if (!Character.isLetter(c1) || !Character.isLetter(c2)) {
            return false;
        }
        int a = Character.toLowerCase(c1) - 'a';
        int b = Character.toLowerCase(c2) - 'a';
        int diff = (b - a + 26) % 26;
        return diff == 1 || diff == 25;
    }
    public String resultingString(String input) {
        Stack<Character> st = new Stack<>();
        int len = input.length();
        for (int i=0; i<len; i++) {
            if (!st.isEmpty()) {
                Character top = st.peek();
                Character current = input.charAt(i);
                if (areConsecutive(top, current)) {
                    st.pop();
                } 
                else {
                    st.push(input.charAt(i));
                }
            } 
            else {
                st.push(input.charAt(i));
            }
        }
        if (st.isEmpty()) {
            return "";
        }
        StringBuilder result = new StringBuilder();
        while (!st.isEmpty()) {
            result.append(st.pop());

        }
        String resultant = result.reverse().toString();
        return resultant;
    }
}