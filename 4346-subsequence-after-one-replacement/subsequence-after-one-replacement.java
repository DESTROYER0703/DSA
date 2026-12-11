class Solution {
    public boolean canMakeSubsequence(String s, String t) {
         int n = s.length(), m = t.length();

        
        int[] pre = new int[n + 1];
        pre[0] = 0;
        for (int i = 0; i < n; i++) {
            if (pre[i] > m) {
                pre[i + 1] = m + 1;
                continue;
            }
            int j = pre[i];
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            pre[i + 1] = (j < m) ? j + 1 : m + 1;
        }

        // suf[i]: smallest index in t where s[i..n-1] can start, matching greedily from the right.
        // -1 means the suffix can't be matched.
        int[] suf = new int[n + 1];
        suf[n] = m;
        int j = m;
        for (int i = n - 1; i >= 0; i--) {
            if (suf[i + 1] < 0) {
                suf[i] = -1;
                continue;
            }
            j--;
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            suf[i] = j; // becomes -1 if no match
            if (j < 0) j = 0; // keep j harmless; later entries are -1 anyway
        }

        // Replace index i: need a free slot in t between the prefix match and the suffix match
        for (int i = 0; i < n; i++) {
            if (pre[i] <= m && suf[i + 1] >= 0 && pre[i] < suf[i + 1]) {
                return true;
            }
        }
        return false;
    }
}