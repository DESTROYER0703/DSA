class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] numPrefix = new long[n + 1];
        long[] costPrefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            numPrefix[i + 1] = numPrefix[i] + nums[i];
            costPrefix[i + 1] = costPrefix[i] + cost[i];
        }

        long[] dp = new long[n + 1]; // dp[j]: min cost to split the first j elements
        for (int j = 1; j <= n; j++) {
            dp[j] = Long.MAX_VALUE;
            for (int l = 0; l < j; l++) {
                long segmentCost = numPrefix[j] * (costPrefix[j] - costPrefix[l]);
                long orderingCost = (long) k * (costPrefix[n] - costPrefix[l]);
                dp[j] = Math.min(dp[j], dp[l] + segmentCost + orderingCost);
            }
        }
        return dp[n];
    }
}