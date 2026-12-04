class Solution {
    public static long sumByD(int[] arr, int div) {

        long sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += (arr[i] + (long) div - 1) / div;
        }

        return sum;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;
        if(n>h) return -1;
        int low=1;
        int high=0;

        for(int i=0; i<n;i++){
            high= Math.max(high,piles[i]);
        }

        while(low<=high){
            int mid = low + (high - low) / 2;
            if (sumByD(piles,mid)<=h){
                high=mid-1;
            } else{
                low=mid+1;
            }
        }
        return low;
        
    }
}