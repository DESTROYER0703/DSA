class Solution {
    private static final long MAX_VALUE = 100_000L;

    public long maxProduct(int[] nums) {
        long largestAbs = 0;
        long secondLargestAbs = 0;

        for (int num : nums) {
            long abs = Math.abs((long) num);
            if (abs > largestAbs) {
                secondLargestAbs = largestAbs;
                largestAbs = abs;
            } else if (abs > secondLargestAbs) {
                secondLargestAbs = abs;
            }
        }
        return MAX_VALUE * largestAbs * secondLargestAbs;
        
    }
}