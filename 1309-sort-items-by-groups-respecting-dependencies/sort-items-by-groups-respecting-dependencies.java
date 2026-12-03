class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
         int[] g = group.clone();
        int total = m;
        for (int i = 0; i < n; i++) {
            if (g[i] == -1) {
                g[i] = total++;
            }
        }

        List<List<Integer>> itemAdj = new ArrayList<>();
        for (int i = 0; i < n; i++) itemAdj.add(new ArrayList<>());
        List<List<Integer>> groupAdj = new ArrayList<>();
        for (int i = 0; i < total; i++) groupAdj.add(new ArrayList<>());

        int[] itemIndeg = new int[n];
        int[] groupIndeg = new int[total];

        for (int i = 0; i < n; i++) {
            for (int b : beforeItems.get(i)) {
                itemAdj.get(b).add(i);
                itemIndeg[i]++;
                if (g[b] != g[i]) {
                    groupAdj.get(g[b]).add(g[i]);
                    groupIndeg[g[i]]++;
                }
            }
        }

        List<Integer> groupOrder = topoSort(total, groupAdj, groupIndeg);
        if (groupOrder.isEmpty()) return new int[0];

        List<Integer> itemOrder = topoSort(n, itemAdj, itemIndeg);
        if (itemOrder.isEmpty()) return new int[0];

        // Bucket items by group, preserving topological order within each group
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i < total; i++) buckets.add(new ArrayList<>());
        for (int item : itemOrder) {
            buckets.get(g[item]).add(item);
        }

        int[] res = new int[n];
        int idx = 0;
        for (int gr : groupOrder) {
            for (int item : buckets.get(gr)) {
                res[idx++] = item;
            }
        }
        return res;
    }

    private List<Integer> topoSort(int size, List<List<Integer>> adj, int[] indeg) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            if (indeg[i] == 0) queue.offer(i);
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                if (--indeg[v] == 0) queue.offer(v);
            }
        }
        return order.size() == size ? order : new ArrayList<>();
    }
}