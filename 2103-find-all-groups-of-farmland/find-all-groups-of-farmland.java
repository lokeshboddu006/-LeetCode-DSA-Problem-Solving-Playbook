class Solution {
    public int[][] findFarmland(int[][] land) {
        int rows = land.length;
        int cols = land[0].length;
        java.util.List<int[]> groupsList = new java.util.ArrayList<>();

        for (int r = 0; r < rows; ++r) {
            for (int c = 0; c < cols; ++c) {
                if (land[r][c] == 0) continue;
                if (r > 0 && land[r - 1][c] == 1) continue;
                if (c > 0 && land[r][c - 1] == 1) continue;

                int bottom = r;
                while (bottom + 1 < rows && land[bottom + 1][c] == 1) {
                    ++bottom;
                }

                int right = c;
                while (right + 1 < cols && land[r][right + 1] == 1) {
                    ++right;
                }

                groupsList.add(new int[]{r, c, bottom, right});
            }
        }

        return groupsList.toArray(new int[groupsList.size()][]);
    }
}