/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/maximum-weight-transformation-of-a-given-string3551/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public int getMaxWeight(String s) {
        int n = s.length();
        if (n == 0) return 0;
        if (n == 1) return 1;

        int prev2 = 0;
        int prev1 = 1;

        for (int i = 1; i < n; i++) {
            int current = prev1 + 1;
            int pairWeight = (s.charAt(i) != s.charAt(i - 1)) ? 4 : 3;
            current = Math.max(current, prev2 + pairWeight);
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }
}
