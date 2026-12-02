/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/count-always-found/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public int countAlwaysFound(int[] arr) {
        int n = arr.length;
        int[] suffixMin = new int[n];

        suffixMin[n - 1] = Integer.MAX_VALUE;
        for (int i = n - 2; i >= 0; i--) {
            suffixMin[i] = Math.min(suffixMin[i + 1], arr[i + 1]);
        }

        int count = 0;
        int prefixMax = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] > prefixMax && arr[i] < suffixMin[i]) {
                count++;
            }
            prefixMax = Math.max(prefixMax, arr[i]);
        }
        return count;
    }
}
