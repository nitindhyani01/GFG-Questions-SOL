/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/sort-in-specific-order2422/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

import java.util.Arrays;

class Solution {
    public void sortIt(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 != 0) {
                arr[i] = -arr[i];
            }
        }

        Arrays.sort(arr);

        for (int i = 0; i < n; i++) {
            if (arr[i] < 0) {
                arr[i] = -arr[i];
            }
        }
    }
}
