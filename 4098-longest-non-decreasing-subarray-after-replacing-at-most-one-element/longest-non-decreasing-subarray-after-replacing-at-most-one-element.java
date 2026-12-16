class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        if (n == 1){ 
            return 1;
        }

        int[] arr = new int[n];
        int[] arr2 = new int[n];
        arr[0] = 1;
        arr2[n - 1] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                arr[i] = arr[i - 1] + 1;
            } else {
                arr[i] = 1;
            }
        }
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                arr2[i] = arr2[i + 1] + 1;
            } else {
                arr2[i] = 1;
            }
        }
        int max = Math.max(arr[n - 2] + 1, arr2[1] + 1);
        for (int i = 1; i < n - 1; i++) {
            max = Math.max(arr[i] + 1,
                    Math.max(max, arr2[i] + 1));
            if (nums[i - 1] <= nums[i + 1]) {
                max = Math.max(1 + arr[i - 1] + arr2[i + 1], max);
            }
        }
        return max;
    }
}