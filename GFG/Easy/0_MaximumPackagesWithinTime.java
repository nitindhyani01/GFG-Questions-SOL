/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/bird-and-maximum-fruit-gathering0509/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public int maxPackages(int[] arr, int totalTime) {
        int n = arr.length;
        int k = Math.min(n, totalTime);

        int currentSum = 0;
        for (int i = 0; i < k; i++) {
            currentSum += arr[i];
        }

        int maxSum = currentSum;
        for (int i = k; i < n; i++) {
            currentSum += arr[i] - arr[i - k];
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }
}
