class Solution {
    private static final int ALPHABET_SIZE = 26;
    public int minDeletion(String s, int k) {
        int[] frequencies = new int[ALPHABET_SIZE];
        for (char c : s.toCharArray()) {
            frequencies[c - 'a']++;
        }

        Arrays.sort(frequencies); // ascending, so the rarest characters come first
        int distinct = 0;
        for (int frequency : frequencies) {
            if (frequency > 0) {
                distinct++;
            }
        }

        int charactersToRemove = Math.max(0, distinct - k);
        int deletions = 0;
        int removed = 0;
        for (int i = 0; i < ALPHABET_SIZE && removed < charactersToRemove; i++) {
            if (frequencies[i] > 0) { // skip letters that never appear
                deletions += frequencies[i];
                removed++;
            }
        }
        return deletions;
    }
}