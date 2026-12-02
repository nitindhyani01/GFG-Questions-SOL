/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/satisfy-the-equation5847/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public ArrayList<Integer> findPairs(int[] arr) {
        int n = arr.length;
        Map<Integer, int[]> map = new HashMap<>();
        int[] best = null;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int sum = arr[i] + arr[j];

                if (!map.containsKey(sum)) {
                    map.put(sum, new int[]{i, j});
                } else {
                    int[] prev = map.get(sum);
                    int a = prev[0];
                    int b = prev[1];

                    if (a != i && a != j && b != i && b != j) {
                        int[] candidate = new int[]{a, b, i, j};
                        if (best == null || isSmaller(candidate, best)) {
                            best = candidate;
                        }
                    }
                }
            }
        }
        ArrayList<Integer> result = new ArrayList<>();
        if (best == null) {
            for (int k = 0; k < 4; k++) {
                result.add(-1);
            }
        } else {
            for (int idx : best) {
                result.add(idx);
            }
        }
        return result;
    }
    private boolean isSmaller(int[] cand, int[] best) {
        for (int k = 0; k < 4; k++) {
            if (cand[k] != best[k]) {
                return cand[k] < best[k];
            }
        }
        return false;
    }
}
