class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n], out = new int[n];

        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
            out[e[0]] |= 1 << e[1];
        }

        int total = 1 << n;
        long[] dp = new long[total];
        Arrays.fill(dp, Long.MIN_VALUE);
        dp[0] = 0;

        for (int mask = 1; mask < total; mask++) {
            int pos = Integer.bitCount(mask);

            for (int i = 0; i < n; i++) {
                int bit = 1 << i;
                if ((mask & bit) == 0) continue;

                int prev = mask ^ bit;

                // Last node banne ki permission mil gayi 💀
                if ((prev & pre[i]) == pre[i] &&
                    (mask & out[i]) == 0 &&
                    dp[prev] != Long.MIN_VALUE) {

                    dp[mask] = Math.max(dp[mask],
                        dp[prev] + (long) score[i] * pos);
                }
            }
        }

        return (int) dp[total - 1];
    }
}
