/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/crazy-subsets--131708/1
 * Platform     : GFG
 * Difficulty   : Hard
 */

class Solution {
    public int cntSubsets(int[] arr, int l, int r) {
        int n = arr.length;
        long MOD = 1_000_000_007L;

        int[] cnt = new int[n + 2];
        for (int x : arr) {
            if (x <= n + 1) {
                cnt[x]++;
            }
        }

        long[] pow2 = new long[n + 1];
        pow2[0] = 1;
        for (int i = 1; i <= n; i++) {
            pow2[i] = (pow2[i - 1] * 2) % MOD;
        }

        long ans = 0;
        long prod = 1;
        int prefCount = 0;

        for (int k = 0; k <= r; k++) {
            int rem = n - (prefCount + cnt[k]);
            long ways = (prod * pow2[rem]) % MOD;

            if (k >= l) {
                ans = (ans + ways) % MOD;
            }

            prod = (prod * (pow2[cnt[k]] - 1 + MOD)) % MOD;
            prefCount += cnt[k];

            if (cnt[k] == 0) {
                break;
            }
        }
        return (int) ans;
    }
}
