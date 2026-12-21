import java.util.*;

class Solution {
    private String s1, s2;
    private int m, n;
    private Set<String> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.m = s1.length();
        this.n = s2.length();
        this.memo = new HashSet<>();

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == m && j == n) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (memo.contains(key)) {
            return false;
        }

        if (i < m && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < Math.min(i + 3, m); k++) {
                if (!Character.isDigit(s1.charAt(k))) {
                    break;
                }

                num = num * 10 + s1.charAt(k) - '0';

                if (dfs(k + 1, j, diff + num)) {
                    return true;
                }
            }
        }

        if (j < n && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < Math.min(j + 3, n); k++) {
                if (!Character.isDigit(s2.charAt(k))) {
                    break;
                }

                num = num * 10 + s2.charAt(k) - '0';

                if (dfs(i, k + 1, diff - num)) {
                    return true;
                }
            }
        }

        if (diff > 0 && j < n && Character.isLetter(s2.charAt(j))) {
            if (dfs(i, j + 1, diff - 1)) {
                return true;
            }
        }

        if (diff < 0 && i < m && Character.isLetter(s1.charAt(i))) {
            if (dfs(i + 1, j, diff + 1)) {
                return true;
            }
        }

        if (diff == 0 && i < m && j < n) {
            if (Character.isLetter(s1.charAt(i)) &&
                Character.isLetter(s2.charAt(j)) &&
                s1.charAt(i) == s2.charAt(j)) {

                if (dfs(i + 1, j + 1, 0)) {
                    return true;
                }
            }
        }

        memo.add(key);
        return false;
    }
}