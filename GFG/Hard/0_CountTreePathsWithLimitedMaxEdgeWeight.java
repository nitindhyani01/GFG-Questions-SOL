/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/possible-paths--141628/1
 * Platform     : GFG
 * Difficulty   : Hard
 */

class Solution {
    static class DSU {
        int[] parent;
        long[] size;

        public DSU(int n) {
            parent = new int[n + 1];
            size = new long[n + 1];
            for (int i = 0; i <= n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        public int find(int i) {
            if (parent[i] == i)
                return i;
            return parent[i] = find(parent[i]);
        }
        public long union(int u, int v) {
            int rootU = find(u);
            int rootV = find(v);

            if (rootU != rootV) {
                long paths = size[rootU] * size[rootV];
                if (size[rootU] < size[rootV]) {
                    int temp = rootU;
                    rootU = rootV;
                    rootV = temp;
                }
                parent[rootV] = rootU;
                size[rootU] += size[rootV];
                return paths;
            }
            return 0;
        }
    }

    public ArrayList<Integer> maximumWeight(int n, int[][] edges, int[] queries) {
        Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));

        int q = queries.length;
        int[][] sortedQueries = new int[q][2];
        for (int i = 0; i < q; i++) {
            sortedQueries[i][0] = queries[i];
            sortedQueries[i][1] = i;
        }
        Arrays.sort(sortedQueries, (a, b) -> Integer.compare(a[0], b[0]));

        DSU dsu = new DSU(n);
        int[] result = new int[q];

        long currentValidPaths = 0;
        int edgeIdx = 0;
        int m = edges.length;
        for (int i = 0; i < q; i++) {
            int maxWeight = sortedQueries[i][0];
            int originalIdx = sortedQueries[i][1];
            while (edgeIdx < m && edges[edgeIdx][2] <= maxWeight) {
                currentValidPaths += dsu.union(edges[edgeIdx][0], edges[edgeIdx][1]);
                edgeIdx++;
            }

            result[originalIdx] = (int) currentValidPaths;
        }
        ArrayList<Integer> ans = new ArrayList<>(q);
        for (int val : result) {
            ans.add(val);
        }
        return ans;
    }
}
