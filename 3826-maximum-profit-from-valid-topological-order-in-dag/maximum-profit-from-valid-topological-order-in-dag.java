class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        
        int[] prerequisites = buildPrerequisites(n, edges);

        int fullMask = (1 << n) - 1;
        long[] dp = new long[fullMask + 1];
        Arrays.fill(dp, -1); // -1 marks an unreachable subset
        dp[0] = 0;

        for (int mask = 0; mask < fullMask; mask++) {
            if (dp[mask] < 0) {
                continue;
            }
            int position = Integer.bitCount(mask) + 1;
            for (int node = 0; node < n; node++) {
                boolean alreadyUsed = (mask & (1 << node)) != 0;
                boolean readyToProcess = (prerequisites[node] & mask) == prerequisites[node];
                if (alreadyUsed || !readyToProcess) {
                    continue;
                }
                int next = mask | (1 << node);
                dp[next] = Math.max(dp[next], dp[mask] + (long) score[node] * position);
            }
        }
        return (int) dp[fullMask];
    }

    /** prerequisites[v] is a bitmask of every node that must come before v. */
    private int[] buildPrerequisites(int n, int[][] edges) {
        int[] prerequisites = new int[n];
        for (int[] edge : edges) {
            prerequisites[edge[1]] |= 1 << edge[0];
        }
        return prerequisites;
    }
}