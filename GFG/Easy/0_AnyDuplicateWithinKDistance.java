/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/kth-distance3757/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public boolean checkWithinK(int[] arr, int k) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            if (set.contains(arr[i])) {
                return true;
            }
            set.add(arr[i]);
            if (i >= k) {
                set.remove(arr[i - k]);
            }
        }
        return false;
    }
}
