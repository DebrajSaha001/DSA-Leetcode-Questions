
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] freq = new int[n + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Precompute the number of divisible item types once per factor
        int[] divisibleCount = new int[n + 1];

        for (int factor = 1; factor <= n; factor++) {
            int count = 0;

            for (int j = factor; j <= n; j += factor) {
                count += freq[j];
            }

            divisibleCount[factor] = count - 1;
        }

        int[] freeCount = new int[n];

        for (int i = 0; i < n; i++) {
            freeCount[i] = divisibleCount[items[i][0]];
        }

        TreeMap<Integer, Long> map = new TreeMap<>();

        for (int i = 0; i < n; i++) {
            if (freeCount[i] > 0) {
                int price = items[i][1];
                map.put(price,
                    map.getOrDefault(price, 0L) + freeCount[i]);
            }
        }

        int size = map.size();
        int[] prices = new int[size];
        long[] prefixCount = new long[size + 1];
        long[] prefixCost = new long[size + 1];

        int idx = 0;

        for (Map.Entry<Integer, Long> entry : map.entrySet()) {
            prices[idx] = entry.getKey();

            long count = entry.getValue();

            prefixCount[idx + 1] =
                prefixCount[idx] + count;

            prefixCost[idx + 1] =
                prefixCost[idx] + count * prices[idx];

            idx++;
        }

        long ans = 0;

        // Case 1: Only bonus-generating purchases
        long low = 0;
        long high = prefixCount[size];
        long best = 0;

        while (low <= high) {
            long mid = low + (high - low) / 2;

            long cost = getCost(
                mid, -1, 0,
                prices, prefixCount, prefixCost
            );

            if (cost <= budget) {
                best = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        ans = 2L * best;

        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
        }

        long upperBound = 2L * (budget / minPrice);

        if (ans == upperBound) {
            return (int) ans;
        }

        // Case 2: Choose one item type for normal purchases
        for (int i = 0; i < n; i++) {
            long price = items[i][1];
            long d = freeCount[i];

            long mandatoryCost = d * price;

            if (mandatoryCost > budget) {
                continue;
            }

            long remaining = budget - mandatoryCost;

            int excludedIndex = lowerBound(prices, (int) price);
            int limitIndex = upperBound(prices, 2L * price);

            long maxSlots = prefixCount[limitIndex];

            if (excludedIndex < limitIndex) {
                maxSlots -= d;
            }

            low = 0;
            high = maxSlots;

            long bestSlots = 0;
            long bestCost = 0;

            while (low <= high) {
                long mid = low + (high - low) / 2;

                long cost = getCost(
                    mid, excludedIndex, d,
                    prices, prefixCount, prefixCost
                );

                if (cost <= remaining) {
                    bestSlots = mid;
                    bestCost = cost;
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }

            long bonusCopies = 2L * (d + bestSlots);
            long normalCopies = (remaining - bestCost) / price;

            ans = Math.max(ans, bonusCopies + normalCopies);
        }

        return (int) ans;
    }

    private long getCost(
        long k,
        int excludedIndex,
        long excludedCount,
        int[] prices,
        long[] prefixCount,
        long[] prefixCost
    ) {
        if (k == 0) {
            return 0;
        }

        int low = 0;
        int high = prices.length - 1;
        int pos = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            long count = prefixCount[mid + 1];

            if (excludedIndex >= 0 && excludedIndex <= mid) {
                count -= excludedCount;
            }

            if (count >= k) {
                pos = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        if (pos == -1) {
            return Long.MAX_VALUE;
        }

        long prevCount = prefixCount[pos];
        long prevCost = prefixCost[pos];

        if (excludedIndex >= 0 && excludedIndex < pos) {
            prevCount -= excludedCount;
            prevCost -= excludedCount * prices[excludedIndex];
        }

        return prevCost + (k - prevCount) * prices[pos];
    }

    private int lowerBound(int[] arr, int target) {
        int low = 0;
        int high = arr.length;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    private int upperBound(int[] arr, long target) {
        int low = 0;
        int high = arr.length;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}
