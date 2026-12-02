/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/longest-subarray-with-sum-divisible-by-k1259/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public int longestSubarrayDivK(int[] arr, int k) {
        HashMap<Integer, Integer> remMap = new HashMap<>();
        remMap.put(0, -1);

        long prefixSum = 0;
        int maxLen = 0;

        for (int i = 0; i < arr.length; i++) {
            prefixSum += arr[i];
            int rem = (int) (((prefixSum % k) + k) % k);

            if (remMap.containsKey(rem)) {
                maxLen = Math.max(maxLen, i - remMap.get(rem));
            } else {
                remMap.put(rem, i);
            }
        }
        return maxLen;
    }
}
