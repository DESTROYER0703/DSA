class Solution {
    static boolean possible(int[] bloomDay, int day, int r, int b) {
        int cnt = 0;
        int noOfB = 0;

        for (int i = 0; i < bloomDay.length; i++) {
            if (bloomDay[i] <= day) {
                cnt++;
            } else {
                noOfB += (cnt / b);
                cnt = 0;
            }
        }
        noOfB += (cnt / b);

        return noOfB >= r;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        long val = m * 1L * k * 1L;
        if (val > bloomDay.length) return -1;

        int mini = Integer.MAX_VALUE, maxi = Integer.MIN_VALUE;
        for (int i = 0; i < bloomDay.length; i++) {
            mini = Math.min(mini, bloomDay[i]);
            maxi = Math.max(maxi, bloomDay[i]);
        }

        int low = mini, high = maxi;
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (possible(bloomDay, mid, m, k)) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;
        
    }
}