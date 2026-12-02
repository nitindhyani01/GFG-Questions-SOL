/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/the-pattern-matcher/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public boolean findPattern(String s) {
        int n = s.length();
        int i = 0;

        while (i < n) {
            int countX = 0;
            while (i < n && s.charAt(i) == 'x') {
                countX++;
                i++;
            }

            if (countX == 0) {
                return false;
            }

            int countY = 0;
            while (i < n && s.charAt(i) == 'y') {
                countY++;
                i++;
            }
            if (countX != countY) {
                return false;
            }
        }
        return true;
    }
}
