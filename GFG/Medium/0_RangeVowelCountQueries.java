/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/range-vowel-count-queries-static/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public ArrayList<Integer> countVowels(String s, int[][] queries) {
        int n = s.length();
        int[] pref = new int[n + 1];

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            int isVowel = (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') ? 1 : 0;
            pref[i + 1] = pref[i] + isVowel;
        }

        ArrayList<Integer> ans = new ArrayList<>(queries.length);
        for (int[] q : queries) {
            ans.add(pref[q[1] + 1] - pref[q[0]]);
        }
        return ans;
    }
}
