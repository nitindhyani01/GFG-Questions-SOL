/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/bbt-counter4914/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    static final int MOD = 1000000007;

    public int countBT(int h) {
        if (h == 0 || h == 1) {
            return 1;
        }

        long[] dp = new long[h + 1];
        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i <= h; i++) {
            long term1 = dp[i - 1] * dp[i - 1] % MOD;
            long term2 = 2 * (dp[i - 1] * dp[i - 2] % MOD) % MOD;
            dp[i] = (term1 + term2) % MOD;
        }
        return (int) dp[h];
    }
}
