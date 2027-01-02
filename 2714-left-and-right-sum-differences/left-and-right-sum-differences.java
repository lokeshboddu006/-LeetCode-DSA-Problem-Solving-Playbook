class Solution {
    public int[] leftRightDifference(int[] nums) {
                int n=nums.length;
        int rs=0;
        for(int i=0;i<n;i++){
            rs+=nums[i];
        }
        int ls=0;
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            rs-=nums[i];
            a[i]=Math.abs(ls-rs);
            ls+=nums[i];
        }
        return a;
    }
}