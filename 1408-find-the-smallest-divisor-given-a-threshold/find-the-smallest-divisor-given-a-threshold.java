class Solution {
    public static long sumByD(int[] arr, int div) {

        long sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += (arr[i] + (long) div - 1) / div;
        }

        return sum;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int n=nums.length;
        if(n>threshold) return -1;
        int low=1;
        int high=0;

        for(int i=0; i<n;i++){
            high= Math.max(high,nums[i]);
        }

        while(low<=high){
            int mid = low + (high - low) / 2;
            if (sumByD(nums,mid)<=threshold){
                high=mid-1;
            } else{
                low=mid+1;
            }
        }
        return low;
    }
}