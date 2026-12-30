class Solution {
    public int[] sortArray(int[] nums) {
        qs(nums,0,nums.length-1);
        return nums;
    }

    static void qs(int []arr,int low,int high){
        if(low<high){
            int pIdx=function(arr,low,high);
            qs(arr,low,pIdx-1);
            qs(arr,pIdx+1,high);
        }
    }
    static int function(int arr[],int low , int high){
        int mid = low + (high - low) / 2;
        swap(arr, low, mid);
        int pivot=arr[low];
        int i=low;
        int j=high;
        while(i<j){
            while(arr[i]<=pivot && i<=high-1){
                i++;
            }
            while(arr[j]>pivot&& j>=low+1){
                j--;
            }
            if(i<j){
                swap(arr,i,j);
            }
        }
        swap(arr,low,j);
        return j;
    }

    static void swap(int arr[],int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
}