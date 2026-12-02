/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/maximum-sum-subarray--143510/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public int maximumSubarray(int[] arr) {
        int n = arr.length;
        int noSq = arr[0];
        int sq = arr[0] * arr[0];
        int ans = Math.max(noSq, sq);
        for (int i = 1; i < n; i++) {
            int x = arr[i];
            int xSq = x * x;
            int prevNoSq = noSq;
            int prevSq = sq;
            noSq = Math.max(x, prevNoSq + x);
            sq = Math.max(xSq, Math.max(prevNoSq + xSq, prevSq + x));
            ans = Math.max(ans, Math.max(noSq, sq));
        }
        return ans;
    }
}
