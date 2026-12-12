class Solution {
    public long maxProduct(int[] nums) {
        long a= 0, b = 0;  
        for (int x : nums) {
            x = Math.abs(x);
            if (x > a) {
                b = a;
                a= x;
            } else if (x > b) {
                b = x;
            }
        }
        return a* b * 100_000;
    }
}