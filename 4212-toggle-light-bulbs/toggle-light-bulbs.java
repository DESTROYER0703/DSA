class Solution {
     private static final int BULB_COUNT = 100;

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[BULB_COUNT + 1]; // 1-indexed

        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }

        List<Integer> result = new ArrayList<>();
        for (int label = 1; label <= BULB_COUNT; label++) {
            if (on[label]) {
                result.add(label);
            }
        }
        return result;
    }
}