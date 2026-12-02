/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/first-element-to-occur-k-times5150/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public int firstElementKTime(int[] arr, int k) {
        HashMap<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : arr) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
            if (frequencyMap.get(num) == k) {
                return num;
            }
        }
        return -1;
    }
}
