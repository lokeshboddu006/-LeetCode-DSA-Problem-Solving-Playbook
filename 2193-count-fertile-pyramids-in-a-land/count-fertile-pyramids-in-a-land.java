class Solution {
public int countPyramids(int[][] grid) {
        int[][] flipped = grid.clone();
        Collections.reverse(Arrays.asList(flipped));
        return count(grid) + count(flipped);
    }
    private int count(int[][] G) {
        int n = G[0].length, ans = 0;
        int[] prv = new int[n], cur = new int[n];
        for (int[] row : G) {
            cur[0] = row[0];
            cur[n - 1] = row[n - 1];
            for (int c = 1; c < n - 1; c++) {
                int above = Math.min(prv[c], Math.min(prv[c - 1], prv[c + 1]));
                cur[c] = row[c] * (above + 1);
                ans += row[c] * above;
            }
            int[] tmp = prv;
            prv = cur;
            cur = tmp;
        }
        return ans;
    }
}