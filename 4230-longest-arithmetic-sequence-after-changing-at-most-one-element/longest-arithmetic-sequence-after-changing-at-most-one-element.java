class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] endingAt = new int[n];
        int[] startingAt = new int[n];
        computeRuns(nums, endingAt, startingAt);

        int best = 0;
        for (int i = 0; i < n; i++) {
            best = Math.max(best, endingAt[i]);                       // no replacement
            if (i > 0) {
                best = Math.max(best, endingAt[i - 1] + 1);           // replace i, extend left run
            }
            if (i < n - 1) {
                best = Math.max(best, startingAt[i + 1] + 1);         // replace i, extend right run
            }
            if (i > 0 && i < n - 1) {
                best = Math.max(best, bridgeLength(nums, endingAt, startingAt, i));
            }
        }
        return Math.min(best, n);
    }

    /** Fills the longest arithmetic run ending at, and starting at, each index. */
    private void computeRuns(int[] nums, int[] endingAt, int[] startingAt) {
        int n = nums.length;
        endingAt[0] = 1;
        endingAt[1] = 2;
        for (int i = 2; i < n; i++) {
            boolean continues = nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2];
            endingAt[i] = continues ? endingAt[i - 1] + 1 : 2;
        }
        startingAt[n - 1] = 1;
        startingAt[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            boolean continues = nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1];
            startingAt[i] = continues ? startingAt[i + 1] + 1 : 2;
        }
    }

    /** Length of the arithmetic subarray formed by replacing nums[i] to join both neighbors' runs. */
    private int bridgeLength(int[] nums, int[] endingAt, int[] startingAt, int i) {
        int gap = nums[i + 1] - nums[i - 1];
        if (gap % 2 != 0) {
            return 0; // the replacement would have to be a non-integer
        }
        int diff = gap / 2;
        int n = nums.length;

        int left = (i >= 2 && nums[i - 1] - nums[i - 2] == diff) ? endingAt[i - 1] : 1;
        int right = (i + 2 < n && nums[i + 2] - nums[i + 1] == diff) ? startingAt[i + 1] : 1;
        return left + 1 + right;
    }
}