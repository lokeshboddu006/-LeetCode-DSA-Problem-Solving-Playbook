class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int lf = Math.max(0, i - lights[i]);
                int ri = Math.min(n - 1, i + lights[i]);
                diff[lf] = diff[lf] + 1;
                diff[ri + 1] = diff[ri + 1] - 1;
            }
        }
        boolean[] vis = new boolean[n];
        int cl = 0;
        for (int i = 0; i < n; i++) {
            cl = cl + diff[i];
            if (cl > 0) {
                vis[i] = true;
            }
        }
        int addB = 0;
        int i = 0;
        while (i < n) {
            if (vis[i]) {
                i++;
            } else {
                addB++;
                i = i + 3;
            }
        }

        return addB;
    }
}