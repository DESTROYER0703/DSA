class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int m = pairs.length;

        
        Map<Integer, Integer> idOf = new HashMap<>();
        int[] vals = new int[2 * m];
        int n = 0;

        int[] from = new int[m], to = new int[m];
        for (int i = 0; i < m; i++) {
            for (int k = 0; k < 2; k++) {
                int v = pairs[i][k];
                Integer id = idOf.get(v);
                if (id == null) {
                    id = n;
                    idOf.put(v, n);
                    vals[n++] = v;
                }
                if (k == 0) from[i] = id; else to[i] = id;
            }
        }

        
        int[] head = new int[n];
        Arrays.fill(head, -1);
        int[] next = new int[m];
        int[] out = new int[n], in = new int[n];
        for (int i = 0; i < m; i++) {
            next[i] = head[from[i]];
            head[from[i]] = i;
            out[from[i]]++;
            in[to[i]]++;
        }

        
        int start = from[0];
        for (int v = 0; v < n; v++) {
            if (out[v] - in[v] == 1) {
                start = v;
                break;
            }
        }

        
        int[] stack = new int[m + 2];
        int[] path = new int[m + 1];
        int sp = 0, pl = 0;
        stack[sp++] = start;
        while (sp > 0) {
            int u = stack[sp - 1];
            if (head[u] != -1) {
                int e = head[u];
                head[u] = next[e];
                stack[sp++] = to[e];
            } else {
                path[pl++] = u;
                sp--;
            }
        }

        
        int[][] res = new int[m][2];
        for (int i = 0; i < m; i++) {
            res[i][0] = vals[path[pl - 1 - i]];
            res[i][1] = vals[path[pl - 2 - i]];
        }
        return res;
    }
}