/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/geek-and-her-destination--145724/1
 * Platform     : GFG
 * Difficulty   : Hard
 */

class Solution {
    private static final long MOD = 1_000_000_007L;
    private static final long INV2 = 500_000_004L;

    public int minTime(int a, int b, int d, int l, int r) {
        long L = d - r;
        long R = d - l;
        long g = a - b;

        long baseSum = sumRange(L + 1, R + 1);

        long kSum = 0;
        long start = Math.max(L, a + 1L);
        if (start <= R) {
            long kStart = (start - a + g - 1) / g;
            long kEnd = (R - a + g - 1) / g;

            if (kStart == kEnd) {
                long count = (R - start + 1) % MOD;
                kSum = (count * (kStart % MOD)) % MOD;
            } else {
                long firstBlockEnd = a + kStart * g;
                long firstCount = (firstBlockEnd - start + 1) % MOD;
                kSum = (kSum + firstCount * (kStart % MOD)) % MOD;

                long lastBlockStart = a + (kEnd - 1) * g + 1;
                long lastCount = (R - lastBlockStart + 1) % MOD;
                kSum = (kSum + lastCount * (kEnd % MOD)) % MOD;

                if (kStart + 1 <= kEnd - 1) {
                    long midKSum = sumRange(kStart + 1, kEnd - 1);
                    kSum = (kSum + (g % MOD) * midKSum) % MOD;
                }
            }
        }

        long ans = (baseSum + ((2L * b) % MOD) * kSum) % MOD;
        return (int) ans;
    }

    private long sumRange(long left, long right) {
        if (left > right) return 0;
        long count = (right - left + 1) % MOD;
        long endpoints = ((left % MOD) + (right % MOD)) % MOD;
        return (((count * endpoints) % MOD) * INV2) % MOD;
    }
}
