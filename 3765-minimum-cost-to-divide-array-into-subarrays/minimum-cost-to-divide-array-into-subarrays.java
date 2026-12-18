class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long prefixNums[] = new long[n + 1];
        long prefixCost[] = new long[n + 1];

        for(int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;

        // dp[i][q] = minimum cost for first i elements divided into exactly q subarrays
        long dp[][] = new long[n + 1][n + 1];

        for(int i = 0; i <= n; i++)
            Arrays.fill(dp[i], INF);

        dp[0][0] = 0;

        // Process the number of subarrays
         for (int q = 1; q <= n; q++) {
            // Convex Hull Trick arrays.
            long[] slopes = new long[n + 1];
            long[] intercepts = new long[n + 1];

            int head = 0;
            int tail = 0;

            for (int i = q; i <= n; i++) {
                // Add the possible previous boundary j = i - 1.
                int j = i - 1;

                if (dp[j][q - 1] != INF) {
                    long m = -prefixCost[j];
                    long b = dp[j][q - 1];

                    // Remove unnecessary lines from the back.
                    while (tail - head >= 2 && isRedundant(slopes[tail - 2], intercepts[tail - 2], slopes[tail - 1], intercepts[tail - 1], m, b))
                        tail--;

                    slopes[tail] = m;
                    intercepts[tail] = b;
                    tail++;
                }

                // x = prefixNums[i] + k * q
                long x = prefixNums[i] + (long) k * q;

                // Remove unnecessary lines from the front.
                while (tail - head >= 2 && evaluate(slopes[head + 1], intercepts[head + 1], x) <= evaluate(slopes[head], intercepts[head], x))
                    head++;

                // Calculate the minimum transition.
                if (head < tail) {
                    long best = evaluate(slopes[head], intercepts[head], x);
                    dp[i][q] = x * prefixCost[i] + best;
                }
            }
        }

         // The final division can have any number of subarrays.
        long answer = INF;

        for (int q = 1; q <= n; q++)
            answer = Math.min(answer, dp[n][q]);

        return answer;
    }

    // Evaluate y = m*x + b
    private long evaluate(long m, long b, long x) {
        return m * x + b;
    }

    // Check whether the middle line is unnecessary.
    private boolean isRedundant(long m1, long b1, long m2, long b2, long m3, long b3) {
        return (b2 - b1) * (m2 - m3) >= (b3 - b2) * (m1 - m2);
    }
}