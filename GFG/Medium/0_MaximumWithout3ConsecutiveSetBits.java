/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/geek-hates-too-many-1s--170647/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public int maxValue(int n) {
        char[] s = Integer.toBinaryString(n).toCharArray();
        for (int i = 0; i <= s.length - 3; i++) {
            if (s[i] == '1' && s[i + 1] == '1' && s[i + 2] == '1') {
                s[i + 2] = '0';
            }
        }
        return Integer.parseInt(new String(s), 2);
    }
}
