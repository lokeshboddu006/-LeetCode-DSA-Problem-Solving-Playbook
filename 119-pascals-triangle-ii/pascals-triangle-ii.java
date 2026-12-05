public class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> res = new ArrayList<>();
        res.add(1);
        long prev = 1;
        for (int k = 1; k <= rowIndex; k++) {
            long nl = prev * (rowIndex - k + 1) / k;
            res.add((int) nl);
            prev = nl;
        }
        return res;
    }
}