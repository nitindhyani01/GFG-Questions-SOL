/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/min-number-of-flips3210/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public int minFlips(String s) {
        int n = s.length();
        int flipsStartWith0 = 0;

        for (int i = 0; i < n; i++) {
            char expected = (i % 2 == 0) ? '0' : '1';
            if (s.charAt(i) != expected) {
                flipsStartWith0++;
            }
        }
        return Math.min(flipsStartWith0, n - flipsStartWith0);
    }
}
