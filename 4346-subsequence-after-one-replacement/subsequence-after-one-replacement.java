class Solution {
public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int[] pre = new int[n + 1];
        int[] suf = new int[n + 1];
        Arrays.fill(pre, m + 1);
        Arrays.fill(suf, -1);

        pre[0] = 0;
        for (int j = 0, k = 0; j < m && k < n; j++)
            if (t.charAt(j) == s.charAt(k)) pre[++k] = j + 1;

        suf[n] = m;
        for (int j = m - 1, k = n; j >= 0 && k > 0; j--)
            if (t.charAt(j) == s.charAt(k - 1)) suf[--k] = j;

        for (int p = 0; p < n; p++)
            if (pre[p] < suf[p + 1]) return true;

        return false;
    }
}