class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int totMasks = 1 << n;
        int pre[] = new int[n];

        // Build prerequisite masks
        for(int edge[] : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        long dp[] = new long[totMasks];
        Arrays.fill(dp, Long.MIN_VALUE);
        dp[0] = 0;

        // Process every possible mask
        for(int mask = 0; mask < totMasks; mask++) {
            if(dp[mask] == Long.MIN_VALUE)
                continue;

            int pos = Integer.bitCount(mask) + 1;

            // Try processing every unprocessed node
            for(int node = 0; node < n; node++) {
                int bit = 1 << node;

                // Skip the already processed nodes
                if((mask & bit) != 0)
                    continue;

                // Check whether all prerequisites are processed
                if ((pre[node] & mask) == pre[node]) {
                    int newMask = mask | bit;

                    long newProfit = dp[mask] + (long) score[node] * pos;
                    dp[newMask] = Math.max(dp[newMask], newProfit);
                }
            }
        }

        return (int) dp[totMasks - 1];
    }
}
