class Solution {
    private Map<String, Boolean> memo;
    public boolean possiblyEquals(String s1, String s2) {
        memo = new HashMap<>();
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        String key = i + "," + j + "," + diff;

        if (memo.containsKey(key))
            return memo.get(key);

        if (i == s1.length() && j == s2.length())
            return diff == 0;

        // Process digits in s1
        int p = i;
        int num = 0;

        while (p < s1.length() && Character.isDigit(s1.charAt(p))) {
            num = num * 10 + (s1.charAt(p) - '0');

            if (dfs(s1, s2, p + 1, j, diff + num)) {
                memo.put(key, true);
                return true;
            }

            p++;
        }

        // Process digits in s2
        int q = j;
        num = 0;

        while (q < s2.length() && Character.isDigit(s2.charAt(q))) {
            num = num * 10 + (s2.charAt(q) - '0');

            if (dfs(s1, s2, i, q + 1, diff - num)) {
                memo.put(key, true);
                return true;
            }

            q++;
        }

        // s1 has extra wildcard characters
        if (diff > 0 && j < s2.length() && Character.isLetter(s2.charAt(j))) {
            if (dfs(s1, s2, i, j + 1, diff - 1)) {
                memo.put(key, true);
                return true;
            }
        }

        // s2 has extra wildcard characters
        if (diff < 0 && i < s1.length() && Character.isLetter(s1.charAt(i))) {
            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                memo.put(key, true);
                return true;
            }
        }

        // Match two literal characters
        if (diff == 0 && i < s1.length() && j < s2.length() && Character.isLetter(s1.charAt(i)) && Character.isLetter(s2.charAt(j)) && s1.charAt(i) == s2.charAt(j)) {
            if (dfs(s1, s2, i + 1, j + 1, diff)) {
                memo.put(key, true);
                return true;
            }
        }

        memo.put(key, false);
        return false;
    }
}