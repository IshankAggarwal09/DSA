class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if(Character.isDigit(s.charAt(i))){
                int digit = s.charAt(i) -'0';
                char shifted  = (char)(s.charAt(i - 1) + digit);
                sb.append(shifted);
            }
            else{
                char ch = s.charAt(i);
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}