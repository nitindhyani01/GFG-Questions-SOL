/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/palindrome-with-minimum-sum--170648/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public int minimumSum(String s) {
        char[] arr = s.toCharArray();
        int n = arr.length;
        int left = 0, right = n - 1;
        while (left < right) {
            if (arr[left] != '?' && arr[right] != '?') {
                if (arr[left] != arr[right]) {
                    return -1; 
                }
            } else if (arr[left] != '?') {
                arr[right] = arr[left];
            } else if (arr[right] != '?') {
                arr[left] = arr[right];
            }
            left++;
            right--;
        }
        int sum = 0;
        char prev = '?';

        for (int i = 0; i < n; i++) {
            if (arr[i] != '?') {
                if (prev != '?') {
                    sum += Math.abs(arr[i] - prev);
                }
                prev = arr[i];
            }
        }
        return sum;
    }
}
