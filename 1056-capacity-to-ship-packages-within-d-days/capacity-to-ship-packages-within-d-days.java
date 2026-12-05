class Solution {
    static int FindDays(int[] weights , int cap){
        int n=weights.length;
        int days=1, load=0;
        for(int i=0;i<n;i++){
            if(weights[i]+load>cap){
                days+=1;
                load=weights[i];
            } else{
                load+=weights[i];
            }
        }
        return days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int low=Integer.MIN_VALUE;
        int high=0;

        for(int w: weights){
            low=Math.max(low,w);
            high+=w;
        }
        while(low<=high){
            int mid= low + (high-low)/2;
            if(FindDays(weights,mid)<=days){
                high=mid-1;
            } else{
                low=mid+1;
            }
        }
        return low;
    }
}