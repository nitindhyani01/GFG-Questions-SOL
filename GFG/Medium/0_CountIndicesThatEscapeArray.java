/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/good-stones--170647/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public int goodIndices(int[] arr) {
        int n = arr.length;
        int[] status = new int[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (status[i] == 0) {
                if (dfs(i, arr, status)) {
                    count++;
                }
            } else if (status[i] == 2) {
                count++;
            }
        }

        return count;
    }

    private boolean dfs(int i, int[] arr, int[] status) {
        if (i < 0 || i >= arr.length) {
            return true;
        }

        if (status[i] == 1) {
            return false;
        }
        if (status[i] == 2) return true;
        if (status[i] == 3) return false;
        status[i] = 1;

        int nextIndex = i + arr[i];
        boolean isGood = dfs(nextIndex, arr, status);
        status[i] = isGood ? 2 : 3;
        return isGood;
    }
}
