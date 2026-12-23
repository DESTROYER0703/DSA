class Solution {
     private static final int ALPHABET_SIZE = 26;

    public long appealSum(String s) {
                int n = s.length();
        int[] lastSeen = new int[ALPHABET_SIZE];
        java.util.Arrays.fill(lastSeen, -1);

        long total = 0;
        for (int i = 0; i < n; i++) {
            int letter = s.charAt(i) - 'a';
            total += (long) (i - lastSeen[letter]) * (n - i);
            lastSeen[letter] = i;
        }
        return total;

    }
}