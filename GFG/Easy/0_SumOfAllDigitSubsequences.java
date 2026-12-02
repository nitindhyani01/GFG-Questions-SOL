/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/sum-of-all-sub-sequences-of-a-number3437/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public int subsequenceSum(String s) {
        long mod = 1000000007;
        long totalSum = 0;
        long p = 1; 
        int n = s.length();
        for (int i = 0; i < n - 1; i++) {
            p = (p * 2) % mod;
        }

        for (int i = 0; i < n; i++) {
            long digit = s.charAt(i) - '0';
            totalSum = (totalSum + digit) % mod;
        }
        long result = (totalSum * p) % mod;
        return (int) result;
    }
}
