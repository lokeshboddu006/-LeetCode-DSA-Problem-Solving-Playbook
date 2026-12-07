class Solution {
    public String addStrings(String num1, String num2) {
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int ca = 0;
        StringBuilder sb = new StringBuilder();
        while (i >= 0 || j >= 0 || ca > 0) {
            int res = ca;
            if (i >= 0) {
                res += num1.charAt(i) - '0';
                i--;
            }
            if (j >= 0) {
                res += num2.charAt(j) - '0';
                j--;
            }
            sb.append(res % 10);
            ca = res / 10;
        }
        return sb.reverse().toString();
    }
}