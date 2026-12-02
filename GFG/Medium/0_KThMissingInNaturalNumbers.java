/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/k-th-missing-element-in-natural-numbers/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public int findKthSmall(int[] arr, int k) {
        Arrays.sort(arr);
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int missingBefore = arr[i] - i - 1;
            if (missingBefore >= k) {
                return arr[i] - (missingBefore - k + 1);
            }
        }
        int totalMissing = arr[n - 1] - n;
        return arr[n - 1] + (k - totalMissing);
    }
}
