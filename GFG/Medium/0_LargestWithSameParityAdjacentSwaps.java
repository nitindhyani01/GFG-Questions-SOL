/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/even-swap/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public ArrayList<Integer> lexicographicallyLargest(int[] arr) {
        int n = arr.length;
        ArrayList<Integer> result = new ArrayList<>();
        for (int num : arr) {
            result.add(num);
        }

        int i = 0;
        while (i < n) {
            int j = i;
            while (j < n && (result.get(j) % 2 == result.get(i) % 2)) {
                j++;
            }
            java.util.List<Integer> subList = result.subList(i, j);
            subList.sort(Collections.reverseOrder());
            i = j;
        }
        return result;
    }
}
