import java.util.HashSet;
import java.util.Set;

class Solution {
    private static final int BUTTON_COUNT = 4;
    private static final int MAX_RELEVANT_BULBS = 3;

    public int flipLights(int n, int presses) {
        int bulbs = Math.min(n, MAX_RELEVANT_BULBS);
        Set<Integer> statuses = new HashSet<>();

        for (int mask = 0; mask < (1 << BUTTON_COUNT); mask++) {
            int pressed = Integer.bitCount(mask);
            if (pressed <= presses && (presses - pressed) % 2 == 0) {
                statuses.add(statusAfter(mask, bulbs));
            }
        }
        return statuses.size();
    }

    /** Encodes the state of the first `bulbs` bulbs (bit set = flipped) after pressing the masked buttons once. */
    private int statusAfter(int mask, int bulbs) {
        int status = 0;
        for (int label = 1; label <= bulbs; label++) {
            boolean flipped = false;
            if ((mask & 1) != 0) flipped ^= true;                         // button 1: all
            if ((mask & 2) != 0 && label % 2 == 0) flipped ^= true;       // button 2: even
            if ((mask & 4) != 0 && label % 2 == 1) flipped ^= true;       // button 3: odd
            if ((mask & 8) != 0 && (label - 1) % 3 == 0) flipped ^= true; // button 4: 3k + 1
            if (flipped) {
                status |= 1 << (label - 1);
            }
        }
        return status;
    }
}