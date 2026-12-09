class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canMap = new boolean[128][128];
        for (int c = 0; c < 128; ++c) {
            canMap[c][c] = true;
        }
        for (char[] m : mappings) {
            canMap[m[0]][m[1]] = true;
        }
        int n = s.length(), m = sub.length();
        for (int i = 0; i <= n - m; ++i) {
            int j = 0;
            while (j < m && canMap[sub.charAt(j)][s.charAt(i + j)]) {
                ++j;
            }
            if (j == m) return true;
        }
        return false;
    }
}