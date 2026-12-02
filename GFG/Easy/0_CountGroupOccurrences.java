/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/count-the-characters1821/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    int getCount(String s, int k) {
        int[] groupCount = new int[26];

        int n = s.length();
        int i = 0;

        while (i < n) {
            char currentChar = s.charAt(i);
            int j = i;

            while (j < n && s.charAt(j) == currentChar) {
                j++;
            }

            groupCount[currentChar - 'a']++;
            i = j;
        }
        int result = 0;
        for (int count : groupCount) {
            if (count == k) {
                result++;
            }
        }
        return result;
    }
}
