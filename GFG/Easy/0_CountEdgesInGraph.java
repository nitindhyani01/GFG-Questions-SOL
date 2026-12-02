/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/count-number-of-edges-in-an-undirected-graph/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public int countEdges(ArrayList<ArrayList<Integer>> adj) {
        int totalDegree = 0;
        for (ArrayList<Integer> neighbors : adj) {
            totalDegree += neighbors.size();
        }
        return totalDegree / 2;
    }
}
