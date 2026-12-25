class Solution {
    public int flipLights(int n, int presses) {
        Set<String> set = new HashSet<>();
        int len = Math.min(n, 6);

        // Try all 16 button combinations
        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            // Check whether this combination is possible
            if (count > presses || (count % 2 != presses % 2))
                continue;

            StringBuilder state = new StringBuilder();

            // Generate the resulting bulb configuration
            for (int i = 1; i <= len; i++) {
                boolean on = true;

                // Button 1: Toggle all bulbs
                if ((mask & 1) != 0)
                    on = !on;

                // Button 2: Toggle even bulbs
                if ((mask & 2) != 0 && i % 2 == 0)
                    on = !on;

                // Button 3: Toggle odd bulbs
                if ((mask & 4) != 0 && i % 2 == 1)
                    on = !on;

                // Button 4: Toggle bulbs at positions 1, 4, 7...
                if ((mask & 8) != 0 && i % 3 == 1)
                    on = !on;

                state.append(on ? '1' : '0');
            }

            set.add(state.toString());
        }

        return set.size();
    }
}