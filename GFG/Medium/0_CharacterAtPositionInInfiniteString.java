/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/the-infinite-string1049/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public char posInfinite(String s, int pos) {
        long p = pos;
        long len = s.length();
        long step = 1;

        while (len < p) {
            len = 2 * len + step;
            step++;
        }

        while (step > 1) {
            step--;
            long prevLen = (len - step) / 2;

            if (p <= prevLen) {
                len = prevLen;
            } else if (p <= prevLen + step) {
                return '$';
            } else {
                p = len - p + 1;
                len = prevLen;
            }
        }
        return s.charAt((int) (p - 1));
    }
}
