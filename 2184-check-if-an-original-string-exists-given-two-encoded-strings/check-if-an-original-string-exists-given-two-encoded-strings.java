class Solution {
    private static final int OFFSET = 1000; // diff stays within (-1000, 1000)
    private static final int MAX_DIGITS = 3;
    private static final byte UNVISITED = 0, REACHABLE = 1, UNREACHABLE = 2;

    private String s1;
    private String s2;
    private byte[][][] memo;
    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.memo = new byte[s1.length() + 1][s2.length() + 1][2 * OFFSET];
        return matches(0, 0, 0);
    }

    /** Can s1[i..] and s2[j..] be matched, given s1's consumed part is `diff` chars longer? */
    private boolean matches(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }
        byte cached = memo[i][j][diff + OFFSET];
        if (cached != UNVISITED) {
            return cached == REACHABLE;
        }

        boolean result = tryDigits(i, j, diff, true)
                || tryDigits(i, j, diff, false)
                || tryLetters(i, j, diff);

        memo[i][j][diff + OFFSET] = result ? REACHABLE : UNREACHABLE;
        return result;
    }

    /** Consumes 1..3 digits from one string, treating them as a length. */
    private boolean tryDigits(int i, int j, int diff, boolean fromFirst) {
        String s = fromFirst ? s1 : s2;
        int start = fromFirst ? i : j;
        int value = 0;

        for (int k = start; k < Math.min(s.length(), start + MAX_DIGITS); k++) {
            if (!Character.isDigit(s.charAt(k))) {
                break;
            }
            value = value * 10 + (s.charAt(k) - '0');
            boolean ok = fromFirst
                    ? matches(k + 1, j, diff + value)
                    : matches(i, k + 1, diff - value);
            if (ok) {
                return true;
            }
        }
        return false;
    }

    /** Consumes a letter, either matching letters (diff == 0) or absorbing into a wildcard. */
    private boolean tryLetters(int i, int j, int diff) {
        boolean firstIsLetter = i < s1.length() && Character.isLetter(s1.charAt(i));
        boolean secondIsLetter = j < s2.length() && Character.isLetter(s2.charAt(j));

        if (diff == 0) {
            return firstIsLetter && secondIsLetter
                    && s1.charAt(i) == s2.charAt(j)
                    && matches(i + 1, j + 1, 0);
        }
        if (diff > 0) {
            return secondIsLetter && matches(i, j + 1, diff - 1);
        }
        return firstIsLetter && matches(i + 1, j, diff + 1);
    }
}