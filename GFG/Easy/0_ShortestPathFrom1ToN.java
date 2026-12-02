/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/shortest-path-from-1-to-n0156/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public int minimumStep(int n) {
        int steps = 0;
        while (n > 1) {
            if (n % 3 == 0) {
                n /= 3;
                steps++;
            } else {
                int rem = n % 3;
                if (n - rem < 1) {
                    steps += (n - 1);
                    n = 1;
                } else {
                    steps += rem;
                    n -= rem;
                }
            }
        }
        return steps;
    }
}
