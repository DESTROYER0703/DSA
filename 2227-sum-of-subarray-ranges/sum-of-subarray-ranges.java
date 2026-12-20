class Solution {
    public long subArrayRanges(int[] nums) {
          int n = nums.length;
        int[] negated = new int[n];
        for (int i = 0; i < n; i++) {
            negated[i] = -nums[i];
        }
        // sum(max) - sum(min) = sum(max of nums) + sum(max of -nums)
        return sumOfSubarrayMaxes(nums) + sumOfSubarrayMaxes(negated);
    }

    /** Sum of the maximum of every subarray, using a non-increasing monotonic stack. */
    private long sumOfSubarrayMaxes(int[] values) {
        int n = values.length;
        Deque<Integer> stack = new ArrayDeque<>(); // indices with non-increasing values
        long total = 0;

        for (int i = 0; i <= n; i++) { // i == n acts as a sentinel that flushes the stack
            while (!stack.isEmpty() && (i == n || values[stack.peek()] < values[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                total += (long) values[mid] * (mid - left) * (i - mid);
            }
            stack.push(i);
        }
        return total;
    }
}