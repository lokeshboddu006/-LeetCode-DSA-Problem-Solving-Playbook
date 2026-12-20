class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum = 0;
        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){
                int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
                for(int k = i; k <= j; k++) {
                    max = Math.max(max, nums[k]);
                    min = Math.min(min, nums[k]);
                }
                sum += (max - min);
            }
        }
        return sum;
    }
}