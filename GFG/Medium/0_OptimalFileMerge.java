/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/optimal-file-merge/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public int minComputation(int[] files) {
        if (files == null || files.length <= 1) {
            return 0;
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int file : files) {
            minHeap.add(file);
        }

        int totalCost = 0;

        while (minHeap.size() > 1) {
            int first = minHeap.poll();
            int second = minHeap.poll();

            int cost = first + second;
            totalCost += cost;

            minHeap.add(cost);
        }
        return totalCost;
    }
}
