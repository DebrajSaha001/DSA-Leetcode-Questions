class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int cheapest = Integer.MAX_VALUE;
        int maxFactor = 0;

        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            cheapest = Math.min(cheapest, item[1]);
        }

        // Count occurrences of each factor
        int[] freq = new int[maxFactor + 1];
        for (int[] item : items)
            freq[item[0]]++;

        // Sum multiples to find total items divisible by each factor i
        int[] multiplesCount = new int[maxFactor + 1];
        for (int i = 1; i <= maxFactor; i++) {
            if (freq[i] > 0) {
                for (int m = i; m <= maxFactor; m += i)
                    multiplesCount[i] += freq[m];
            }
        }

        // Group available 2-for-1 bundles by their item price
        TreeMap<Integer, Long> bundleCounts = new TreeMap<>();
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            long freeGain = multiplesCount[factor] - 1; // Exclude self (i != j)

            // Only buy for the free copy if 1 bundle costs less than 2 single cheapest items
            if (freeGain > 0 && (long) price < 2L * cheapest)
                bundleCounts.merge(price, freeGain, Long::sum);
        }

        long totalItems = 0;
        long remBudget = budget;

        // Greedily buy cheapest 2-for-1 bundles first
        for (Map.Entry<Integer, Long> entry : bundleCounts.entrySet()) {
            int price = entry.getKey();
            long availableBundles = entry.getValue();

            long buy = Math.min(availableBundles, remBudget / price);
            totalItems += 2 * buy;
            remBudget -= buy * price;
        }

        // Spend remaining budget on the single cheapest item (1-for-1)
        totalItems += remBudget / cheapest;

        return (int) totalItems;
    }
}
