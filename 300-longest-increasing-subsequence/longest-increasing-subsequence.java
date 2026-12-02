class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] temp = new int[nums.length];
        int length = 0;
        for (int i = 0; i < nums.length; i++) {
            int current = nums[i];
            int left = 0;
            int right = length - 1;
            while (left <= right) {
                int mid = (left + right) / 2;
                if (temp[mid] < current) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            temp[left] = current;
            if (left == length) {
                length++;
            }
        }
        return length;
    }
}
