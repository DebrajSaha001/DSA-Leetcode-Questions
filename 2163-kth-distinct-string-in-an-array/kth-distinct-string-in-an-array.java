class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();

        // Step 1: Count frequency of every string
        for (String s : arr)
            map.put(s, map.getOrDefault(s, 0) + 1);

        // Step 2: Find the kth distinct string
        for (String s : arr) {
            // Check if the string appears exactly once
            if (map.get(s) == 1) {
                k--;

                // Return when we find the kth distinct string
                if (k == 0)
                    return s;
            }
        }

        // Fewer than k distinct strings
        return "";
    }
}