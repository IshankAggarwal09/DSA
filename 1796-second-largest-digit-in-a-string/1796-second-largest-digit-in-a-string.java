class Solution {
    public int secondHighest(String s) {
        List<Integer> digits = new ArrayList<>();
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) digits.add(c - '0');
        }
        digits.sort(Collections.reverseOrder());
        for (int d : digits) {
            if (d < digits.get(0)) return d;
        }
        return -1;
    }
}