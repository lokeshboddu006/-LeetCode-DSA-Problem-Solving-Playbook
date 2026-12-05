class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int d = sb.length();
            if (d > 0) {
                int diff = Math.abs(c - sb.charAt(d - 1));
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(d - 1);
                    continue;
                }
            }
            sb.append(c);
        }
        return sb.toString();
    }
}