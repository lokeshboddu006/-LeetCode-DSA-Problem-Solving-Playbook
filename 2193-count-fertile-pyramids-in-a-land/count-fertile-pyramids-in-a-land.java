class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        return count(grid, m - 1, -1) + count(grid, 0, 1);
    }
    private int count(int[][] grid, int start, int step) {
        int m = grid.length, n = grid[0].length;
        int[] dp = new int[n];
        int total = 0;
        for (int i = start; i >= 0 && i < m; i += step) {
            int prev = 0;
            for (int j = 0; j < n; j++) {
                int cur = dp[j];
                if (grid[i][j] == 0) {
                    dp[j] = 0;
                } else {
                    if (j > 0 && j < n - 1) {
                        dp[j] = Math.min(Math.min(prev, cur), dp[j + 1]) + 1;
                    } else {
                        dp[j] = 1;
                    }
                    total += dp[j] - 1;
                }
                prev = cur;
            }
        }
        return total;
    }
}